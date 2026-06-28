package com.example.model

object PresetRepository {
    val presets = listOf(
        MediaFilePreset(
            id = "preset_podcast",
            fileName = "interview_john_sarah.wav",
            durationSeconds = 90f,
            fileSize = "24.6 MB",
            format = "WAV (Uncompressed PCM)",
            sampleRate = "48.0 kHz",
            bitRate = "1411 kbps",
            segments = listOf(
                TranscriptSegment(
                    id = "pod_seg_1",
                    startTime = 0f,
                    endTime = 4.5f,
                    gender = Gender.BACKGROUND,
                    speakerName = "System",
                    translations = mapOf(
                        "en" to "[Intro theme music playing with electric synth chime]",
                        "ja" to "[エレクトロニックシンセのチャイムとともに流れるイントロテーマ曲]",
                        "ko" to "[일렉트로닉 신스 차임과 함께 흐르는 인트로 테마 곡]",
                        "zh" to "[伴随电子合成器风铃声的开场主题音乐]",
                        "vi" to "[Nhạc chủ đề dạo đầu đang phát với tiếng chuông điện tử]",
                        "km" to "[ភ្លេងផ្តើមកម្មវិធីកំពុងលេងជាមួយសំឡេងកណ្ដឹងអេឡិចត្រូនិច]"
                    )
                ),
                TranscriptSegment(
                    id = "pod_seg_2",
                    startTime = 4.5f,
                    endTime = 16f,
                    gender = Gender.MAN,
                    speakerName = "John",
                    translations = mapOf(
                        "en" to "Welcome back to the Tech Daily podcast! Today we are discussing offline transcription technology in Android apps.",
                        "ja" to "テック・デイリー・ポッドキャストへようこそ！今日はAndroidアプリにおけるオフライン文字起こし技術について話し合います。",
                        "ko" to "테크 데일리 팟캐스트에 오신 것을 환영합니다! 오늘은 안드로이드 앱의 오프라인 전사 기술에 대해 논의합니다.",
                        "zh" to "欢迎回到 Tech Daily 播客！今天我们将探讨 Android 应用中的离线音频转写技术。",
                        "vi" to "Chào mừng quay trở lại với podcast Tech Daily! Hôm nay chúng ta sẽ thảo luận về công nghệ chuyển âm thanh thành văn bản ngoại tuyến trên Android.",
                        "km" to "សូមស្វាគមន៍មកកាន់ Tech Daily podcast! ថ្ងៃនេះយើងនឹងពិភាក្សាអំពីបច្ចេកវិទ្យាបំប្លែងសំឡេងទៅជាអត្ថបទក្រៅបណ្តាញនៅក្នុងកម្មវិធី Android។"
                    )
                ),
                TranscriptSegment(
                    id = "pod_seg_3",
                    startTime = 16f,
                    endTime = 28.5f,
                    gender = Gender.WOMAN,
                    speakerName = "Sarah",
                    translations = mapOf(
                        "en" to "Thanks for having me, John. Our new system can automatically identify speakers and gender with over ninety-five percent accuracy!",
                        "ja" to "ジョン、お招きいただきありがとうございます。私たちの新しいシステムは、話者と性別を95％以上の精度で自動識別できます！",
                        "ko" to "초대해 주셔서 감사합니다, 존. 저희의 새로운 시스템은 화자와 성별을 95% 이상의 정확도로 자동 식별할 수 있습니다!",
                        "zh" to "谢谢邀请我，约翰。我们的新系统可以自动识别说话者和性别，准确率超过百分之九十五！",
                        "vi" to "Cảm ơn đã mời tôi, John. Hệ thống mới của chúng tôi có thể tự động nhận dạng người nói và giới tính với độ chính xác hơn 95%!",
                        "km" to "អរគុណសម្រាប់ការអញ្ជើញខ្ញុំ, John។ ប្រព័ន្ធថ្មីរបស់យើងអាចកំណត់អត្តសញ្ញាណអ្នកនិយាយ និងភេទដោយស្វ័យប្រវត្តជាមួយនឹងភាពត្រឹមត្រូវជាង ៩៥%!"
                    )
                ),
                TranscriptSegment(
                    id = "pod_seg_4",
                    startTime = 28.5f,
                    endTime = 41f,
                    gender = Gender.MAN,
                    speakerName = "John",
                    translations = mapOf(
                        "en" to "That's incredible! How does it handle heavy ambient noise, like in a busy street, outdoor cafe, or train station?",
                        "ja" to "素晴らしいですね！通り沿いや屋外のカフェ、駅のホームなどの激しい背景ノイズはどのように処理するのですか？",
                        "ko" to "놀랍군요! 분주한 거리, 야외 카페, 기차역 등 소음이 심한 환경은 어떻게 처리합니까?",
                        "zh" to "太不可思议了！它是如何处理嘈杂的环境音的，例如在繁忙的街道、户外咖啡馆或火车站？",
                        "vi" to "Thật kinh ngạc! Nó xử lý tiếng ồn môi trường lớn như thế nào, như ở trên đường phố đông đúc, quán cà phê ngoài trời hay ga tàu?",
                        "km" to "ពិតជាអស្ចារ្យណាស់! តើវាដោះស្រាយបញ្ហាសំឡេងរំខានខ្លាំងនៅជុំវិញខ្លួនដូចម្តេច ដូចជានៅលើផ្លូវមមាញឹក ហាងកាហ្វេខាងក្រៅ ឬស្ថានីយរថភ្លើង?"
                    )
                ),
                TranscriptSegment(
                    id = "pod_seg_5",
                    startTime = 41f,
                    endTime = 55f,
                    gender = Gender.WOMAN,
                    speakerName = "Sarah",
                    translations = mapOf(
                        "en" to "It utilizes localized deep learning noise suppression filters to isolate human speech frequencies, maintaining maximum clarity.",
                        "ja" to "ローカライズされたディープラーニングのノイズ抑制フィルターを使用し、人間の音声周波数を分離して最大限の明瞭度を維持します。",
                        "ko" to "국소화된 딥러닝 소음 억제 필터를 사용하여 사람의 음성 주파수를 격리함으로써 최상의 선명도를 유지합니다.",
                        "zh" to "它利用本地化的深度学习降噪滤波器来隔离人类语音频率，从而保持最大的清晰度。",
                        "vi" to "Nó sử dụng bộ lọc khử tiếng ồn học sâu được tối ưu hóa cục bộ để cô lập tần số giọng nói con người, duy trì độ rõ nét tối đa.",
                        "km" to "វាប្រើប្រាស់តម្រងកាត់បន្ថយសំឡេងរំខាន Deep Learning ក្នុងស្រុក ដើម្បីបំបែកប្រេកង់សំឡេងនិយាយរបស់មនុស្ស ដោយរក្សាបាននូវភាពច្បាស់កម្រិតអតិបរមា។"
                    )
                ),
                TranscriptSegment(
                    id = "pod_seg_6",
                    startTime = 55f,
                    endTime = 68f,
                    gender = Gender.BACKGROUND,
                    speakerName = "System",
                    translations = mapOf(
                        "en" to "[Soft transition music fading in with subtle piano keys and low bass rumble]",
                        "ja" to "[繊細なピアノの鍵盤と低いベースの響きとともにフェードインする穏やかな転換音楽]",
                        "ko" to "[섬세한 피아노와 나지막한 베이스 울림과 함께 페이드인하는 부드러운 전환 음악]",
                        "zh" to "[钢琴声和低沉贝斯声渐入的柔和过渡音乐]",
                        "vi" to "[Nhạc chuyển tiếp nhẹ nhàng dần hiện lên với tiếng đàn piano tinh tế và âm trầm thấp]",
                        "km" to "[ភ្លេងផ្លាស់ប្តូរផ្នែកលេងតិចៗ បញ្ចូលជាមួយសំឡេងព្យាណូ និងសំឡេងបាសធ្ងន់]"
                    )
                ),
                TranscriptSegment(
                    id = "pod_seg_7",
                    startTime = 68f,
                    endTime = 79.5f,
                    gender = Gender.MAN,
                    speakerName = "John",
                    translations = mapOf(
                        "en" to "Excellent. Let's demonstrate how we map these distinct channels into an interactive timeline layout right here.",
                        "ja" to "素晴らしい。これらの個別のチャンネルを、ここにあるインタラクティブなタイムラインレイアウトにどのようにマッピングするかデモしましょう。",
                        "ko" to "훌륭합니다. 이 개별 채널들을 여기 있는 대화형 타임라인 레이아웃에 어떻게 매핑하는지 시연해 보겠습니다.",
                        "zh" to "非常棒。让我们就在这里演示如何将这些不同的通道映射到一个交互式时间线布局中。",
                        "vi" to "Xuất sắc. Hãy cùng trình diễn cách chúng ta sắp xếp các kênh riêng biệt này vào bố cục dòng thời gian tương tác ngay tại đây.",
                        "km" to "ល្អណាស់។ ឥឡូវយើងមកបង្ហាញពីរបៀបដែលយើងកំណត់ផ្លូវសំឡេងផ្សេងៗទាំងនេះ ទៅក្នុងប្លង់បន្ទាត់ពេលវេលាអន្តរកម្មនៅត្រង់នេះ។"
                    )
                ),
                TranscriptSegment(
                    id = "pod_seg_8",
                    startTime = 79.5f,
                    endTime = 90f,
                    gender = Gender.WOMAN,
                    speakerName = "Sarah",
                    translations = mapOf(
                        "en" to "Absolutely! Users can tap on any timeline track block to navigate, or toggle transcription languages on the fly.",
                        "ja" to "もちろんです！ユーザーは任意のタイムライントラックブロックをタップして移動したり、翻訳言語をその場で切り替えたりできます。",
                        "ko" to "당연하죠! 사용자는 타임라인 트랙 블록을 탭하여 탐색하거나, 전사 언어를 즉시 전환할 수 있습니다.",
                        "zh" to "当然！用户可以点击任意时间线轨道块进行跳转，或者即时切换转写语言。",
                        "vi" to "Chắc chắn rồi! Người dùng có thể chạm vào bất kỳ khối bản nhạc nào trên dòng thời gian để điều hướng, hoặc chuyển đổi ngôn ngữ dịch ngay lập tức.",
                        "km" to "ពិតប្រាកដណាស់! អ្នកប្រើប្រាស់អាចចុចលើប្រអប់ផ្លូវសំឡេងណាមួយនៅលើបន្ទាត់ពេលវេលា ដើម្បីរុករក ឬផ្លាស់ប្តូរភាសាបកប្រែភ្លាមៗ។"
                    )
                )
            )
        ),
        MediaFilePreset(
            id = "preset_documentary",
            fileName = "documentary_narration.mp3",
            durationSeconds = 120f,
            fileSize = "11.2 MB",
            format = "MP3 (MPEG Audio Layer III)",
            sampleRate = "44.1 kHz",
            bitRate = "128 kbps",
            segments = listOf(
                TranscriptSegment(
                    id = "doc_seg_1",
                    startTime = 0f,
                    endTime = 8.5f,
                    gender = Gender.BACKGROUND,
                    speakerName = "Ambient",
                    translations = mapOf(
                        "en" to "[Lush birds chirping, gentle rustling leaves, and flowing brook water sound]",
                        "ja" to "[豊かな鳥のさえずり、優しい葉のざわめき、そして流れる小川の水音]",
                        "ko" to "[풍성한 새들의 지저귐, 부드러운 나뭇잎 바스락거림, 졸졸 흐르는 시냇물 소리]",
                        "zh" to "[茂盛树林中鸟鸣、落叶沙沙声和溪水流淌声]",
                        "vi" to "[Tiếng chim hót ríu rít, tiếng lá xào xạc nhẹ nhàng và tiếng suối chảy róc rách]",
                        "km" to "[សំឡេងសត្វបក្សីយំ សំឡេងស្លឹកឈើបក់តិចៗ និងសំឡេងទឹកអូរហូរ]"
                    )
                ),
                TranscriptSegment(
                    id = "doc_seg_2",
                    startTime = 8.5f,
                    endTime = 26f,
                    gender = Gender.MAN,
                    speakerName = "Narrator",
                    translations = mapOf(
                        "en" to "Deep within the ancient cedar forest, a silent ecological transition begins as the winter frost recedes.",
                        "ja" to "古代の杉林の奥深くで、冬の霜が引くとともに、静かな生態系の移り変わりが始まります。",
                        "ko" to "오래된 삼나무 숲 깊은 곳, 겨울 서리가 물러가면서 고요한 생태학적 전이가 시작됩니다.",
                        "zh" to "在古老的雪松林深处，随着冬霜的消退，一场寂静的生态过渡悄然拉开序幕。",
                        "vi" to "Sâu bên trong khu rừng tuyết tùng cổ thụ, một sự chuyển dịch sinh thái thầm lặng bắt đầu khi sương giá mùa đông tan đi.",
                        "km" to "ជ្រៅទៅក្នុងព្រៃស្រល់បុរាណ ការផ្លាស់ប្តូរប្រព័ន្ធអេកូឡូស៊ីដ៏ស្ងប់ស្ងាត់មួយបានចាប់ផ្តើម នៅពេលដែលទឹកកកនារដូវរងាចាប់ផ្តើមរលាយ។"
                    )
                ),
                TranscriptSegment(
                    id = "doc_seg_3",
                    startTime = 26f,
                    endTime = 44.5f,
                    gender = Gender.WOMAN,
                    speakerName = "Dr. Helen",
                    translations = mapOf(
                        "en" to "We have documented a noticeable micro-climatic shift here over the past three decades, impacting migratory nesting patterns.",
                        "ja" to "私たちは過去30年間にわたり、ここで顕著な微気候の変化を記録しており、渡り鳥の営巣パターンに影響を与えています。",
                        "ko" to "우리는 지난 30년 동안 이곳에서 미세한 기후 변화를 기록해 왔으며, 이는 철새의 둥지 트기 패턴에 영향을 미치고 있습니다.",
                        "zh" to "在过去的三十年里，我们记录了这里明显的微气候变化，这些变化正在影响候鸟的筑巢习性。",
                        "vi" to "Chúng tôi đã ghi nhận một sự thay đổi vi khí hậu đáng kể ở đây trong ba thập kỷ qua, ảnh hưởng đến thói quen làm tổ của các loài di cư.",
                        "km" to "យើងបានកត់ត្រាការប្រែប្រួលអាកាសធាតុខ្នាតតូចគួរឱ្យកត់សម្គាល់នៅទីនេះក្នុងរយៈពេលបីទសវត្សរ៍ចុងក្រោយនេះ ដែលជះឥទ្ធិពលដល់លំនាំនៃការធ្វើសំបុករបស់សត្វស្លាបបំលាស់ទី។"
                    )
                ),
                TranscriptSegment(
                    id = "doc_seg_4",
                    startTime = 44.5f,
                    endTime = 60f,
                    gender = Gender.BACKGROUND,
                    speakerName = "Ambient",
                    translations = mapOf(
                        "en" to "[Heavy water spray from a nearby forest waterfall roaring in the distance]",
                        "ja" to "[遠くで轟く近くの森の滝からの激しい水しぶき]",
                        "ko" to "[멀리서 요란하게 들려오는 숲속 폭포의 거센 물보라 소리]",
                        "zh" to "[远处传来的森林瀑布水流倾泻巨响]",
                        "vi" to "[Tiếng nước phun mạnh từ thác nước trong rừng gần đó đang gầm rú ở phía xa]",
                        "km" to "[សំឡេងទឹកធ្លាក់បាញ់ខ្លាំងពីទឹកធ្លាក់ក្បែរនោះបន្លឺឡើងពីចម្ងាយ]"
                    )
                ),
                TranscriptSegment(
                    id = "doc_seg_5",
                    startTime = 60f,
                    endTime = 83f,
                    gender = Gender.MAN,
                    speakerName = "Narrator",
                    translations = mapOf(
                        "en" to "Nourished by the pure water streams, thousands of local flora and fauna species awaken in high density.",
                        "ja" to "清らかな川に育まれ、数千種もの地元の動植物が密集して目覚めます。",
                        "ko" to "깨끗한 시냇물로 양분을 얻으며 수천 종의 현지 동식물이 높은 밀도로 깨어납니다.",
                        "zh" to "在清澈溪流的滋养下，数以千计的本土动植物物种密集地苏醒过来。",
                        "vi" to "Được nuôi dưỡng bởi những dòng suối tinh khiết, hàng ngàn loài động thực vật địa phương thức giấc với mật độ dày đặc.",
                        "km" to "ដោយទទួលបានការចិញ្ចឹមបីបាច់ពីប្រភពទឹកអូរដ៏បរិសុទ្ធ សត្វ និងរុក្ខជាតិក្នុងស្រុកាប់ពាន់ប្រភេទចាប់ផ្តើមភ្ញាក់ឡើងយ៉ាងច្រើនកុះករ។"
                    )
                ),
                TranscriptSegment(
                    id = "doc_seg_6",
                    startTime = 83f,
                    endTime = 108.5f,
                    gender = Gender.WOMAN,
                    speakerName = "Dr. Helen",
                    translations = mapOf(
                        "en" to "Establishing secure green corridors is absolutely critical if we want to ensure wildlife survivability amid surrounding urban growth.",
                        "ja" to "周囲の都市開発が進む中、野生動物の生存を保証するためには、安全な緑の回廊を確立することが極めて重要です。",
                        "ko" to "주변 도시가 성장하는 가운데 야생 동물의 생존을 보장하려면 안전한 녹지 통로를 구축하는 것이 절대적으로 중요합니다.",
                        "zh" to "如果我们想在周边城市扩张的过程中确保野生动物 retreat 的生存能力，建立安全的绿色走廊是至关重要的。",
                        "vi" to "Thiết lập các hành lang xanh an toàn là cực kỳ quan trọng nếu chúng ta muốn đảm bảo khả năng sinh tồn của động vật hoang dã trước sự phát triển đô thị xung quanh.",
                        "km" to "ការបង្កើតច្រករបៀងបៃតងដែលមានសុវត្ថិភាពគឺពិតជាមានសារៈសំខាន់ខ្លាំងណាស់ ប្រសិនបើយើងចង់ធានាបាននូវការរស់រានមានជីវិតរបស់សត្វព្រៃ ចំពេលមានការរីកចម្រើននៃទីក្រុងនៅជុំវិញ។"
                    )
                ),
                TranscriptSegment(
                    id = "doc_seg_7",
                    startTime = 108.5f,
                    endTime = 120f,
                    gender = Gender.BACKGROUND,
                    speakerName = "Ambient",
                    translations = mapOf(
                        "en" to "[Soft evening crickets, wind whispering through canopy, fading out]",
                        "ja" to "[穏やかな夕暮れのコオロギの鳴き声、梢を吹き抜ける風、フェードアウト]",
                        "ko" to "[온화한 저녁 귀뚜라미 소리, 숲 위를 스치는 바람 소리, 서서히 페이드아웃]",
                        "zh" to "[夜晚温柔的蟋蟀叫声，微风拂过林梢，渐渐减弱消失]",
                        "vi" to "[Tiếng dế mèn buổi tối nhẹ nhàng, tiếng gió thì thầm qua tán lá, mờ dần rồi tắt]",
                        "km" to "[សំឡេងសត្វចង្រិតយំពេលល្ងាច ខ្យល់បក់កាត់ចុងឈើតិចៗ ហើយរលត់ទៅវិញ]"
                    )
                )
            )
        ),
        MediaFilePreset(
            id = "preset_language",
            fileName = "language_exchange_lesson.mp3",
            durationSeconds = 60f,
            fileSize = "5.8 MB",
            format = "MP3 (MPEG Audio Layer III)",
            sampleRate = "44.1 kHz",
            bitRate = "128 kbps",
            segments = listOf(
                TranscriptSegment(
                    id = "lang_seg_1",
                    startTime = 0f,
                    endTime = 6f,
                    gender = Gender.BACKGROUND,
                    speakerName = "School",
                    translations = mapOf(
                        "en" to "[Traditional high-frequency brass school bell ringing to announce start of class]",
                        "ja" to "[授業開始を告げる伝統的な高音の真鍮製チャイムの響き]",
                        "ko" to "[수업 시작을 알리는 전통적인 고주파 황동 학교 종소리]",
                        "zh" to "[宣示上课开始的传统高频黄铜学校铃声]",
                        "vi" to "[Tiếng chuông trường bằng đồng tần số cao truyền thống vang lên báo hiệu bắt đầu buổi học]",
                        "km" to "[សំឡេងជួងសាលារៀនលង្ហិនលាន់បន្លឺឡើងដើម្បីប្រកាសចាប់ផ្តើមម៉ោងសិក្សា]"
                    )
                ),
                TranscriptSegment(
                    id = "lang_seg_2",
                    startTime = 6f,
                    endTime = 22f,
                    gender = Gender.MAN,
                    speakerName = "Mr. Sato",
                    translations = mapOf(
                        "en" to "Good morning students! Today we are practicing core greeting phrases across six distinct Asiatic languages.",
                        "ja" to "生徒の皆さん、おはようございます！今日は、アジアの6つの異なる言語で使われる重要な挨拶フレーズを練習します。",
                        "ko" to "학생 여러분, 안녕하세요! 오늘은 6가지 아시아 언어의 핵심 인사말을 연습해 보겠습니다.",
                        "zh" to "同学们早上好！今天我们将练习六种不同亚洲语言的核心问候语。",
                        "vi" to "Chào buổi sáng các em học sinh! Hôm nay chúng ta sẽ luyện tập các cụm từ chào hỏi cốt lõi bằng sáu ngôn ngữ châu Á khác nhau.",
                        "km" to "អរុណសួស្តីសិស្សានុសិស្សទាំងអស់គ្នា! ថ្ងៃនេះយើងនឹងអនុវត្តការនិយាយឃ្លាស្វាគមន៍សំខាន់ៗជាភាសាអាស៊ីផ្សេងៗគ្នាចំនួន៦។"
                    )
                ),
                TranscriptSegment(
                    id = "lang_seg_3",
                    startTime = 22f,
                    endTime = 38.5f,
                    gender = Gender.WOMAN,
                    speakerName = "Min-ji",
                    translations = mapOf(
                        "en" to "Hello teacher! I am particularly excited to practice Japanese and Khmer greetings, as they are phonetically fascinating.",
                        "ja" to "先生、こんにちは！日本語とクメール語の挨拶は発音的にとても魅力的なので、練習するのがとても楽しみです。",
                        "ko" to "선생님 안녕하세요! 저는 특히 일본어와 크메르어 인사가 음성학적으로 흥मी로워서 연습하는 것이 무척 기대됩니다.",
                        "zh" to "老师好！我特别兴奋能练习日语和高棉语的问候，因为它们在语音学上非常迷人。",
                        "vi" to "Em chào thầy ạ! Em đặc biệt hào hứng được luyện tập các câu chào hỏi bằng tiếng Nhật và tiếng Khmer, vì chúng có ngữ âm vô cùng thú vị.",
                        "km" to "ជម្រាបសួរលោកគ្រូ! ខ្ញុំពិតជាមានការរំភើបចិត្តជាខ្លាំងក្នុងការអនុវត្តការស្វាគមន៍ជាភាសាជប៉ុន និងភាសាខ្មែរ ដោយសារតែវាមានលក្ខណៈពិសេសគួរឱ្យចាប់អារម្មណ៍ខាងផ្នែកសំឡេង។"
                    )
                ),
                TranscriptSegment(
                    id = "lang_seg_4",
                    startTime = 38.5f,
                    endTime = 52f,
                    gender = Gender.MAN,
                    speakerName = "Mr. Sato",
                    translations = mapOf(
                        "en" to "Wonderful, Min-ji. Let's start with 'Konnichiwa' and 'Choum Reap Sour'. Please listen carefully to the tonal transitions.",
                        "ja" to "素晴らしいですね、ミンジさん。まずは「こんにちは」と「チョムリアップスオ」から始めましょう。声調の移行に注意して聞いてください。",
                        "ko" to "훌륭해요, 민지 학생. 먼저 '곤니치와'와 'ជម្រាបសួរ(ចុមរាបសួរ)'로 시작해 봅시다. 억양 변화를 주의 깊게 들어보세요.",
                        "zh" to "太好了，敏姬。让我们从‘Konnichiwa（你好）’和‘Choum Reap Sour（您好）’开始。请仔细聆听声调的过渡。",
                        "vi" to "Tuyệt vời lắm, Min-ji. Hãy bắt đầu với 'Konnichiwa' và 'Choum Reap Sour'. Các em hãy lắng nghe kỹ sự chuyển đổi thanh điệu nhé.",
                        "km" to "អស្ចារ្យណាស់ មីនជី។ តោះយើងចាប់ផ្តើមជាមួយពាក្យថា 'Konnichiwa' និង 'ជម្រាបសួរ'។ សូមស្តាប់ការផ្លាស់ប្តូរសម្លេងឡើងចុះឱ្យបានច្បាស់។"
                    )
                ),
                TranscriptSegment(
                    id = "lang_seg_5",
                    startTime = 52f,
                    endTime = 60f,
                    gender = Gender.BACKGROUND,
                    speakerName = "School",
                    translations = mapOf(
                        "en" to "[Interactive classroom clapping, chatter, and shuffling papers as students prepare materials]",
                        "ja" to "[生徒が教材を準備する中での、インタラクティブな拍手、おしゃべり、紙をめくる音]",
                        "ko" to "[학생들이 교재를 준비하면서 나누는 소통의 박수, 대화, 종이 바스락거리는 소리]",
                        "zh" to "[同学们准备课件时欢快的掌声、交谈声和整理纸张的沙沙声]",
                        "vi" to "[Tiếng vỗ tay tương tác trong lớp học, tiếng nói chuyện và tiếng lật giấy tờ khi học sinh chuẩn bị tài liệu]",
                        "km" to "[សំឡេងទះដៃក្នុងថ្នាក់រៀន សំឡេងជជែកគ្នា និងសំឡេងរៀបចំក្រដាស នៅពេលសិស្សត្រៀមសម្ភារៈសិក្សា]"
                    )
                )
            )
        ),
        MediaFilePreset(
            id = "preset_video_panel",
            fileName = "executive_keynote_presentation.mp4",
            durationSeconds = 80f,
            fileSize = "48.2 MB",
            format = "MP4 (H.264 Video / AAC)",
            sampleRate = "48.0 kHz",
            bitRate = "3120 kbps",
            segments = listOf(
                TranscriptSegment(
                    id = "vid_seg_1",
                    startTime = 0f,
                    endTime = 5.0f,
                    gender = Gender.BACKGROUND,
                    speakerName = "Stage",
                    translations = mapOf(
                        "en" to "[Cinematic tech intro theme music playing with holographic lens flare animation]",
                        "ja" to "[ホログラフィックなレンズフレアアニメーションとともに流れるシネマティックなテック系イントロテーマ曲]",
                        "ko" to "[홀로그램 렌즈 플레어 애니메이션과 함께 흐르는 시네마틱 테크 인트로 테마 음악]",
                        "zh" to "[伴随全息镜头光晕动画播放的电影级科技感开场主题音乐]",
                        "vi" to "[Nhạc chủ đề giới thiệu công nghệ điện ảnh đang phát với hiệu ứng lóe sáng ống kính ba chiều]",
                        "km" to "[ភ្លេងផ្តើមកម្មវិធីបែបបច្ចេកវិទ្យាភាពយន្តកំពុងលេងជាមួយចលនាពន្លឺឆ្លុះបែបហូឡូក្រាម]"
                    )
                ),
                TranscriptSegment(
                    id = "vid_seg_2",
                    startTime = 5.0f,
                    endTime = 35.0f,
                    gender = Gender.MAN,
                    speakerName = "CEO David",
                    translations = mapOf(
                        "en" to "Good morning! Today, I am incredibly thrilled to unveil our brand new native multimedia speech engine that fully supports both audio and video files flawlessly.",
                        "ja" to "皆さんおはようございます！本日、オーディオファイルとビデオファイルの両方を完全にサポートする、最新のマルチメディア音声エンジンを発表できることを大変嬉しく思います。",
                        "ko" to "좋은 아침입니다! 오늘 저는 오디오 및 비디오 파일을 모두 완벽하게 지원하는 완전히 새로운 네이티브 멀티미디어 음성 엔진을 발표하게 되어 매우 기쁩니다.",
                        "zh" to "大家早上好！今天，我非常激动地向大家揭晓我们全新研发、完美支持音频和视频文件的原生多媒体语音引擎。",
                        "vi" to "Chào buổi sáng quý vị! Hôm nay, tôi vô cùng hào hứng được ra mắt công cụ giọng nói đa phương tiện gốc hoàn toàn mới, hỗ trợ mượt mà cả tệp âm thanh và video.",
                        "km" to "អរុណសួស្តី! ថ្ងៃនេះខ្ញុំមានសេចក្តីរំភើបចិត្តជាខ្លាំងក្នុងការបង្ហាញម៉ាស៊ីននិយាយពហុព័ត៌មានថ្មីស្រឡាងរបស់យើង ដែលគាំទ្រទាំងឯកសារសំឡេង និងវីដេអូយ៉ាងល្អឥតខ្ចោះ។"
                    )
                ),
                TranscriptSegment(
                    id = "vid_seg_3",
                    startTime = 35.0f,
                    endTime = 65.0f,
                    gender = Gender.WOMAN,
                    speakerName = "Dr. Lisa (VP)",
                    translations = mapOf(
                        "en" to "Thank you, David. Our dynamic video player layer automatically tracks and overlays real-time translated subtitles on top of active video frames with sub-millisecond precision.",
                        "ja" to "デビッド、ありがとうございます。当社のダイナミックビデオプレイヤーレイヤーは、ミリ秒未満の精度で、再生中のビデオフレーム上に翻訳された字幕を自動的に追従してオーバーレイ表示します。",
                        "ko" to "데이비드, 감사합니다. 당사의 동적 비디오 플레이어 레이어는 밀리초 미만의 정밀도로 활성 비디오 프레임 위에 번역된 자막을 자동으로 추적하고 오버레이합니다.",
                        "zh" to "谢谢你，大卫。我们的动态视频播放器图层能够自动跟踪并以亚毫秒级精度在当前视频画面上叠加实时翻译的字幕。",
                        "vi" to "Cảm ơn David. Lớp trình phát video động của chúng tôi tự động theo dõi và phủ các phụ đề đã dịch theo thời gian thực lên trên các khu hình video đang hoạt động với độ chính xác dưới một mili giây.",
                        "km" to "អរគុណ David។ ស្រទាប់កម្មវិធីចាក់វីដេអូប្រកបដោយថាមវន្តរបស់យើង ស្វែងរក និងដាក់បញ្ចូលចំណងជើងរងដែលបានបកប្រែភ្លាមៗដោយស្វ័យប្រវត្តនៅលើស៊ុមវីដេអូដែលកំពុងចាក់ ដោយភាពត្រឹមត្រូវកម្រិតមីលីវិនាទី។"
                    )
                ),
                TranscriptSegment(
                    id = "vid_seg_4",
                    startTime = 65.0f,
                    endTime = 80.0f,
                    gender = Gender.BACKGROUND,
                    speakerName = "Crowd",
                    translations = mapOf(
                        "en" to "[Enthusiastic audience clapping, cheering, and camera shutters snapping as stage lights fade]",
                        "ja" to "[ステージの照明が消える中での、熱狂的な観客の拍手、歓声、そしてカメラのシャッター音]",
                        "ko" to "[무대 조명이 어두워지면서 울려 퍼지는 관객들의 열정적인 박수, 환호, 그리고 카메라 셔터 소리]",
                        "zh" to "[舞台灯光渐暗时，观众热烈的掌声、欢呼声以及相机快门声]",
                        "vi" to "[Khán giả nhiệt tình vỗ tay, reo hò và tiếng màn trập máy ảnh tanh tách khi đèn sân khấu mờ dần]",
                        "km" to "[ការទះដៃអបអរសាទរយ៉ាងខ្លាំងពីទស្សนิកជន ការស្រែកហោកញ្ជ្រៀវ និងសំឡេងចុចថតរូបរបស់កាមេរ៉ា នៅពេលភ្លើងឆាកចាប់ផ្តើមរលត់]"
                    )
                )
            )
        )
    )
}
