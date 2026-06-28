package com.example.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.model.Gender
import com.example.model.Language
import com.example.model.MediaFilePreset
import com.example.model.PresetRepository
import com.example.model.TranscriptSegment
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class TranscriptViewModel : ViewModel() {

    private val _presets = MutableStateFlow(PresetRepository.presets)
    val presets: StateFlow<List<MediaFilePreset>> = _presets.asStateFlow()

    private val _activePreset = MutableStateFlow(PresetRepository.presets.first())
    val activePreset: StateFlow<MediaFilePreset> = _activePreset.asStateFlow()

    private val _currentLanguage = MutableStateFlow(Language.ENGLISH)
    val currentLanguage: StateFlow<Language> = _currentLanguage.asStateFlow()

    private val _isPlaying = MutableStateFlow(false)
    val isPlaying: StateFlow<Boolean> = _isPlaying.asStateFlow()

    private val _currentTime = MutableStateFlow(0f)
    val currentTime: StateFlow<Float> = _currentTime.asStateFlow()

    private val _isMuted = MutableStateFlow(false)
    val isMuted: StateFlow<Boolean> = _isMuted.asStateFlow()

    // Map of Segment ID -> custom edited text for different language codes.
    // This allows real-time local text editing that persists when switching languages or scrubbing!
    private val _editedTexts = MutableStateFlow<Map<String, Map<String, String>>>(emptyMap())
    val editedTexts: StateFlow<Map<String, Map<String, String>>> = _editedTexts.asStateFlow()

    private val _selectedSegmentIds = MutableStateFlow<Set<String>>(emptySet())
    val selectedSegmentIds: StateFlow<Set<String>> = _selectedSegmentIds.asStateFlow()

    // Dialog Visibilities
    private val _showBrowseDialog = MutableStateFlow(false)
    val showBrowseDialog: StateFlow<Boolean> = _showBrowseDialog.asStateFlow()

    private val _showStatsDialog = MutableStateFlow(false)
    val showStatsDialog: StateFlow<Boolean> = _showStatsDialog.asStateFlow()

    private val _showPreviewDialog = MutableStateFlow(false)
    val showPreviewDialog: StateFlow<Boolean> = _showPreviewDialog.asStateFlow()

    private var playbackJob: Job? = null

    fun selectPreset(preset: MediaFilePreset) {
        pause()
        _activePreset.value = preset
        _currentTime.value = 0f
        _selectedSegmentIds.value = emptySet()
    }

    fun setLanguage(language: Language) {
        _currentLanguage.value = language
    }

    fun togglePlayPause() {
        if (_isPlaying.value) {
            pause()
        } else {
            play()
        }
    }

    fun play() {
        _isPlaying.value = true
        playbackJob?.cancel()
        playbackJob = viewModelScope.launch {
            while (_isPlaying.value) {
                delay(100)
                val nextTime = _currentTime.value + 0.1f
                val duration = _activePreset.value.durationSeconds
                if (nextTime >= duration) {
                    _currentTime.value = duration
                    _isPlaying.value = false
                } else {
                    _currentTime.value = nextTime
                }
            }
        }
    }

    fun pause() {
        _isPlaying.value = false
        playbackJob?.cancel()
    }

    fun stop() {
        pause()
        _currentTime.value = 0f
    }

    fun seekTo(seconds: Float) {
        val duration = _activePreset.value.durationSeconds
        _currentTime.value = seconds.coerceIn(0f, duration)
    }

    fun skipBackward(seconds: Float = 10f) {
        seekTo(_currentTime.value - seconds)
    }

    fun skipForward(seconds: Float = 10f) {
        seekTo(_currentTime.value + seconds)
    }

    fun toggleMute() {
        _isMuted.value = !_isMuted.value
    }

    fun setBrowseDialogVisible(visible: Boolean) {
        _showBrowseDialog.value = visible
    }

    fun setStatsDialogVisible(visible: Boolean) {
        _showStatsDialog.value = visible
    }

    fun setPreviewDialogVisible(visible: Boolean) {
        _showPreviewDialog.value = visible
    }

    fun toggleSegmentSelection(segmentId: String) {
        _selectedSegmentIds.update { current ->
            if (current.contains(segmentId)) {
                current - segmentId
            } else {
                current + segmentId
            }
        }
    }

    fun toggleSelectAllSegments() {
        val allIds = _activePreset.value.segments.map { it.id }.toSet()
        _selectedSegmentIds.update { current ->
            if (current.size == allIds.size) {
                emptySet()
            } else {
                allIds
            }
        }
    }

    fun updateTranscriptText(segmentId: String, langCode: String, newText: String) {
        _editedTexts.update { current ->
            val segmentMap = current[segmentId]?.toMutableMap() ?: mutableMapOf()
            segmentMap[langCode] = newText
            current + (segmentId to segmentMap)
        }
    }

    fun getSegmentText(segment: TranscriptSegment, langCode: String): String {
        return _editedTexts.value[segment.id]?.get(langCode) ?: segment.translations[langCode] ?: ""
    }

    fun importCustomFile(fileName: String, duration: Float) {
        val extension = fileName.substringAfterLast('.', "wav").uppercase()
        val isVideo = listOf("MP4", "MKV", "AVI", "MOV", "WEBM", "FLV", "3GP").contains(extension)
        val defaultExt = if (isVideo) "mp4" else "wav"
        val formattedName = if (fileName.contains('.')) fileName else "$fileName.$defaultExt"
        
        // Generate mock transcript segments for any user-imported file dynamically!
        val generatedSegments = listOf(
            TranscriptSegment(
                id = "custom_seg_1",
                startTime = 0f,
                endTime = (duration * 0.15f).coerceAtLeast(2f),
                gender = Gender.BACKGROUND,
                speakerName = if (isVideo) "Director" else "Ambient",
                translations = mapOf(
                    "en" to "[Analyzed ambient track: soft outdoor environment hum]",
                    "ja" to "[分析された環境トラック：穏やかな屋外の環境音]",
                    "ko" to "[분석된 환경 트랙: 부드러운 야외 환경 웅성거림]",
                    "zh" to "[分析的环境轨道：温和的户外环境嗡嗡声]",
                    "vi" to "[Bản nhạc môi trường được phân tích: tiếng vo ve nhẹ nhàng của môi trường ngoài trời]",
                    "km" to "[បានវិភាគផ្លូវសំឡេងខាងក្រោយ៖ សំឡេងហ៊ឹងៗនៃបរិស្ថានខាងក្រៅតិចៗ]"
                )
            ),
            TranscriptSegment(
                id = "custom_seg_2",
                startTime = (duration * 0.15f).coerceAtLeast(2f),
                endTime = (duration * 0.55f).coerceAtLeast(5f),
                gender = Gender.MAN,
                speakerName = "Speaker A",
                translations = mapOf(
                    "en" to "This is an automated speech transcription for the newly imported file: $formattedName.",
                    "ja" to "これは、新しくインポートされたファイルの自動音声文字起こしです：$formattedName。",
                    "ko" to "이것은 새로 가져온 파일에 대한 자동 음성 전사입니다: $formattedName.",
                    "zh" to "这是新导入文件的自动语音转写：$formattedName。",
                    "vi" to "Đây là bản chuyển đổi giọng nói thành văn bản tự động cho tệp mới nhập: $formattedName.",
                    "km" to "នេះគឺជាការបំប្លែងសំឡេងទៅជាអត្ថបទដោយស្វ័យប្រវត្តសម្រាប់ឯកសារដែលបាននាំចូលថ្មី៖ $formattedName។"
                )
            ),
            TranscriptSegment(
                id = "custom_seg_3",
                startTime = (duration * 0.55f).coerceAtLeast(5f),
                endTime = duration,
                gender = Gender.WOMAN,
                speakerName = "Speaker B",
                translations = mapOf(
                    "en" to "Voice detection confirms high speech clarity. Both channels have been successfully mapped into your timeline.",
                    "ja" to "音声検出により高い音声の明瞭度が確認されました。両方のチャンネルがタイムラインに正常にマッピングされました。",
                    "ko" to "음성 감지를 통해 높은 음성 선명도가 확인되었습니다. 두 채널 모두 타임라인에 성공적으로 매핑되었습니다.",
                    "zh" to "语音检测确认了高语音清晰度。两个通道均已成功映射到您的时间线中。",
                    "vi" to "Nhận dạng giọng nói xác nhận độ rõ nét cao của cuộc hội thoại. Cả hai kênh đã được ánh xạ thành công vào dòng thời gian của bạn.",
                    "km" to "ការរកឃើញសំឡេងបញ្ជាក់ពីភាពច្បាស់ខ្ពស់នៃសំឡេងនិយាយ។ ផ្លូវសំឡេងទាំងពីរត្រូវបានកំណត់ទៅក្នុងបន្ទាត់ពេលវេលារបស់អ្នកដោយជោគជ័យ។"
                )
            )
        )

        val formatDescription = if (isVideo) "$extension Video Media" else "$extension Audio Media"

        val newPreset = MediaFilePreset(
            id = "custom_${System.currentTimeMillis()}",
            fileName = formattedName,
            durationSeconds = duration,
            fileSize = "${String.format("%.1f", duration * (if (isVideo) 0.45f else 0.12f) + 1f)} MB",
            format = formatDescription,
            sampleRate = if (isVideo) "48.0 kHz" else "44.1 kHz",
            bitRate = if (isVideo) "1024 kbps" else "256 kbps",
            segments = generatedSegments
        )

        _presets.update { current -> current + newPreset }
        selectPreset(newPreset)
    }
}
