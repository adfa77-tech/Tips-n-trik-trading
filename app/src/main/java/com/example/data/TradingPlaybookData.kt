package com.example.data

import com.example.model.ChecklistCategory
import com.example.model.ChecklistItem
import com.example.model.GoldenRule
import com.example.model.ImpactLevel
import com.example.model.StyleComparisonRow
import com.example.model.TradingCategory
import com.example.model.TradingTip

object TradingPlaybookData {

    val goldenRules: List<GoldenRule> = listOf(
        GoldenRule(
            number = "01",
            title = "Aturan Risiko 1%–2%",
            subtitle = "Batasi kerugian maksimal per transaksi agar 10x loss beruntun tidak menghabiskan modal.",
            metric = "≤ 2% / Trade",
            linkedTipId = "risk_01"
        ),
        GoldenRule(
            number = "02",
            title = "Wajib Pasang Hard Stop Loss",
            subtitle = "Stop loss di sistem adalah sabuk pengaman — jangan pernah digeser menjauh saat harga berbalik.",
            metric = "0% Harapan Palsu",
            linkedTipId = "day_03"
        ),
        GoldenRule(
            number = "03",
            title = "Risk-to-Reward Minimal 1:2",
            subtitle = "Dengan R:R 1:2, kamu cukup win rate 40% untuk tetap untung secara statistik.",
            metric = "Min 1 : 2",
            linkedTipId = "risk_03"
        ),
        GoldenRule(
            number = "04",
            title = "Circuit Breaker Harian",
            subtitle = "Berhenti trading hari itu jika rugi menyentuh 2%–3% atau terjadi 2 loss beruntun.",
            metric = "Max 2x Loss",
            linkedTipId = "day_05"
        ),
        GoldenRule(
            number = "05",
            title = "Jangan Pernah Revenge Trade",
            subtitle = "Pasar tidak peduli kerugianmu sebelumnya. Entry emosional hampir selalu berakhir boncos.",
            metric = "Jeda 2 Jam",
            linkedTipId = "psy_01"
        )
    )

    val comparisonRows: List<StyleComparisonRow> = listOf(
        StyleComparisonRow("Durasi Posisi", "Menit hingga beberapa jam (tutup hari sama)", "Beberapa hari hingga berminggu-minggu"),
        StyleComparisonRow("Timeframe Utama", "H1 (arah), M15 (struktur), M5 (eksekusi)", "Weekly (tren), Daily (zona), H4 (entry)"),
        StyleComparisonRow("Risiko per Trade", "0,5% – 1% dari total modal", "1% – 2% dari total modal"),
        StyleComparisonRow("Waktu Pantau Layar", "Tinggi (1–3 jam sesi aktif)", "Rendah (15–30 menit/hari)"),
        StyleComparisonRow("Musuh Terbesar", "Overtrading, spread/fee, emosi cepat", "Gap harga, berita besar, tidak sabar"),
        StyleComparisonRow("Cocok Untuk", "Punya jadwal fokus di sesi market buka", "Pekerja penuh waktu / gaya tenang")
    )

