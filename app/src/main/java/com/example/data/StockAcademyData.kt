package com.example.data

import com.example.model.CourseLevel
import com.example.model.CourseLesson
import com.example.model.CourseModule
import com.example.model.LessonSection
import com.example.model.QuizQuestion

object StockAcademyData {

    val modules: List<CourseModule> = listOf(
        CourseModule(
            id = "mod_1",
            numberLabel = "M1",
            title = "Fondasi Pasar Modal & Cara Kerja Saham",
            description = "Pahami cara kerja saham, ekosistem BEI, order book, dan persiapan modal dingin.",
            level = CourseLevel.BEGINNER,
            estimatedMinutes = 14,
            lessons = listOf(
                CourseLesson(
                    id = "l_1_1",
                    moduleId = "mod_1",
                    code = "1.1",
                    title = "Apa Itu Saham & Mengapa Harga Naik Turun",
                    summary = "Memahami hakikat kepemilikan bisnis dan hukum penawaran-permintaan di bursa.",
                    readMinutes = 3,
                    sections = listOf(
                        LessonSection(
                            "Saham = Bukti Kepemilikan Bisnis",
                            "Ketika membeli saham sebuah perusahaan terbuka (Tbk), kamu resmi menjadi salah satu pemilik perusahaan tersebut. Ada dua sumber keuntungan utama: Capital Gain (selisih harga jual lebih tinggi dari harga beli) dan Dividen (pembagian laba bersih perusahaan)."
                        ),
                        LessonSection(
                            "Mengapa Harga Berubah Tiap Detik?",
                            "Di bursa tidak ada harga tetap. Harga bergerak karena pertemuan ekspektasi antara pembeli (demand) dan penjual (supply). Berita laba tumbuh, ekspansi bisnis, suku bunga, dan arus dana besar membuat minat beli meningkat sehingga harga terdorong naik."
                        ),
                        LessonSection(
                            "Beda Investor vs Trader",
                            "Investor berfokus pada nilai intrinsik bisnis untuk jangka panjang (tahunan). Trader berfokus memanfaatkan perubahan harga dan momentum (harian/mingguan) dengan bantuan struktur teknikal dan disiplin risiko ketat."
                        )
                    ),
                    keyRuleLabel = "PERSAMAAN DASAR KEUNTUNGAN",
                    keyRuleContent = "Total Return = (Harga Jual - Harga Beli) + Dividen - Biaya Transaksi",
                    caseStudy = "Beli 10 lot (1.000 lembar) saham Rp2.000 = Rp2.000.000. Setahun kemudian harga naik ke Rp2.400 (+Rp400.000) dan mendapat dividen Rp100/lembar (+Rp100.000). Total return kotor Rp500.000 (+25%).",
                    takeaway = "Saham bukan tiket lotre acak — di balik setiap kode 4 huruf selalu ada bisnis nyata dan arus uang."
                ),
                CourseLesson(
                    id = "l_1_2",
                    moduleId = "mod_1",
                    code = "1.2",
                    title = "Ekosistem Pasar Modal Indonesia",
                    summary = "Kenali peran OJK, BEI, KPEI, KSEI, dan sekuritas agar investasimu aman.",
                    readMinutes = 3,
                    sections = listOf(
                        LessonSection(
                            "Pengawas & Penyelenggara Resmi",
                            "OJK (Otoritas Jasa Keuangan) adalah wasit yang mengawasi seluruh industri agar bebas penipuan. BEI (Bursa Efek Indonesia) adalah tempat berlangsungnya transaksi jual beli saham secara elektronik."
                        ),
                        LessonSection(
                            "Penyimpanan Aman di KSEI & KPEI",
                            "Saham yang kamu beli tidak disimpan oleh broker, melainkan tercatat atas namamu di KSEI (Kustodian Sentral Efek Indonesia) melalui nomor SID. KPEI menjamin penyelesaian transaksi sehingga uang dan saham selalu berpindah dengan sah."
                        ),
                        LessonSection(
                            "Peran Perusahaan Sekuritas & RDN",
                            "Sekuritas hanyalah perantara (pintu masuk) untuk mengirim order ke BEI. Uangmu disimpan di Rekening Dana Nasabah (RDN) atas nama pribadi di bank resmi — terpisah dari uang operasional sekuritas."
                        )
                    ),
                    keyRuleLabel = "CEK LEGALITAS WAJIB",
                    keyRuleContent = "OJK (Pengawas) • BEI (Bursa) • KPEI (Kliring) • KSEI (Simpanan) • RDN atas nama pribadi",
                    caseStudy = "Jika suatu perusahaan sekuritas tiba-tiba bermasalah, kepemilikan sahammu tetap tercatat aman di KSEI (bisa dicek via AKSes KSEI) dan dapat dipindahkan ke sekuritas resmi lain.",
                    takeaway = "Selalu pastikan kamu memiliki akun resmi ber-SID dan bertransaksi lewat sekuritas berizin OJK."
                ),
                CourseLesson(
                    id = "l_1_3",
                    moduleId = "mod_1",
                    code = "1.3",
                    title = "Order Book, Lot, Fraksi Harga & Jam Bursa",
                    summary = "Cara membaca antrean Bid/Offer, memahami tick harga, dan biaya jual beli.",
                    readMinutes = 4,
                    sections = listOf(
                        LessonSection(
                            "Satuan Lot & Antrean Bid/Offer",
                            "Di pasar reguler BEI, pembelian wajib kelipatan 1 lot (100 lembar). Bid adalah daftar harga pembeli mengantre; Offer (Ask) adalah daftar harga penjual menawarkan barang."
                        ),
                        LessonSection(
                            "Fraksi Harga (Tick Size) di BEI",
                            "Kenaikan/penurunan minimal diatur berdasarkan rentang harga: di bawah Rp200 (tick Rp1), Rp200–Rp498 (Rp2), Rp500–Rp1.995 (Rp5), Rp2.000–Rp4.990 (Rp10), dan di atas Rp5.000 (Rp25)."
                        ),
                        LessonSection(
                            "Jam Sesi & Settlement T+2",
                            "Perdagangan berlangsung Senin–Jumat dalam Sesi I (pagi) dan Sesi II (siang–sore) dengan masa jeda istirahat di tengah hari. Uang hasil penjualan saham akan cair penuh ke RDN dalam 2 hari bursa (T+2)."
                        )
                    ),
                    keyRuleLabel = "BIAYA TRANSAKSI UMUM",
                    keyRuleContent = "Fee Beli ±0,15%  |  Fee Jual ±0,25% (sudah termasuk pajak PPh final 0,1%)",
                    caseStudy = "Membeli saham harga Rp1.000 sebanyak 10 lot (Rp1.000.000) dikenai fee beli ±Rp1.500. Jika langsung jual di Rp1.000 lagi, kamu tetap rugi ±Rp4.000 akibat fee bolak-balik — itulah sebabnya spread dan overtrading menggerus modal.",
                    takeaway = "Kuasai mekanisme order book dan biaya transaksi agar keuntunganmu tidak habis dimakan fee."
                ),
                CourseLesson(
                    id = "l_1_4",
                    moduleId = "mod_1",
                    code = "1.4",
                    title = "Persiapan Keuangan & Uang Dingin",
                    summary = "Pondasi wajib sebelum menyetor rupiah pertama ke rekening saham.",
                    readMinutes = 4,
                    sections = listOf(
                        LessonSection(
                            "Uang Dingin adalah Syarat Mutlak",
                            "Gunakan hanya uang yang tidak diperlukan untuk kebutuhan hidup, cicilan, atau biaya pendidikan minimal 1–3 tahun ke depan. Uang pinjaman/utang membuat emosi meledak saat market terkoreksi."
                        ),
                        LessonSection(
                            "Bangun Dana Darurat Terlebih Dahulu",
                            "Minimal siapkan dana darurat 6× pengeluaran bulanan di rekening likuid/reksadana pasar uang sebelum memperbesar porsi saham."
                        ),
                        LessonSection(
                            "Mulai Kecil untuk Melatih Disiplin",
                            "Jangan langsung setor tabungan penuh di bulan pertama. Anggap 3–6 bulan pertama sebagai 'biaya belajar proses' dengan ukuran modal kecil sampai jurnal transaksimu konsisten."
                        )
                    ),
                    keyRuleLabel = "URUTAN PRIORITAS KEUANGAN",
                    keyRuleContent = "1. Lunasi utang konsumtif  →  2. Dana darurat  →  3. Asuransi dasar  →  4. Modal saham",
                    caseStudy = "Dua pemula sama-sama punya Rp50 juta. Andi menyetor semua tanpa dana darurat; saat laptop rusak ia terpaksa menjual saham di harga rugi -18%. Budi menyisihkan Rp30 juta dana darurat dan hanya memakai Rp20 juta — ia bisa tetap tenang mengikuti rencana.",
                    takeaway = "Ketenangan pikiran adalah indikator teknikal paling mahal yang tidak tersedia di chart mana pun."
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    id = "q_1_1",
                    question = "Berapa jumlah lembar saham dalam 1 lot di pasar reguler BEI?",
                    options = listOf("10 lembar", "50 lembar", "100 lembar", "1.000 lembar"),
                    correctIndex = 2,
                    explanation = "Di pasar reguler BEI, 1 lot selalu sama dengan 100 lembar saham."
                ),
                QuizQuestion(
                    id = "q_1_2",
                    question = "Lembaga mana yang mencatat dan menyimpan kepemilikan saham secara resmi atas nama investor?",
                    options = listOf("KSEI", "Bank umum biasa", "Grup komunitas saham", "Kementerian Perdagangan"),
                    correctIndex = 0,
                    explanation = "KSEI menyimpan catatan kepemilikan efekmu secara resmi di luar perusahaan sekuritas."
                ),
                QuizQuestion(
                    id = "q_1_3",
                    question = "Apa arti istilah 'Uang Dingin' dalam berinvestasi/trading saham?",
                    options = listOf(
                        "Uang hasil pinjaman bank berbunga rendah",
                        "Dana nganggur di luar kebutuhan hidup dan dana darurat",
                        "Uang khusus untuk membeli saham saat musim dingin",
                        "Dana kas yang wajib dihabiskan dalam 1 hari"
                    ),
                    correctIndex = 1,
                    explanation = "Uang dingin adalah dana yang aman berfluktuasi tanpa mengganggu kebutuhan hidup sehari-hari."
                )
            )
        ),
        CourseModule(
            id = "mod_2",
            numberLabel = "M2",
            title = "Analisis Fundamental & Membaca Laporan Keuangan",
            description = "Nilai kesehatan bisnis, laba, utang, rasio valuasi murah/mahal, serta dividen.",
            level = CourseLevel.BEGINNER,
            estimatedMinutes = 16,
            lessons = listOf(
                CourseLesson(
                    id = "l_2_1",
                    moduleId = "mod_2",
                    code = "2.1",
                    title = "3 Laporan Keuangan Utama Emiten",
                    summary = "Cara cepat membaca Laba Rugi, Neraca, dan Arus Kas tanpa pusing akuntansi.",
                    readMinutes = 4,
                    sections = listOf(
                        LessonSection(
                            "Laporan Laba Rugi (Income Statement)",
                            "Menjawab pertanyaan: 'Apakah bisnis ini mencetak untung?' Fokus pada pertumbuhan Penjualan (Revenue), Laba Kotor, Laba Usaha, hingga Laba Bersih (Net Income) dibandingkan tahun lalu (YoY)."
                        ),
                        LessonSection(
                            "Neraca (Balance Sheet)",
                            "Menunjukkan foto kekayaan perusahaan pada satu tanggal: Aset = Liabilitas (Utang) + Ekuitas (Modal Bersih). Perusahaan sehat umumnya punya kas memadai dan ekuitas yang terus bertumbuh."
                        ),
                        LessonSection(
                            "Laporan Arus Kas (Cash Flow)",
                            "Laba di kertas bisa dimodifikasi, tetapi uang tunai sulit dipalsukan. Pastikan Arus Kas Operasi (CFO) bernilai positif dan mendekati laba bersih — pertanda penjualan benar-benar menjadi uang tunai."
                        )
                    ),
                    keyRuleLabel = "TIGA TANYA CEPAT FUNDAMENTAL",
                    keyRuleContent = "1. Laba naik? (Laba Rugi)  •  2. Utang aman? (Neraca)  •  3. Kas masuk nyata? (Arus Kas)",
                    caseStudy = "Emiten A melaporkan laba bersih Rp100 miliar tapi arus kas operasinya minus -Rp40 miliar karena piutang menumpuk tak tertagih. Sebaliknya Emiten B mencetak laba Rp80 miliar dengan kas operasi +Rp95 miliar — kualitas Emiten B jauh lebih kokoh.",
                    takeaway = "Laba adalah opini akuntansi; arus kas operasi positif adalah fakta kesehatan bisnis."
                ),
                CourseLesson(
                    id = "l_2_2",
                    moduleId = "mod_2",
                    code = "2.2",
                    title = "Rasio Profitabilitas & Keamanan Utang",
                    summary = "Menguasai EPS, ROE, ROA, NPM, dan DER untuk menyaring saham unggulan.",
                    readMinutes = 4,
                    sections = listOf(
                        LessonSection(
                            "EPS & NPM (Mesin Penghasil Laba)",
                            "EPS (Earning Per Share) adalah laba bersih dibagi jumlah saham beredar. NPM (Net Profit Margin) menunjukkan berapa persen dari penjualan yang benar-benar menjadi laba bersih akhir."
                        ),
                        LessonSection(
                            "ROE & ROA (Efisiensi Modal)",
                            "ROE mengukur seberapa cepat modal sendiri menghasilkan laba (di atas 15% umumnya menarik). ROA mengukur efisiensi seluruh aset termasuk yang didanai utang."
                        ),
                        LessonSection(
                            "DER (Batas Aman Utang)",
                            "Debt to Equity Ratio membandingkan total utang terhadap modal sendiri. Untuk emiten non-bank, DER ≤ 1× umumnya sehat. Khusus bank, DER tinggi adalah hal wajar karena simpanan nasabah dihitung sebagai kewajiban."
                        )
                    ),
                    keyRuleLabel = "SCREENING KUALITAS AWAL",
                    keyRuleContent = "EPS naik 3 tahun  •  ROE ≥ 15%  •  NPM stabil/naik  •  DER non-bank ≤ 1,0×",
                    caseStudy = "Jika modal sendiri Rp1 triliun dan laba bersih Rp200 miliar, maka ROE = 20%. Jika utang berbunga hanya Rp300 miliar (DER 0,3×), artinya keuntungan tinggi tersebut dicapai tanpa risiko utang besar.",
                    takeaway = "Jangan hanya melihat angka satu tahun — selalu lihat tren rasio selama minimal 3 tahun terakhir."
                ),
                CourseLesson(
                    id = "l_2_3",
                    moduleId = "mod_2",
                    code = "2.3",
                    title = "Valuasi Saham: PER, PBV & Bahaya Value Trap",
                    summary = "Membedakan saham yang benar-benar diskon vs saham murah karena bisnisnya rusak.",
                    readMinutes = 4,
                    sections = listOf(
                        LessonSection(
                            "PER (Price to Earnings Ratio)",
                            "Rumus: Harga ÷ EPS. Menunjukkan berapa kali laba tahunan yang kamu bayar. Bandingkan PER saat ini dengan rata-rata historis saham itu sendiri (PER Band) serta emiten seindustri."
                        ),
                        LessonSection(
                            "PBV (Price to Book Value)",
                            "Rumus: Harga ÷ Nilai Buku per Lembar. Populer untuk bank, asuransi, dan properti. PBV < 1× berarti harga pasar di bawah nilai bersih aset di pembukuan."
                        ),
                        LessonSection(
                            "Waspadai Value Trap",
                            "Saham yang terlihat 'murah banget' (PER 3×, PBV 0,4×) belum tentu peluang emas. Jika laba terus merosot atau produknya ditinggalkan zaman, harga bisa terus jatuh dan menjadi jebakan."
                        )
                    ),
                    keyRuleLabel = "HARGA ≠ NILAI",
                    keyRuleContent = "Saham Rp100 bisa MAHAL (rugi terus) • Saham Rp10.000 bisa MURAH (laba bertumbuh kuat)",
                    caseStudy = "Emiten komoditas mencetak laba puncak sehingga PER terlihat cuma 3×. Namun begitu harga komoditas turun tahun depan, labanya jatuh 70% sehingga PER melonjak jadi 10× dan harga saham ikut merosot tajam.",
                    takeaway = "Saham terbaik adalah bisnis bagus di harga wajar atau diskon — bukan bisnis sekarat di harga receh."
                ),
                CourseLesson(
                    id = "l_2_4",
                    moduleId = "mod_2",
                    code = "2.4",
                    title = "Aksi Korporasi: Dividen, Stock Split & Right Issue",
                    summary = "Pahami dampaknya pada harga pasar dan cara menghindari dividend trap.",
                    readMinutes = 4,
                    sections = listOf(
                        LessonSection(
                            "Strategi Dividen & Risiko Dividend Trap",
                            "Pegang saham hingga penutupan Cum Date untuk berhak atas dividen. Hati-hati membeli tinggi hanya demi dividen besar: pada pagi Ex Date harga saham sering terkoreksi sama besar atau melebihi nilai dividennya."
                        ),
                        LessonSection(
                            "Stock Split vs Reverse Split",
                            "Stock split memecah 1 lembar menjadi beberapa lembar sehingga harga terlihat lebih terjangkau dan likuiditas naik (nilai total tetap sama). Reverse split sebaliknya dan kerap menjadi sinyal kewaspadaan."
                        ),
                        LessonSection(
                            "Right Issue & Buyback",
                            "Right Issue menerbitkan saham baru (waspadai dilusi jika kamu tidak menebus). Buyback berarti perusahaan membeli kembali sahamnya sendiri — sering menjadi sinyal kepercayaan manajemen pada harga wajar."
                        )
                    ),
                    keyRuleLabel = "RUMUS DIVIDEND YIELD",
                    keyRuleContent = "Dividend Yield (%) = (Dividen per Lembar ÷ Harga Beli Kamu) × 100%",
                    caseStudy = "Membeli saham Rp2.000 dengan dividen Rp160 memberi Yield 8%. Namun jika kamu FOMO membeli di Rp2.300 tepat sebelum Cum Date lalu jatuh ke Rp2.050 di Ex Date, kerugian harga (-Rp250) lebih besar dari dividen yang didapat (+Rp160).",
                    takeaway = "Jika ingin mengoleksi saham dividen, cicil jauh-jauh hari sebelum euforia Cum Date tiba."
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    id = "q_2_1",
                    question = "Apa risiko utama membeli saham dengan PER sangat rendah (misal 3×) tanpa mengecek tren laba?",
                    options = listOf(
                        "Pasti langsung naik 300%",
                        "Value trap — laba bisa terus menyusut ke depan",
                        "Otomatis berubah menjadi saham Blue Chip",
                        "Tidak bisa dijual di BEI"
                    ),
                    correctIndex = 1,
                    explanation = "PER rendah pada bisnis yang labanya menurun sering disebut value trap."
                ),
                QuizQuestion(
                    id = "q_2_2",
                    question = "Kapan batas terakhir memegang saham agar tetap berhak menerima dividen?",
                    options = listOf("Ex Date", "Payment Date", "Cum Date (penutupan pasar)", "Saat RUPS belum dimulai"),
                    correctIndex = 2,
                    explanation = "Investor yang memegang saham hingga penutupan bursa pada Cum Date tercatat berhak menerima dividen."
                ),
                QuizQuestion(
                    id = "q_2_3",
                    question = "Rasio mana yang paling tepat mengukur efisiensi perusahaan mencetak laba dari modal sendiri?",
                    options = listOf("DER", "ROE", "PBV", "Spread"),
                    correctIndex = 1,
                    explanation = "ROE (Return on Equity) = Laba Bersih ÷ Ekuitas × 100%."
                )
            )
        ),
        CourseModule(
            id = "mod_3",
            numberLabel = "M3",
            title = "Analisis Teknikal & Price Action Tuntas",
            description = "Baca candlestick, struktur tren, support/resistance, volume, dan indikator utama.",
            level = CourseLevel.INTERMEDIATE,
            estimatedMinutes = 18,
            lessons = listOf(
                CourseLesson(
                    id = "l_3_1",
                    moduleId = "mod_3",
                    code = "3.1",
                    title = "Anatomi Candlestick & Psikologi Pasar",
                    summary = "Mengartikan ukuran body dan ekor candle sebagai cerita pertarungan buyer vs seller.",
                    readMinutes = 4,
                    sections = listOf(
                        LessonSection(
                            "Body & Ekor (Wick) adalah Cerita Nyata",
                            "Body panjang hijau menunjukkan dominasi kuat pembeli dari buka sampai tutup. Ekor bawah panjang (Hammer/Pin Bar) di area support menunjukkan penjual sempat menekan namun pembeli berhasil menyerap habis."
                        ),
                        LessonSection(
                            "3 Pola Pembalikan Paling Andal",
                            "Fokus cukup pada 3 pola sederhana: Bullish/Bearish Engulfing (candle baru menelan penuh candle sebelumnya), Pin Bar/Hammer (penolakan harga tajam), dan Doji (tanda keraguan pasar)."
                        ),
                        LessonSection(
                            "Lokasi Lebih Penting dari Bentuk Pola",
                            "Hammer yang muncul di tengah chart sideways tidak berarti apa-apa. Hammer yang muncul persis di area Support kuat atau MA 50 dengan volume naik memiliki probabilitas tinggi."
                        )
                    ),
                    keyRuleLabel = "ATURAN EMAS CANDLESTICK",
                    keyRuleContent = "Konfirmasi wajib: Pola Candle + Lokasi Support/Resistance + Volume di atas rata-rata",
                    caseStudy = "Setelah turun 5 hari menyentuh support 1.400, muncul candle Pin Bar dengan ekor bawah panjang sampai 1.380 dan ditutup di 1.430 disertai volume 2× rata-rata — indikasi tekanan jual mulai habis.",
                    takeaway = "Tidak perlu menghafal 50 nama pola candle — pahami saja siapa yang sedang menang di area kunci."
                ),
                CourseLesson(
                    id = "l_3_2",
                    moduleId = "mod_3",
                    code = "3.2",
                    title = "Struktur Tren & Zona Support/Resistance",
                    summary = "Identifikasi Uptrend, Downtrend, Sideways, dan cara menggambar area kunci yang akurat.",
                    readMinutes = 5,
                    sections = listOf(
                        LessonSection(
                            "Tiga Fase Arah Harga",
                            "Uptrend = Higher High (HH) & Higher Low (HL). Downtrend = Lower High (LH) & Lower Low (LL). Sideways = harga terjebak dalam kotak rentang mendatar. Selalu tandai fase ini sebelum membuka indikator lain."
                        ),
                        LessonSection(
                            "Support & Resistance adalah ZONA",
                            "Jangan menggambar S/R sebagai garis tipis kaku 1 angka. Perlakukan sebagai pita/zona harga tempat beberapa puncak atau lembah historis berulang kali memantul."
                        ),
                        LessonSection(
                            "Role Reversal (SBR & RBS)",
                            "Resistance yang berhasil ditembus tegas ke atas sering berubah peran menjadi Support baru (Resistance Become Support / RBS) — ini adalah salah satu titik entry pullback paling bersih."
                        )
                    ),
                    keyRuleLabel = "STRATEGI BERDASARKAN FASE",
                    keyRuleContent = "Uptrend → Buy on Pullback  •  Downtrend → Hindari/Cash  •  Sideways → Tunggu Breakout",
                    caseStudy = "Harga memantul 3× di area 1.000–1.020 (Support) dan tertahan di 1.200–1.220 (Resistance). Begitu menembus dan close di 1.240, zona 1.200–1.220 kini diuji ulang sebagai Support baru.",
                    takeaway = "Struktur harga adalah peta jalan utamamu; indikator hanyalah kaca pembesar pendukung."
                ),
                CourseLesson(
                    id = "l_3_3",
                    moduleId = "mod_3",
                    code = "3.3",
                    title = "Volume, Breakout Valid vs Fakeout & Pullback",
                    summary = "Cara membaca kejujuran volume agar tidak terjebak breakout palsu.",
                    readMinutes = 4,
                    sections = listOf(
                        LessonSection(
                            "Volume sebagai Validasi Pergerakan",
                            "Harga naik disertai lonjakan volume menandakan dukungan pemodal besar. Harga naik tipis dengan volume kering rawan berbalik turun cepat."
                        ),
                        LessonSection(
                            "Membedakan Breakout Valid vs Fakeout",
                            "Breakout valid umumnya memiliki penutupan candle penuh tegas di luar resistance dengan volume minimal 1,5×–2× rata-rata 20 hari. Fakeout hanya menyentuh dengan ekor atas lalu ditutup kembali di bawah resistance."
                        ),
                        LessonSection(
                            "Keunggulan Entry Pullback / Retest",
                            "Saat harga kembali menguji bekas resistance dengan volume mengecil lalu memantul, kamu mendapat titik masuk lebih murah dan jarak Stop Loss jauh lebih ketat."
                        )
                    ),
                    keyRuleLabel = "CHECKLIST BREAKOUT SEHAT",
                    keyRuleContent = "1. Close candle tegas di luar zona  •  2. Volume ≥ 1,5× MA20 Vol  •  3. Idealnya tunggu retest",
                    caseStudy = "Saham menembus 2.000 ke 2.060 pagi hari namun volume tipis dan sorenya ditutup di 1.985 — fakeout klasik. Trader sabar yang menunggu penutupan candle terselamatkan dari jebakan.",
                    takeaway = "Lebih baik telat sedikit masuk setelah konfirmasi valid daripada jadi korban fakeout pertama."
                ),
                CourseLesson(
                    id = "l_3_4",
                    moduleId = "mod_3",
                    code = "3.4",
                    title = "Indikator Efektif Tanpa Layar Penuh",
                    summary = "Fungsi ringkas MA/EMA, RSI, MACD, Bollinger Bands, dan ATR.",
                    readMinutes = 5,
                    sections = listOf(
                        LessonSection(
                            "Trend Filter: MA 20, MA 50 & MA 200",
                            "Gunakan cukup 2–3 garis MA untuk membaca kekuatan tren dan support dinamis. Jika harga berada di atas MA 20 > MA 50 > MA 200, tren sedang sangat sehat."
                        ),
                        LessonSection(
                            "Momentum: RSI & MACD",
                            "RSI (14) mengukur jenuh beli (>70) / jenuh jual (<30) dan sinyal peringatan Divergence. MACD membantu memantau perubahan dorongan tren melalui persilangan dan histogram."
                        ),
                        LessonSection(
                            "Volatilitas: Bollinger Bands & ATR",
                            "Bollinger Bands yang menyempit (squeeze) memberi sinyal potensi ledakan harga. ATR (14) adalah kompas wajib untuk menentukan lebar Stop Loss berbasis gerak normal harian."
                        )
                    ),
                    keyRuleLabel = "ATURAN LAYAR BERSIH",
                    keyRuleContent = "Maksimal 3 indikator berbeda fungsi: 1 Trend (MA) + 1 Momentum (RSI/MACD) + 1 Volatilitas (ATR)",
                    caseStudy = "Memasang 10 indikator sekaligus justru membuat sinyal bertabrakan. Kombinasi sederhana MA 20/50 + Volume + ATR(14) sudah dipakai banyak trader swing profesional dunia.",
                    takeaway = "Indikator mengikuti harga (lagging) — gunakan untuk konfirmasi, bukan untuk menebak masa depan."
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    id = "q_3_1",
                    question = "Tanda struktur Uptrend yang paling valid pada grafik harga adalah...",
                    options = listOf(
                        "Lower High dan Lower Low",
                        "Higher High dan Higher Low",
                        "Harga bergerak datar di satu angka",
                        "Volume terus nol setiap hari"
                    ),
                    correctIndex = 1,
                    explanation = "Uptrend sehat ditandai puncak lebih tinggi (Higher High) dan lembah lebih tinggi (Higher Low)."
                ),
                QuizQuestion(
                    id = "q_3_2",
                    question = "Indikator apa yang paling tepat digunakan untuk mengukur rata-rata gerak harian sebagai acuan jarak Stop Loss?",
                    options = listOf("ATR (Average True Range)", "PBV", "EPS", "Cum Date"),
                    correctIndex = 0,
                    explanation = "ATR mengukur volatilitas harian aktual sehingga membantu menghindari SL terlalu rapat (whipsaw)."
                ),
                QuizQuestion(
                    id = "q_3_3",
                    question = "Karakteristik breakout yang jauh lebih sehat adalah...",
                    options = listOf(
                        "Hanya menyentuh dengan ekor atas lalu turun lagi",
                        "Terjadi dengan volume sangat tipis di bawah rata-rata",
                        "Candle close tegas di luar resistance disertai lonjakan volume",
                        "Muncul saat berita negatif besar keluar"
                    ),
                    correctIndex = 2,
                    explanation = "Close tegas + volume ≥ 1,5× rata-rata menunjukkan partisipasi kuat pembeli menembus tembok suplai."
                )
            )
        ),
        CourseModule(
            id = "mod_4",
            numberLabel = "M4",
            title = "Aliran Dana, Bandarmologi & Konteks Pasar",
            description = "Pahami siklus akumulasi–distribusi, foreign flow, dan filter saham likuid.",
            level = CourseLevel.INTERMEDIATE,
            estimatedMinutes = 13,
            lessons = listOf(
                CourseLesson(
                    id = "l_4_1",
                    moduleId = "mod_4",
                    code = "4.1",
                    title = "4 Siklus Besar Pergerakan Saham",
                    summary = "Kenali tahap Akumulasi, Mark Up, Distribusi, dan Mark Down.",
                    readMinutes = 3,
                    sections = listOf(
                        LessonSection(
                            "Akumulasi → Mark Up",
                            "Saat pasar pesimis dan berita sepi, pemodal besar mengumpulkan barang perlahan (Akumulasi). Begitu suplai publik tipis dan sentimen membaik, harga didorong naik menembus resistance (Mark Up)."
                        ),
                        LessonSection(
                            "Distribusi → Mark Down",
                            "Di puncak euforia ketika media sosial ramai membahas target langit, pemodal besar mulai menjual bertahap kepada pembeli FOMO (Distribusi). Setelah barang habis, harga dibiarkan turun tajam (Mark Down)."
                        )
                    ),
                    keyRuleLabel = "SIKLUS PASAR KLASIK",
                    keyRuleContent = "Akumulasi (Sideways Bawah) → Mark Up (Uptrend) → Distribusi (Sideways Atas) → Mark Down (Downtrend)",
                    caseStudy = "Trader swing paling optimal masuk di awal fase Mark Up saat breakout dari zona akumulasi — bukan menunggu sampai berita viral di fase Distribusi.",
                    takeaway = "Tugas kita bukan menebak puncak/dasar, melainkan mengendarai fase Mark Up dengan aman."
                ),
                CourseLesson(
                    id = "l_4_2",
                    moduleId = "mod_4",
                    code = "4.2",
                    title = "Membaca Broker Summary & Foreign Flow",
                    summary = "Cara menggunakan data aliran dana secara objektif sebagai konfirmasi tambahan.",
                    readMinutes = 4,
                    sections = listOf(
                        LessonSection(
                            "Inti Broker Summary (Broksum)",
                            "Amati apakah pembelian terkonsentrasi di 1–3 broker besar (Top Buyer kuat) sementara penjualnya tersebar di puluhan broker ritel — ini sering menjadi petunjuk akumulasi."
                        ),
                        LessonSection(
                            "Peran Foreign Flow di Saham Big Cap",
                            "Pada saham blue chip LQ45, aliran masuk bersih asing (Net Foreign Buy) beruntun selama beberapa hari–pekan kerap menjadi bahan bakar tren naik yang solid."
                        ),
                        LessonSection(
                            "Batasan & Kehati-hatian",
                            "Satu kode broker bisa melayani ribuan nasabah ritel maupun institusi sekaligus, dan pihak tertentu bisa memakai banyak broker. Jangan pernah membeli hanya berdasarkan satu data broksum tanpa SL teknikal."
                        )
                    ),
                    keyRuleLabel = "HIERARKI ANALISIS",
                    keyRuleContent = "Price Action & Struktur Tren (Utama)  >  Volume & Flow (Pendukung)  >  Rumor (Abaikan)",
                    caseStudy = "Jika broksum terlihat akumulasi namun harga justru jebol support kuat disertai volume besar, selalu patuhi Stop Loss — harga selalu berkata paling jujur.",
                    takeaway = "Data aliran dana mempertajam konteks, bukan menggantikan manajemen risiko."
                ),
                CourseLesson(
                    id = "l_4_3",
                    moduleId = "mod_4",
                    code = "4.3",
                    title = "Filter Likuiditas vs Jebakan Saham Gorengan",
                    summary = "Lindungi modalmu dari manipulasi harga dan jebakan ARB berjilid.",
                    readMinutes = 3,
                    sections = listOf(
                        LessonSection(
                            "Ciri Saham Layak Trading",
                            "Pilih saham dengan nilai transaksi harian konsisten (misal ≥ Rp5–10 miliar untuk swing/day trading), spread tipis (1–2 tick), dan antrean order book terisi wajar di tiap baris harga."
                        ),
                        LessonSection(
                            "Ciri Saham Berisiko Tinggi / Gorengan",
                            "Lonjakan ratusan persen tanpa kabar fundamental, fundamental merugi beruntun, order book penuh 'tembok palsu' yang cepat menghilang, dan promosi agresif di media sosial."
                        )
                    ),
                    keyRuleLabel = "FILTER ANTI JEBAKAN",
                    keyRuleContent = "Likuiditas Harian ≥ Rp5M  •  Spread ≤ 2 tick  •  Tidak sedang UMA beruntun",
                    caseStudy = "Di saham tidak likuid, keuntungan +30% di layar sering tidak bisa dicairkan karena saat ingin jual tidak ada antrean pembeli di Bid.",
                    takeaway = "Lebih baik cuan tenang 5%–10% di saham likuid daripada nyangkut -60% di saham gorengan."
                ),
                CourseLesson(
                    id = "l_4_4",
                    moduleId = "mod_4",
                    code = "4.4",
                    title = "IHSG, Rotasi Sektor & Kalender Makro",
                    summary = "Menyelaraskan transaksi individual dengan arus besar ekonomi dan indeks.",
                    readMinutes = 3,
                    sections = listOf(
                        LessonSection(
                            "Kondisi IHSG Menentukan Agresivitas",
                            "Saat IHSG uptrend kuat di atas MA 20/50, kamu boleh menggunakan ukuran risiko normal (1%–1,5%). Saat IHSG downtrend tajam, kurangi risiko menjadi 0,5% atau perbanyak porsi cash."
                        ),
                        LessonSection(
                            "Rotasi Sektor & Data Makro",
                            "Uang besar selalu berpindah dari satu sektor ke sektor lain (misal energi → perbankan → konsumer). Perhatikan pula jadwal besar seperti suku bunga BI Rate, The Fed (FOMC), dan inflasi (CPI)."
                        )
                    ),
                    keyRuleLabel = "RADAR KONDISI PASAR",
                    keyRuleContent = "IHSG Uptrend = Gas Terkendali  |  IHSG Sideways = Selektif  |  IHSG Downtrend = Defensif/Cash",
                    caseStudy = "Memegang posisi defensif dengan porsi cash 60% saat indeks global bergejolak menyelamatkan modal dan membuatmu siap belanja saat tren pulih.",
                    takeaway = "Mayoritas saham bergerak mengikuti arah indeks besar — selalu cek cuaca pasar sebelum berlayar."
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    id = "q_4_1",
                    question = "Urutan 4 siklus besar pergerakan saham yang benar adalah...",
                    options = listOf(
                        "Distribusi → Akumulasi → Mark Up → Mark Down",
                        "Akumulasi → Mark Up → Distribusi → Mark Down",
                        "Mark Down → Mark Up → Akumulasi → Distribusi",
                        "Mark Up → Akumulasi → Mark Down → Distribusi"
                    ),
                    correctIndex = 1,
                    explanation = "Siklus klasik berjalan: Akumulasi → Mark Up → Distribusi → Mark Down."
                ),
                QuizQuestion(
                    id = "q_4_2",
                    question = "Apa yang sebaiknya dilakukan jika data broksum terlihat akumulasi tetapi harga jebol Stop Loss?",
                    options = listOf(
                        "Average down besar-besaran",
                        "Tetap patuhi Stop Loss karena struktur harga lebih utama",
                        "Menghapus aplikasi selama sebulan",
                        "Menggunakan dana margin"
                    ),
                    correctIndex = 1,
                    explanation = "Price action & Stop Loss selalu di atas segala interpretasi broker summary."
                ),
                QuizQuestion(
                    id = "q_4_3",
                    question = "Saat IHSG sedang dalam tren turun tajam, langkah manajemen portofolio terbaik adalah...",
                    options = listOf(
                        "Memperbesar lot 3× lipat",
                        "Menahan semua posisi tanpa batas rugi",
                        "Bersikap defensif, kurangi risiko/posisi dan perbanyak cash",
                        "Membeli semua saham gorengan"
                    ),
                    correctIndex = 2,
                    explanation = "Mengurangi eksposur dan memperbesar cash melindungi modal selama fase pasar lemah."
                )
            )
        ),
        CourseModule(
            id = "mod_5",
            numberLabel = "M5",
            title = "Sistem Trading, Entry & Exit (Day & Swing)",
            description = "Rancang trading plan operasional yang dapat diulang secara konsisten tanpa menebak.",
            level = CourseLevel.ADVANCED,
            estimatedMinutes = 16,
            lessons = listOf(
                CourseLesson(
                    id = "l_5_1",
                    moduleId = "mod_5",
                    code = "5.1",
                    title = "Anatomi Trading Plan Lengkap",
                    summary = "Enam komponen wajib yang harus tertulis sebelum tombol Buy ditekan.",
                    readMinutes = 4,
                    sections = listOf(
                        LessonSection(
                            "Mengapa Rencana Tertulis Mengubah Hasil?",
                            "Keputusan di tengah jam bursa selalu dipengaruhi warna hijau-merah candle yang cepat. Trading plan memindahkan seluruh keputusan penting ke waktu tenang sebelum pasar buka."
                        ),
                        LessonSection(
                            "6 Elemen Wajib Setiap Trade",
                            "1) Alasan Setup & Timeframe, 2) Area Entry ideal, 3) Titik Stop Loss (invalidasi), 4) Ukuran Lot/Position Sizing (≤ 1%–2%), 5) Target TP1 & TP2 (R:R ≥ 1:2), 6) Kondisi pembatalan rencana."
                        )
                    ),
                    keyRuleLabel = "TEMPLATE PLAN 1 MENIT",
                    keyRuleContent = "Setup: __ | Entry: __ | SL: __ | Lot: __ (Risiko ≤ 1–2%) | TP1/TP2: __ | R:R ≥ 1:2",
                    caseStudy = "Jika salah satu kolom kosong — terutama Stop Loss atau rasio R:R — maka transaksi tersebut bukan trading melainkan spekulasi acak.",
                    takeaway = "Rencanakan transaksimu, lalu eksekusi rencanamu tanpa negosiasi di tengah jalan."
                ),
                CourseLesson(
                    id = "l_5_2",
                    moduleId = "mod_5",
                    code = "5.2",
                    title = "Blueprint Day Trading Anti Boncos",
                    summary = "Alur eksekusi harian dari pra-pembukaan hingga batas berhenti (circuit breaker).",
                    readMinutes = 4,
                    sections = listOf(
                        LessonSection(
                            "Rutinitas Pagi & Opening Range 15 Menit",
                            "Siapkan daftar 3–4 saham likuid sebelum sesi buka. Hindari HAKA di menit awal yang rawan fakeout; tandai High–Low 15 menit pertama dan tunggu arah breakout terkonfirmasi."
                        ),
                        LessonSection(
                            "Multi-Timeframe & Kuota Disiplin",
                            "Gunakan H1 untuk arah besar, M15 untuk area kunci, dan M5 untuk pemicu entry. Batasi maksimal 2–3 trade berkualitas per hari dengan max loss harian 2%–3%."
                        )
                    ),
                    keyRuleLabel = "ATURAN CIRCUIT BREAKER",
                    keyRuleContent = "2x Loss beruntun atau -2% modal harian → STOP & tutup aplikasi hingga besok",
                    caseStudy = "Trader disiplin selesai sesi hanya dalam 90 menit saat volume pagi aktif, lalu meninggalkan layar agar tidak terjebak choppy di jam sepi.",
                    takeaway = "Pada day trading, tahu kapan harus BERHENTI jauh lebih berharga daripada tahu kapan harus masuk."
                ),
                CourseLesson(
                    id = "l_5_3",
                    moduleId = "mod_5",
                    code = "5.3",
                    title = "Blueprint Swing Trading untuk Pekerja",
                    summary = "Rutinitas tenang 20 menit sehari menangkap tren mingguan tanpa stres.",
                    readMinutes = 4,
                    sections = listOf(
                        LessonSection(
                            "Screening Akhir Pekan",
                            "Setiap Sabtu/Minggu, saring 5–10 saham dengan struktur Weekly & Daily Uptrend (di atas MA 50/200) yang sedang berada dekat zona support/pullback."
                        ),
                        LessonSection(
                            "Eksekusi Tenang & Trailing Stop",
                            "Gunakan ATR(14) untuk memberi ruang napas Stop Loss (1,5×–2× ATR) dan kecilkan lot sesuai rumus risiko. Cek posisi cukup sekali menjelang penutupan sesi harian."
                        )
                    ),
                    keyRuleLabel = "RITME SWING SEHAT",
                    keyRuleContent = "Weekend: Saring watchlist  •  Sore hari: Pasang order & alarm  •  Tahan sesuai tren",
                    caseStudy = "Karyawan penuh waktu bisa menjalankan strategi swing rapi tanpa mengganggu jam kerja karena hanya mengandalkan penutupan candle Daily.",
                    takeaway = "Kesabaran menunggu harga kembali ke area diskon adalah keunggulan rahasia swing trader."
                ),
                CourseLesson(
                    id = "l_5_4",
                    moduleId = "mod_5",
                    code = "5.4",
                    title = "Seni Exit: Partial Take Profit & Trailing Stop",
                    summary = "Cara mengamankan cuan sekaligus tetap menangkap tren besar.",
                    readMinutes = 4,
                    sections = listOf(
                        LessonSection(
                            "Masalah Klasik: Jual Terlalu Cepat vs Terlambat",
                            "Menjual 100% di profit kecil membuatmu kehilangan peluang big winner; menahan tanpa rencana sering mengubah profit +20% menjadi rugi."
                        ),
                        LessonSection(
                            "Metode 50/50 Partial Exit",
                            "Jual 50% lot di TP1 (minimal 1:2 R:R) untuk mengunci profit pasti, lalu segera geser SL sisa 50% posisi ke harga masuk (Break-Even). Biarkan sisanya berlari mengikuti MA 20 atau Higher Low."
                        )
                    ),
                    keyRuleLabel = "STRUKTUR EXIT BERTAHAP",
                    keyRuleContent = "TP1 (2R): Jual 50% + Geser SL ke BEP  →  Sisa 50%: Kawal dengan Trailing Stop",
                    caseStudy = "Beli 10 lot di 1.000 (SL 950). Di 1.100 (2R) jual 5 lot (+Rp500rb) dan geser SL sisa 5 lot ke 1.005. Jika saham lanjut reli ke 1.400, sisa 5 lot mencetak bonus besar tanpa rasa takut rugi.",
                    takeaway = "Entry yang bagus membuatmu merasa pintar; exit yang disiplinlah yang mengisi rekeningmu."
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    id = "q_5_1",
                    question = "Apa fungsi 'Circuit Breaker' harian dalam day trading?",
                    options = listOf(
                        "Memaksa melipatgandakan lot setelah rugi",
                        "Menghentikan trading hari itu saat batas rugi harian tersentuh",
                        "Membeli semua saham saat sesi tutup",
                        "Mengganti indikator setiap 5 menit"
                    ),
                    correctIndex = 1,
                    explanation = "Circuit breaker mencegah satu hari buruk merusak hasil disiplin berminggu-minggu."
                ),
                QuizQuestion(
                    id = "q_5_2",
                    question = "Pada metode Partial Take Profit 50/50, apa yang dilakukan terhadap sisa posisi setelah TP1 tercapai?",
                    options = listOf(
                        "Menghapus Stop Loss",
                        "Menggeser Stop Loss ke harga masuk (BEP) lalu mengawal dengan trailing stop",
                        "Menurunkan Stop Loss di bawah support",
                        "Langsung membeli 2× lebih banyak tanpa rencana"
                    ),
                    correctIndex = 1,
                    explanation = "Menggeser SL ke BEP mengubah sisa posisi menjadi bebas risiko sembari memberi ruang tren bertumbuh."
                ),
                QuizQuestion(
                    id = "q_5_3",
                    question = "Mengapa swing trading cocok untuk pekerja penuh waktu?",
                    options = listOf(
                        "Karena tidak perlu Stop Loss",
                        "Karena cukup memantau penutupan candle Daily sekitar 15–30 menit/hari",
                        "Karena menjamin keuntungan pasti tiap hari",
                        "Karena tidak terpengaruh risiko berita"
                    ),
                    correctIndex = 1,
                    explanation = "Swing trading fokus pada struktur Weekly/Daily sehingga tidak menuntut memelototi chart tiap menit."
                )
            )
        ),
        CourseModule(
            id = "mod_6",
            numberLabel = "M6",
            title = "Manajemen Risiko, Matematika & Psikologi",
            description = "Kunci rahasia bertahan jangka panjang: position sizing, expectancy, dan kontrol emosi.",
            level = CourseLevel.ADVANCED,
            estimatedMinutes = 15,
            lessons = listOf(
                CourseLesson(
                    id = "l_6_1",
                    moduleId = "mod_6",
                    code = "6.1",
                    title = "Position Sizing & Aturan Risiko 1%–2%",
                    summary = "Satu rumus sederhana yang mencegah akun bangkrut akibat rentetan loss.",
                    readMinutes = 4,
                    sections = listOf(
                        LessonSection(
                            "Pikirkan Risiko Dulu, Baru Profit",
                            "Trader pemula selalu bertanya: 'Berapa potensi untungnya?' Trader profesional selalu bertanya: 'Berapa kerugian maksimal saya jika analisa ini salah?'"
                        ),
                        LessonSection(
                            "Daya Tahan Akun",
                            "Jika risiko per trade 10%, hanya 5× salah beruntun modal sudah terpotong lebih dari 40%. Dengan risiko 1%, bahkan 10× salah beruntun pun modalmu masih tersisa sekitar 90% dan mudah bangkit."
                        )
                    ),
                    keyRuleLabel = "RUMUS WAJIB POSITION SIZING",
                    keyRuleContent = "Lot = ((Modal × %Risiko) ÷ |Entry - SL|) ÷ 100   [bulatkan ke bawah]",
                    caseStudy = "Modal Rp30 juta, risiko 1% = Rp300.000. Entry Rp1.500, SL Rp1.400 (jarak Rp100). Lembar = 300.000 ÷ 100 = 3.000 lembar → 30 lot. Gunakan tab Kalkulator untuk hitung otomatis.",
                    takeaway = "Tidak ada strategi yang kebal loss — hanya position sizing yang membuatmu selalu selamat."
                ),
                CourseLesson(
                    id = "l_6_2",
                    moduleId = "mod_6",
                    code = "6.2",
                    title = "Expectancy & Matematika Recovery Drawdown",
                    summary = "Bukti matematis kenapa Win Rate tinggi tidak wajib untuk profit konsisten.",
                    readMinutes = 4,
                    sections = listOf(
                        LessonSection(
                            "Rumus Expectancy",
                            "Expectancy = (Win Rate × Rata-rata Profit R) - (Loss Rate × 1R). Selama nilainya positif di atas 0, sistemmu akan menghasilkan uang dalam jumlah sampel besar."
                        ),
                        LessonSection(
                            "Mengapa Drawdown Berat Sangat Mematikan",
                            "Rugi -10% butuh +11% untuk kembali. Rugi -50% butuh +100% hanya untuk impas. Rugi -80% butuh +400%! Karena itulah memotong rugi kecil wajib hukumnya."
                        )
                    ),
                    keyRuleLabel = "TITIK IMPAS R:R 1:2",
                    keyRuleContent = "Win Rate 40% × (+2R) - 60% × (1R) = +0,20R per trade (PROFIT BERSIH!)",
                    caseStudy = "Dari 20 transaksi dengan risiko Rp200.000 dan R:R 1:2, menang hanya 8 kali (+Rp3,2 juta) dan kalah 12 kali (-Rp2,4 juta) tetap menyisakan profit bersih +Rp800.000.",
                    takeaway = "Jangan mengejar kesempurnaan 100% menang — kejar rasio Expectancy yang positif."
                ),
                CourseLesson(
                    id = "l_6_3",
                    moduleId = "mod_6",
                    code = "6.3",
                    title = "Menaklukkan Musuh Terbesar: Emosi Sendiri",
                    summary = "Protokol praktis menghentikan FOMO, keserakahan, dan Revenge Trading.",
                    readMinutes = 3,
                    sections = listOf(
                        LessonSection(
                            "Siklus Emosi Penghancur Modal",
                            "FOMO membuatmu beli terlalu tinggi → takut rugi membuatmu menolak SL → harapan palsu membuat rugi membengkak → marah membuatmu revenge trade dengan lot besar hingga akun hancur."
                        ),
                        LessonSection(
                            "Protokol Pendinginan Cepat",
                            "1) Akui emosi secara jujur di menu Checklist > Cek Emosi. 2) Jauhkan diri dari layar minimal 2 jam setelah loss berat. 3) Gunakan alarm harga agar tidak memantau candle tiap detik."
                        )
                    ),
                    keyRuleLabel = "MANTRA TRADER TENANG",
                    keyRuleContent = "Pasar selalu buka besok. Kehilangan peluang = Rp0. Kehilangan disiplin = mahal.",
                    caseStudy = "Mematuhi aturan jeda 2 jam setelah 2 kali SL menyelamatkan banyak trader dari transaksi impulsif yang nilainya 5× lebih besar dari kerugian awal.",
                    takeaway = "Musuh terberatmu bukan bandar atau berita global — melainkan versi impulsif dirimu sendiri."
                ),
                CourseLesson(
                    id = "l_6_4",
                    moduleId = "mod_6",
                    code = "6.4",
                    title = "Jurnal Trading & Audit Evaluasi per 20 Trade",
                    summary = "Mengubah pengalaman pahit menjadi data terukur untuk naik kelas.",
                    readMinutes = 4,
                    sections = listOf(
                        LessonSection(
                            "Catat Proses, Bukan Hanya Angka Rupiah",
                            "Simpan screenshot saat Entry dan Exit. Catat kode saham, setup, alasan entry, risiko (1R), hasil (dalam R), kondisi emosi, dan apakah kamu mematuhi rencana 100%."
                        ),
                        LessonSection(
                            "Audit Setiap 20 Transaksi",
                            "Buka catatan setiap 20 trade untuk menjawab: Setup mana paling menguntungkan? Kesalahan mana paling sering menguras modal? Hapus 1 kebiasaan terburukmu untuk 20 trade berikutnya."
                        )
                    ),
                    keyRuleLabel = "SKOR DISIPLIN",
                    keyRuleContent = "Trade rugi sesuai rencana = SUKSES disiplin  |  Trade untung melanggar aturan = BAHAYA",
                    caseStudy = "Seorang trader menyadari dari jurnal bahwa 75% kerugiannya berasal dari transaksi tanpa R:R 1:2. Begitu ia berhenti mengambil setup tanggung tersebut, kurva modalnya langsung berbalik naik.",
                    takeaway = "Jurnal yang jujur adalah guru trading terbaik yang pernah kamu miliki."
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    id = "q_6_1",
                    question = "Jika akun sahammu turun -50%, berapa persen keuntungan yang dibutuhkan hanya untuk kembali impas?",
                    options = listOf("+50%", "+75%", "+100%", "+150%"),
                    correctIndex = 2,
                    explanation = "Jika Rp100 juta turun 50% menjadi Rp50 juta, kamu harus untung +100% (+Rp50 juta) agar kembali ke Rp100 juta."
                ),
                QuizQuestion(
                    id = "q_6_2",
                    question = "Dengan rasio Risk-to-Reward 1:2, berapa hasil bersih dari 10 trade jika kamu hanya benar 4 kali?",
                    options = listOf("Rugi -2R", "Impas 0R", "Profit +2R", "Profit +8R"),
                    correctIndex = 2,
                    explanation = "4 menang × (+2R) = +8R dikurangi 6 kalah × (-1R) = -6R → Hasil bersih tetap Profit +2R!"
                ),
                QuizQuestion(
                    id = "q_6_3",
                    question = "Manakah yang termasuk 'Trade Sukses' dari sisi disiplin proses?",
                    options = listOf(
                        "Untung besar hasil nekat all-in tanpa Stop Loss",
                        "Rugi tepat -1R karena patuh menjalankan Stop Loss sesuai rencana",
                        "Revenge trading 3× lipat lot agar balik modal cepat",
                        "Membeli saham karena FOMO ikut grup sinyal"
                    ),
                    correctIndex = 1,
                    explanation = "Profit akibat melanggar aturan hanya memupuk kebiasaan buruk; rugi terkendali sesuai rencana adalah tanda profesionalisme."
                )
            )
        )
    )

    val allLessons: List<CourseLesson> = modules.flatMap { it.lessons }

    fun findLesson(lessonId: String): CourseLesson? = allLessons.find { it.id == lessonId }

    fun findModule(moduleId: String): CourseModule? = modules.find { it.id == moduleId }

    fun findNextLesson(currentLessonId: String): CourseLesson? {
        val index = allLessons.indexOfFirst { it.id == currentLessonId }
        return if (index in 0 until allLessons.lastIndex) allLessons[index + 1] else null
    }
}