    val tips: List<TradingTip> = listOf(
        // DAY TRADING (6)
        TradingTip(
            id = "day_01",
            title = "Hindari 15 Menit Pertama & Gunakan Opening Range",
            punchline = "Biarkan institusi dan trader panik saling banting dulu sebelum kamu masuk.",
            category = TradingCategory.DAY_TRADING,
            impact = ImpactLevel.TINGGI,
            readMinutes = 2,
            whyItMatters = "15 menit awal sesi market penuh lonjakan volatilitas, spread melebar, dan fakeout yang sering menyapu stop loss trader ritel sebelum arah asli terbentuk.",
            actionSteps = listOf(
                "Tandai harga Tertinggi (High) dan Terendah (Low) selama 15 menit pertama pembukaan sesi.",
                "Tunggu candle M5 atau M15 close tegas di luar area tersebut dengan volume di atas rata-rata.",
                "Masuk saat retest area breakout (bukan mengejar candle panjang).",
                "Tempatkan Stop Loss di balik area breakout atau tengah Opening Range."
            ),
            realExample = "Pembukaan sesi saham IDX/US membentuk range 1.000–1.020. Menit ke-25 candle close di 1.024 lalu retest ke 1.020 dengan penolakan ekor bawah — itu entry jauh lebih aman daripada beli di 1.019 menit ke-3.",
            fatalMistake = "Langsung HAKA (market buy) detik pertama bel pembukaan hanya karena melihat candle hijau tebal.",
            badgeMetric = "ORB 15m"
        ),
        TradingTip(
            id = "day_02",
            title = "Fokus pada 1–2 Setup High-Probability (A+)",
            punchline = "Trader sukses tidak jago segalanya — mereka mengulang satu pola terbaik ratusan kali.",
            category = TradingCategory.DAY_TRADING,
            impact = ImpactLevel.KRUSIAL,
            readMinutes = 2,
            whyItMatters = "Terlalu banyak indikator dan pola membuat otak lambat mengambil keputusan (analysis paralysis) dan memicu entry asal-asalan ketika market sedang sepi.",
            actionSteps = listOf(
                "Pilih maksimal 2 setup andalan, misalnya Breakout + Retest dan Pullback EMA 20 searah tren.",
                "Tulis syarat wajib (checklist) untuk setup tersebut — jika kurang 1 syarat, SKIP.",
                "Fokus hanya pada 2–4 aset likuid agar paham karakter geraknya.",
                "Ukur performa setiap setup per 20 transaksi untuk tahu mana yang benar-benar profit."
            ),
            realExample = "Hanya entry di sesi London/New York pada 1 pair/saham likuid saat terjadi pullback ke EMA 20 + struktur Higher Low. Hasilnya jauh lebih konsisten dibanding pindah-pindah 20 chart.",
            fatalMistake = "Ganti indikator setiap kali kena 2 kali Stop Loss tanpa memberi sampel uji yang cukup.",
            badgeMetric = "Max 2 Setup"
        ),
        TradingTip(
            id = "day_03",
            title = "Pasang Hard Stop Loss Sebelum Klik Entry",
            punchline = "Stop loss di kepala akan lenyap saat harga terjun cepat dan adrenalin naik.",
            category = TradingCategory.DAY_TRADING,
            impact = ImpactLevel.WAJIB,
            readMinutes = 2,
            whyItMatters = "Pada day trading, berita mendadak atau sapuan likuiditas bisa menggerakkan harga 3%–5% dalam hitungan detik. Mental SL sering membuat loss kecil berubah menjadi MC/nyangkut.",
            actionSteps = listOf(
                "Tentukan titik invalidasi ide trading (area di mana analisa pasti salah) sebelum order.",
                "Input order Limit/Market bersamaan dengan harga Stop Loss otomatis di broker/platform.",
                "Jangan pernah melebarkan SL lebih jauh dari rencana awal.",
                "Kalau merasa harga SL terlalu jauh untuk risiko 1%, kecilkan ukuran posisi (lot)."
            ),
            realExample = "Entry beli di 2.500, support gagal di 2.450. Hard SL dipasang di 2.445. Jika turun ke 2.380 karena news, kerugianmu terkunci rapi hanya 2,2% jarak harga — bukan terjebak minus dalam.",
            fatalMistake = "Menggeser Stop Loss ke bawah sambil berharap harga 'pasti mantul sebentar lagi'.",
            badgeMetric = "Hard SL"
        ),
        TradingTip(
            id = "day_04",
            title = "Gunakan Multi-Timeframe Alignment (H1 → M15 → M5)",
            punchline = "Eksekusi kecil harus searah arus besar agar tidak terjebak di retracement palsu.",
            category = TradingCategory.DAY_TRADING,
            impact = ImpactLevel.TINGGI,
            readMinutes = 3,
            whyItMatters = "Sinyal beli di M5 yang melawan tren turun kuat di H1 punya probabilitas gagal sangat tinggi. Menyelaraskan 3 timeframe meningkatkan akurasi sekaligus memperketat Stop Loss.",
            actionSteps = listOf(
                "Buka H1 untuk menentukan bias arah hari ini (Uptrend, Downtrend, atau Sideways).",
                "Turun ke M15 untuk memetakan zona Support/Resistance atau Supply/Demand kunci.",
                "Gunakan M5 hanya untuk mencari konfirmasi pemicu entry (rejection, BOS, engulfing).",
                "Jika H1 dan M15 saling bertabrakan atau terlalu sideways, tahan diri untuk tidak entry."
            ),
            realExample = "H1 membentuk Higher High & Higher Low (bullish). M15 koreksi menyentuh area support 1.850. Di M5 muncul breakout kecil ke atas dengan volume naik — barulah buy dieksekusi.",
            fatalMistake = "Hanya menatap chart M1/M5 sepanjang sesi sehingga buta terhadap tembok resistance besar di H1.",
            badgeMetric = "3 Timeframe"
        ),
        TradingTip(
            id = "day_05",
            title = "Aktifkan Circuit Breaker: Max Loss Harian 2%–3%",
            punchline = "Satu hari buruk tidak boleh merusak hasil disiplin selama satu bulan penuh.",
            category = TradingCategory.DAY_TRADING,
            impact = ImpactLevel.KRUSIAL,
            readMinutes = 2,
            whyItMatters = "Semua trader hebat punya hari ketika ritme pasar tidak cocok dengan strateginya. Batas rugi harian menghentikan spiral penurunan modal sebelum logika rusak total.",
            actionSteps = listOf(
                "Tetapkan batas rugi harian di angka 2%–3% total akun (atau 2x loss beruntun).",
                "Aktifkan fitur Daily Loss Limit di platform jika tersedia.",
                "Saat batas tersentuh: tutup layar, logout akun, dan catat evaluasi singkat tanpa entry lagi.",
                "Evaluasi apakah pasar memang sedang choppy atau kamu yang memaksakan setup."
            ),
            realExample = "Modal Rp20.000.000, max loss harian Rp400.000 (2%). Setelah 2 kali SL masing-masing Rp200.000, sesi hari itu resmi selesai. Modal masih aman Rp19.600.000 untuk besok.",
            fatalMistake = "Berusaha 'balik modal sebelum market tutup' dengan melipatgandakan lot (martingale).",
            badgeMetric = "Stop -2%"
        ),
        TradingTip(
            id = "day_06",
            title = "Stop Overtrading: Batasi 2–3 Trade Berkualitas per Hari",
            punchline = "Kualitas eksekusi berbanding terbalik dengan jumlah klik Buy/Sell yang dilakukan.",
            category = TradingCategory.DAY_TRADING,
            impact = ImpactLevel.TINGGI,
            readMinutes = 2,
            whyItMatters = "Semakin banyak transaksi intraday, semakin besar biaya fee/spread yang menggerus modal dan semakin cepat fokus mental menurun (decision fatigue).",
            actionSteps = listOf(
                "Pasang aturan kuota maksimal 3 transaksi per hari.",
                "Setelah 2 kali profit beruntun atau target harian tercapai (+2R s/d +3R), kunci hari itu.",
                "Hitung total komisi/fee broker agar strategi tidak habis hanya untuk membayar biaya transaksi.",
                "Jauhi layar saat tidak ada pergerakan sesi aktif (jam makan siang sepi)."
            ),
            realExample = "Trader A melakukan 2 trade fokus dan berakhir +2,5R. Trader B melakukan 18 trade karena bosan dan berakhir -1,5R hanya akibat fee dan false breakout.",
            fatalMistake = "Menganggap trader profesional harus selalu punya posisi terbuka setiap saat.",
            badgeMetric = "Max 3/Hari"
        ),

        // SWING TRADING (6)
        TradingTip(
            id = "swing_01",
            title = "Selalu Ikuti Tren Besar di Weekly & Daily",
            punchline = "Angin belakang di timeframe besar jauh lebih memaafkan kesalahan timing entry.",
            category = TradingCategory.SWING_TRADING,
            impact = ImpactLevel.KRUSIAL,
            readMinutes = 2,
            whyItMatters = "Dalam swing trading kamu menahan posisi berhari-hari. Melawan tren institusi mingguan hanya menguras energi dan sering memicu breakdown beruntun.",
            actionSteps = listOf(
                "Mulai skrining setiap akhir pekan dari chart Weekly: cari struktur Higher High & Higher Low.",
                "Pastikan harga berada di atas MA 50 dan MA 200 di timeframe Daily untuk posisi Buy.",
                "Hindari menangkap pisau jatuh pada aset yang terus mencetak harga terendah baru.",
                "Pilih aset dengan momentum sektor yang sedang menguat bersama."
            ),
            realExample = "Daripada membeli saham downtrend yang terlihat 'murah' di bawah MA 200, swing trader memilih saham leader yang baru pullback ringan ke MA 20 saat tren Weekly naik kuat.",
            fatalMistake = "Membeli aset hanya karena sudah turun 50% dengan alasan 'sudah murah pasti naik lagi'.",
            badgeMetric = "Trend W1/D1"
        ),
        TradingTip(
            id = "swing_02",
            title = "Buy on Weakness di Area Support & Demand Kuat",
            punchline = "Keuntungan swing trader dibuat saat membeli di diskon, bukan saat mengejar euforia hijau.",
            category = TradingCategory.SWING_TRADING,
            impact = ImpactLevel.TINGGI,
            readMinutes = 2,
            whyItMatters = "Masuk saat harga sudah terbang jauh dari support membuat jarak Stop Loss sangat lebar dan memangkas rasio Risk-to-Reward secara drastis.",
            actionSteps = listOf(
                "Tandai zona support historis, area demand, atau garis MA 20/MA 50 Daily.",
                "Tunggu harga koreksi turun menuju zona tersebut dengan volume mengecil (tanda tekanan jual habis).",
                "Cari konfirmasi pantulan di Daily/H4 (pin bar, bullish engulfing, atau breakout trendline turun kecil).",
                "Masuk bertahap saat konfirmasi selesai — bukan menebak di tengah penurunan tajam."
            ),
            realExample = "Harga breakout di 1.000 lalu naik ke 1.180. Swing trader sabar menunggu pullback ke 1.020 dengan volume jual mengecil, sehingga SL cukup di 970 (risiko 5% untuk target 1.180–1.250).",
            fatalMistake = "FOMO beli tepat di puncak candle hijau panjang setelah berita viral di media sosial.",
            badgeMetric = "Pullback"
        ),
        TradingTip(
            id = "swing_03",
            title = "Beri Ruang Bernapas dengan ATR Stop Loss",
            punchline = "Swing butuh SL yang cukup longgar agar tidak tersapu fluktuasi normal harian.",
            category = TradingCategory.SWING_TRADING,
            impact = ImpactLevel.TINGGI,
            readMinutes = 3,
            whyItMatters = "Stop loss yang terlalu rapat di swing trading membuat kamu sering terkena 'whipsaw' — kena SL dulu baru kemudian harga terbang ke target awal.",
            actionSteps = listOf(
                "Aktifkan indikator ATR (14) di chart Daily untuk mengukur rata-rata gerak harian aset.",
                "Letakkan Stop Loss sejauh 1,5× hingga 2× nilai ATR di bawah area support kunci.",
                "Sesuaikan (kecilkan) ukuran lot agar nominal kerugian tetap ≤ 1%–2% modal walau jarak SL lebih lebar.",
                "Gunakan kalkulator Position Sizing di aplikasi ini sebelum order."
            ),
            realExample = "Aset berharga Rp5.000 dengan ATR harian Rp150. SL dipasang minimal Rp250–Rp300 di bawah support (di bawah noise harian), dan lot diperkecil agar risiko uang tetap tepat 1,5% modal.",
            fatalMistake = "Memasang SL seragam 'asal 3%' untuk semua aset tanpa peduli volatilitasnya berbeda.",
            badgeMetric = "1.5×–2× ATR"
        ),
        TradingTip(
            id = "swing_04",
            title = "Kunci Profit dengan Trailing Stop Bertahap",
            punchline = "Jangan biarkan posisi yang sudah profit +15% berbalik menjadi rugi -5%.",
            category = TradingCategory.SWING_TRADING,
            impact = ImpactLevel.TINGGI,
            readMinutes = 2,
            whyItMatters = "Tren kuat kadang berjalan jauh melebihi target awal. Trailing stop membiarkan profit tumbuh maksimal sekaligus melindungi hasil kerja keras jika tren mendadak patah.",
            actionSteps = listOf(
                "Saat profit mencapai 1R (setara jarak risiko awal), pindahkan Stop Loss ke titik Break-Even (BEP).",
                "Saat tren mencetak Higher Low baru di Daily, geser SL tepat di bawah Higher Low tersebut.",
                "Opsi sistematis: keluar posisi jika harga Daily close tegas di bawah MA 20.",
                "Hindari menggeser SL terlalu dekat dengan harga berjalan agar tidak tersenggol koreksi sehat."
            ),
            realExample = "Beli di 1.000, SL awal 940 (1R = 60). Saat harga mencapai 1.080, geser SL ke 1.005 (aman bebas rugi). Ketika naik ke 1.240 lalu Higher Low baru di 1.160, kunci SL di 1.150.",
            fatalMistake = "Menjual terlalu cepat saat baru hijau tipis, tapi membiarkan posisi merah ditahan berbulan-bulan.",
            badgeMetric = "Trailing SL"
        ),
        TradingTip(
            id = "swing_05",
            title = "Cek Kalender Ekonomi & Jadwal Earnings Sebelum Entry",
            punchline = "Gap harga akibat rilis berita besar dapat melompati Stop Loss secara ekstrem.",
            category = TradingCategory.SWING_TRADING,
            impact = ImpactLevel.WAJIB,
            readMinutes = 2,
            whyItMatters = "Berbeda dari day trading, posisi swing terekspos risiko menginap (overnight). Laporan keuangan (earnings), suku bunga bank sentral, atau data inflasi bisa memicu gap pembukaan 10%–20%.",
            actionSteps = listOf(
                "Periksa jadwal rilis earnings saham atau kalender makro (FOMC, CPI, BI Rate) untuk 1–2 minggu ke depan.",
                "Jika tidak siap menanggung risiko gap, kurangi separuh posisi atau tutup sebelum berita rilis.",
                "Waspadai likuiditas tipis menjelang libur panjang market.",
                "Jangan membuka posisi penuh tepat 1 hari sebelum pengumuman besar."
            ),
            realExample = "Saham teknologi sedang uptrend bagus, tapi besok malam merilis laporan kuartalan. Swing trader memilih menunggu rilis selesai dan melihat reaksi hari berikutnya daripada berjudi.",
            fatalMistake = "Masuk full size sehari sebelum pengumuman earnings lalu terjebak gap down tajam esok pagi.",
            badgeMetric = "Anti-Gap"
        ),
        TradingTip(
            id = "swing_06",
            title = "Gunakan Partial Take Profit (Jual Bertahap)",
            punchline = "Mengamankan sebagian keuntungan meredakan stres dan menjaga tren tetap bisa dinikmati.",
            category = TradingCategory.SWING_TRADING,
            impact = ImpactLevel.TINGGI,
            readMinutes = 2,
            whyItMatters = "Jarang ada trader yang tepat keluar di titik paling pucuk. Strategi keluar bertahap menggabungkan keamanan finansial dan peluang menangkap pergerakan besar.",
            actionSteps = listOf(
                "Tentukan 2 target: TP1 di resistance terdekat (minimal 1:2) dan TP2 di area ekspansi tren.",
                "Jual 50% posisi saat harga menyentuh TP1 untuk mengunci profit pasti.",
                "Segera pindahkan Stop Loss sisa 50% posisi ke harga masuk (BEP) agar trade menjadi 'bebas risiko'.",
                "Biarkan sisa posisi berjalan menggunakan trailing stop sampai tren patah."
            ),
            realExample = "Beli 10 lot di 2.000. Di 2.200 (TP1 / 2R), jual 5 lot dan geser SL sisa 5 lot ke 2.010. Kalau harga lanjut ke 2.500, bonus besar! Kalau turun balik, kamu tetap kantongi profit dari 5 lot pertama.",
            fatalMistake = "All-out di TP sangat sempit lalu panik mengejar beli lagi di harga yang jauh lebih tinggi.",
            badgeMetric = "50% / 50%"
        ),

        // ANTI BONCOS & RISK MANAGEMENT (4)
        TradingTip(
            id = "risk_01",
            title = "Rumus Wajib Position Sizing (Risiko ≤ 1%–2%)",
            punchline = "Bukan seberapa besar modalmu, tapi berapa banyak yang hilang jika analisa meleset.",
            category = TradingCategory.RISK_ANTI_BONCOS,
            impact = ImpactLevel.WAJIB,
            readMinutes = 2,
            whyItMatters = "Position sizing adalah satu-satunya pembeda paling nyata antara trader yang bertahan bertahun-tahun dengan yang bangkrut dalam satu bulan. Ini melindungi akun dari rentetan loss tak terduga.",
            actionSteps = listOf(
                "Hitung risiko uang: Modal × Persentase Risiko (misal 1%).",
                "Hitung jarak Stop Loss per unit: |Harga Entry − Harga Stop Loss|.",
                "Ukuran Posisi (Unit) = Risiko Uang ÷ Jarak Stop Loss per unit.",
                "Untuk saham IDX, bagi jumlah lembar dengan 100 untuk mendapatkan jumlah lot (bulatkan ke bawah)."
            ),
            realExample = "Modal Rp50.000.000, risiko 1% = Rp500.000. Entry saham 1.000, SL 950 (jarak Rp50/lembar). Jumlah = 500.000 ÷ 50 = 10.000 lembar (100 lot). Jika kena SL, rugi tepat Rp500.000.",
            fatalMistake = "Selalu membeli jumlah lot sama atau memakai 100% modal di satu posisi tanpa menghitung jarak SL.",
            badgeMetric = "1%–2% Rule"
        ),
        TradingTip(
            id = "risk_02",
            title = "Pahami Matematika Kejam Recovery Drawdown",
            punchline = "Kerugian bergerak linear, tapi usaha balik modal meroket eksponensial.",
            category = TradingCategory.RISK_ANTI_BONCOS,
            impact = ImpactLevel.KRUSIAL,
            readMinutes = 2,
            whyItMatters = "Saat modal terpotong dalam, kamu butuh persentase profit jauh lebih besar hanya untuk kembali ke titik nol. Menahan loss kecil jauh lebih mudah daripada mengejar recovery mustahil.",
            actionSteps = listOf(
                "Rugi 10% hanya butuh +11,1% untuk balik modal (masih sangat wajar).",
                "Rugi 30% butuh +42,9% untuk balik modal.",
                "Rugi 50% butuh +100% (melipatgandakan akun!) hanya untuk impas.",
                "Gunakan tab Kalkulator > Recovery Rugi di aplikasi ini untuk melihat grafiknya secara langsung."
            ),
            realExample = "Akun Rp100 juta yang rugi 50% tinggal Rp50 juta. Untuk balik ke Rp100 juta lagi, kamu tidak cukup untung 50% (hanya jadi Rp75 juta), melainkan wajib profit +100%.",
            fatalMistake = "Meremehkan drawdown -25% karena merasa nanti gampang dibayar dengan sekali all-in.",
            badgeMetric = "-50% = +100%"
        ),
        TradingTip(
            id = "risk_03",
            title = "Jaga Risk-to-Reward Minimal 1:2 di Setiap Entry",
            punchline = "Kamu tidak perlu selalu benar untuk menghasilkan uang dari pasar finansial.",
            category = TradingCategory.RISK_ANTI_BONCOS,
            impact = ImpactLevel.KRUSIAL,
            readMinutes = 2,
            whyItMatters = "Banyak pemula mencari strategi win rate 90% padahal mustahil. Dengan rasio R:R 1:2, bahkan jika kamu salah 60% dari waktu pun, saldo akunmu tetap tumbuh positif.",
            actionSteps = listOf(
                "Ukur jarak Entry ke Support/SL (1R) dan jarak Entry ke Resistance/TP realistis.",
                "Jika potensi target profit kurang dari 2× risiko (misal hanya 1:0,8), BATALKAN transaksi.",
                "Jangan memaksa target terlalu jauh menembus resistance kuat hanya agar terlihat 1:3.",
                "Pantau rasio rata-rata kemenangan vs rata-rata kerugian di jurnal tiap bulan."
            ),
            realExample = "Dari 10 trade dengan risiko Rp200.000 & target Rp400.000 (1:2): 6 kali kalah (-Rp1.200.000) dan hanya 4 kali menang (+Rp1.600.000) → Hasil bersih tetap PROFIT +Rp400.000!",
            fatalMistake = "Trading dengan risiko Rp500.000 demi mengejar untung Rp150.000 (R:R terbalik) — 1x salah menghapus 3x benar.",
            badgeMetric = "Min 1:2 R:R"
        ),
        TradingTip(
            id = "risk_04",
            title = "Batasi Eksposur & Korelasi Portofolio",
            punchline = "Membuka 4 posisi di sektor yang sama artinya risiko bukan 4×1%, tapi 1×4% sekaligus.",
            category = TradingCategory.RISK_ANTI_BONCOS,
            impact = ImpactLevel.TINGGI,
            readMinutes = 2,
            whyItMatters = "Aset dalam sektor atau pasangan mata uang yang berkorelasi sering jatuh bersamaan saat terjadi sentimen negatif mendadak, menghancurkan ilusi diversifikasi.",
            actionSteps = listOf(
                "Tetapkan batas total risiko aktif bersamaan (Portfolio Heat) maksimal 4%–6% dari modal.",
                "Jangan buka posisi searah pada 3–4 saham bank/komoditas atau altcoin yang bergerak identik sekaligus.",
                "Jika punya beberapa posisi terbuka, hitung skenario terburuk: 'Bagaimana jika semuanya kena SL hari ini?'",
                "Sediakan porsi cash untuk fleksibilitas saat peluang terbaik benar-benar muncul."
            ),
            realExample = "Punya 4 posisi Buy di koin/saham sektor yang sama masing-masing risiko 2%. Saat pasar drop serentak, akun langsung terpangkas 8% hanya dalam satu kejadian.",
            fatalMistake = "Merasa sudah aman karena 'sudah diversifikasi ke 5 aset' padahal kelimanya selalu merah bareng.",
            badgeMetric = "Heat ≤ 6%"
        ),

        // PSYCHOLOGY & DISCIPLINE (4)
        TradingTip(
            id = "psy_01",
            title = "Bunuh Kebiasaan Revenge Trading & FOMO",
            punchline = "Kerugian terbesar di akun jarang datang dari market — hampir selalu dari tombol kedua setelah rugi.",
            category = TradingCategory.PSYCHOLOGY,
            impact = ImpactLevel.KRUSIAL,
            readMinutes = 2,
            whyItMatters = "Setelah kena Stop Loss, otak memicu hormon stres dan rasa ego terluka yang membuat kita ingin membuktikan diri benar. Di momen itu kualitas analisa turun mendekati nol.",
            actionSteps = listOf(
                "Terapkan aturan 'Cool-Down': wajib jeda minimal 30 menit – 2 jam setelah kena SL yang memicu emosi.",
                "Gunakan fitur Cek Mental di tab Checklist sebelum membuka order.",
                "Ingatkan diri sendiri: 'Akan selalu ada peluang baru besok, tapi modal saya terbatas.'",
                "Hapus notifikasi harga berlebih dan grup sinyal yang memicu rasa tertinggal (FOMO)."
            ),
            realExample = "Setelah loss Rp300.000 di pagi hari, trader sadar detak jantungnya cepat. Ia memilih jalan kaki dan makan siang, lalu mendapati kondisi market memang sedang jebakan bolak-balik.",
            fatalMistake = "Langsung membalas posisi Buy menjadi Sell (flip) tanpa analisa dengan ukuran lot berlipat ganda.",
            badgeMetric = "Jeda Emosi"
        ),
        TradingTip(
            id = "psy_02",
            title = "Catat Setiap Trade di Jurnal (Win & Loss)",
            punchline = "Apa yang tidak diukur tidak bisa diperbaiki — jurnal adalah mentor paling jujurmu.",
            category = TradingCategory.PSYCHOLOGY,
            impact = ImpactLevel.TINGGI,
            readMinutes = 2,
            whyItMatters = "Ingatan manusia bias: kita cenderung mengingat profit besar dan melupakan kesalahan bodoh berulang. Data jurnal mengungkap kebocoran modal terbesarmu secara hitam di atas putih.",
            actionSteps = listOf(
                "Simpan tangkapan layar chart saat Entry dan saat Exit.",
                "Catat 5 hal singkat: Setup apa, Risiko/R:R, Hasil (R-multiple), Kondisi Emosi, dan Pelajaran.",
                "Evaluasi jurnal setiap akhir pekan (30 menit cukup) untuk mencari pola kesalahan berulang.",
                "Berikan nilai pada kepatuhan rencana, bukan hanya nominal profit atau rugi."
            ),
            realExample = "Setelah mereview 30 trade di jurnal, seorang trader baru sadar 80% kerugiannya berasal dari transaksi di jam malam saat lelah dan melawan tren H1. Begitu dihapus, hasilnya berbalik positif.",
            fatalMistake = "Menutup platform begitu kena rugi dan enggan meninjau kembali apa yang sebenarnya salah.",
            badgeMetric = "Audit 20 Trade"
        ),
        TradingTip(
            id = "psy_03",
            title = "Terima Rugi Sebagai Biaya Bisnis Normal",
            punchline = "Sama seperti toko membayar listrik & sewa, trader membayar Stop Loss untuk membeli peluang.",
            category = TradingCategory.PSYCHOLOGY,
            impact = ImpactLevel.TINGGI,
            readMinutes = 2,
            whyItMatters = "Menuntut diri 100% profit membuatmu takut cut loss, menahan kerugian terlalu lama, dan ragu saat sinyal bagus muncul kembali.",
            actionSteps = listOf(
                "Anggap eksekusi Stop Loss yang sesuai rencana sebagai 'Trade Sukses' secara disiplin.",
                "Ukur performa dalam satuan R (misal +2R, -1R) bukan nilai nominal rupiah kebutuhan hidup.",
                "Jangan pernah trading dengan 'uang panas' (uang kebutuhan bulanan, cicilan, atau pinjaman).",
                "Pastikan uang yang dipakai trading adalah modal dingin yang siap mengalami fluktuasi."
            ),
            realExample = "Trader profesional bisa tetap tenang menikmati akhir pekan meski kena 2 SL berturut-turut, karena keduanya masing-masing terkunci rapi -1R sesuai rencana.",
            fatalMistake = "Menggunakan uang tabungan darurat atau utang sehingga setiap pergerakan merah terasa seperti ancaman hidup.",
            badgeMetric = "Uang Dingin"
        ),
        TradingTip(
            id = "psy_04",
            title = "Detoks Layar: Jangan Pantau Chart Tiap Detik",
            punchline = "Semakin sering menatap candle berjalan, semakin besar godaan merusak rencana sendiri.",
            category = TradingCategory.PSYCHOLOGY,
            impact = ImpactLevel.TINGGI,
            readMinutes = 2,
            whyItMatters = "Melihat fluktuasi naik-turun kecil di posisi aktif memicu ketakutan palsu sehingga kamu cenderung menutup profit terlalu cepat atau menggeser SL secara impulsif.",
            actionSteps = listOf(
                "Pasang Order Entry, Stop Loss, dan Take Profit secara lengkap, lalu aktifkan Alarm Harga (Alert).",
                "Gunakan prinsip 'Set & Forget' — cek ulang hanya pada penutupan candle timeframe utamamu.",
                "Pisahkan HP/tab chart dari aktivitas kerja utama dan waktu istirahat keluarga.",
                "Tidur cukup: kurang tidur menurunkan kemampuan kontrol risiko setara kelelahan berat."
            ),
            realExample = "Setelah SL & TP dipasang pada posisi swing H4, trader menutup aplikasi dan hanya membuka 4 jam sekali saat candle baru terbentuk. Hasilnya tidak lagi gatal cut-profit prematur.",
            fatalMistake = "Begadang memandangi grafik detik demi detik lalu panik menutup posisi tepat sebelum harga melesat.",
            badgeMetric = "Set & Forget"
        )
    )

    val checklistItems: List<ChecklistItem> = listOf(
        // DAY TRADING
        ChecklistItem("c_day_1", ChecklistCategory.DAY, "15 menit pertama sudah lewat & Opening Range jelas", "Hindari fakeout dan spread lebar di pembukaan sesi.", true),
        ChecklistItem("c_day_2", ChecklistCategory.DAY, "Tren H1 selaras dengan zona M15", "Jangan lawan arus besar hanya karena sinyal M5."),
        ChecklistItem("c_day_3", ChecklistCategory.DAY, "Setup termasuk 1–2 pola A+ andalan saya", "Jika kurang meyakinkan atau hanya iseng, wajib SKIP.", true),
        ChecklistItem("c_day_4", ChecklistCategory.DAY, "Hard Stop Loss & ukuran lot sudah dihitung (≤ 1%)", "Gunakan kalkulator sebelum menekan tombol Entry.", true),
        ChecklistItem("c_day_5", ChecklistCategory.DAY, "Risk-to-Reward ratio minimal 1:2", "Target profit realistis di bawah resistance/di atas support."),
        ChecklistItem("c_day_6", ChecklistCategory.DAY, "Batas loss harian (2%–3% / 2x loss) belum tersentuh", "Jika sudah kena limit harian, tutup platform hari ini.", true),
        ChecklistItem("c_day_7", ChecklistCategory.DAY, "Tidak ada berita high-impact dalam 30 menit ke depan", "Waspadai lonjakan spread mendadak saat rilis news."),

        // SWING TRADING
        ChecklistItem("c_swg_1", ChecklistCategory.SWING, "Tren Weekly & Daily mendukung arah posisi", "Untuk Buy, pastikan struktur Higher High / di atas MA kunci.", true),
        ChecklistItem("c_swg_2", ChecklistCategory.SWING, "Entry di area support/pullback (tidak mengejar hijau)", "Hindari beli di pucuk setelah candle lonjakan panjang.", true),
        ChecklistItem("c_swg_3", ChecklistCategory.SWING, "Jarak Stop Loss memakai buffer volatilitas (ATR)", "Cukup longgar dari noise harian tapi risiko uang tetap ≤ 2%.", true),
        ChecklistItem("c_swg_4", ChecklistCategory.SWING, "Sudah cek jadwal Earnings & kalender makro 2 minggu", "Hindari kejutan gap pembukaan akibat rilis laporan besar.", true),
        ChecklistItem("c_swg_5", ChecklistCategory.SWING, "Rencana TP1 (partial) & Trailing Stop sudah ditentukan", "Tentukan titik aman untuk menggeser SL ke Break-Even."),
        ChecklistItem("c_swg_6", ChecklistCategory.SWING, "Total eksposur korelasi portofolio ≤ 6%", "Pastikan tidak menumpuk risiko di satu sektor yang sama."),

        // MENTAL & ANTI-BONCOS
        ChecklistItem("c_men_1", ChecklistCategory.MENTAL, "Kondisi pikiran tenang, fokus, & cukup tidur", "Kelelahan fisik membuat kontrol risiko turun drastis.", true),
        ChecklistItem("c_men_2", ChecklistCategory.MENTAL, "Tidak sedang ingin balas dendam (revenge) dari rugi lalu", "Jeda 2 jam wajib dilakukan jika baru mengalami SL emosional.", true),
        ChecklistItem("c_men_3", ChecklistCategory.MENTAL, "Tidak masuk karena FOMO atau grup sinyal", "Setiap klik harus dari analisa & tanggung jawab sendiri.", true),
        ChecklistItem("c_men_4", ChecklistCategory.MENTAL, "Siap ikhlas menerima kerugian sebesar 1R jika SL kena", "Anggap stop loss sebagai biaya bisnis yang sudah direncanakan."),
        ChecklistItem("c_men_5", ChecklistCategory.MENTAL, "Menggunakan uang dingin (bukan kebutuhan hidup/utang)", "Uang panas merusak objektivitas di setiap candle merah.", true)
    )
}
