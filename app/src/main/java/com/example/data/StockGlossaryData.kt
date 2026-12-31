package com.example.data

import com.example.model.GlossaryCategory
import com.example.model.StockTerm

object StockGlossaryData {

    val terms: List<StockTerm> = listOf(
        // === DASAR & ORDER (21 istilah) ===
        StockTerm(
            id = "idx_bei",
            term = "BEI (Bursa Efek Indonesia)",
            abbreviation = "IDX",
            category = GlossaryCategory.BASICS,
            shortDefinition = "Pasar resmi tempat jual beli saham dan efek di Indonesia.",
            detailedExplanation = "Bursa Efek Indonesia (Indonesia Stock Exchange / IDX) menyelenggarakan dan menyediakan sistem agar transaksi saham antar investor berlangsung teratur, wajar, dan transparan di bawah pengawasan OJK.",
            example = "Saham bank besar seperti BBCA, BBRI, dan BMRI diperdagangkan secara resmi di BEI pada jam sesi perdagangan Senin–Jumat.",
            proTip = "Pastikan selalu bertransaksi melalui perusahaan sekuritas yang terdaftar dan diawasi OJK."
        ),
        StockTerm(
            id = "ihsg",
            term = "IHSG (Indeks Harga Saham Gabungan)",
            abbreviation = "IHSG",
            category = GlossaryCategory.BASICS,
            shortDefinition = "Indikator rata-rata pergerakan seluruh saham yang tercatat di BEI.",
            detailedExplanation = "IHSG mengukur kesehatan pasar saham Indonesia secara keseluruhan. Ketika IHSG naik, mayoritas saham berkapitalisasi besar cenderung menguat; saat turun tajam, sentimen pasar sedang lemah.",
            example = "Jika IHSG menguat +1,5% ke level 7.300, artinya nilai pasar gabungan saham-saham di BEI rata-rata sedang meningkat.",
            proTip = "Jangan memaksakan agresif buy saat IHSG sedang patah tren turun disertai distribusi besar."
        ),
        StockTerm(
            id = "lot",
            term = "Lot",
            abbreviation = "1 LOT",
            category = GlossaryCategory.BASICS,
            shortDefinition = "Satuan minimal pembelian saham di BEI: 1 lot = 100 lembar.",
            detailedExplanation = "Di pasar reguler Indonesia, saham tidak bisa dibeli 1 lembar satuan melainkan kelipatan 1 lot (100 lembar). Modal minimal membeli sebuah saham adalah harga per lembar dikali 100.",
            example = "Jika harga saham Rp1.500 per lembar, maka 1 lot berharga 100 × Rp1.500 = Rp150.000 (belum termasuk fee beli).",
            proTip = "Gunakan kalkulator Position Size untuk menentukan jumlah lot aman berdasarkan batas risiko 1%–2%."
        ),
        StockTerm(
            id = "bid_offer",
            term = "Bid & Offer (Ask)",
            abbreviation = "BID/ASK",
            category = GlossaryCategory.BASICS,
            shortDefinition = "Antrean harga beli (Bid) dan harga jual (Offer) di order book.",
            detailedExplanation = "Bid adalah harga tertinggi yang bersedia dibayar pembeli, sedangkan Offer (Ask) adalah harga terendah yang ditawarkan penjual. Transaksi terjadi ketika pembeli menyetujui harga Offer atau penjual melepas di harga Bid.",
            example = "Di order book tertulis Bid 2.000 (5.000 lot) dan Offer 2.010 (2.000 lot). Artinya selisih harga antrean adalah Rp10.",
            proTip = "Hati-hati dengan antrean Bid tebal palsu (fake bid) yang tiba-tiba dicabut saat harga turun mendekat."
        ),
        StockTerm(
            id = "spread",
            term = "Spread",
            abbreviation = "SPREAD",
            category = GlossaryCategory.BASICS,
            shortDefinition = "Selisih antara harga Bid tertinggi dan Offer terendah.",
            detailedExplanation = "Spread menggambarkan likuiditas sebuah saham. Saham likuid umumnya punya spread hanya 1 fraksi harga (tick), sementara saham sepi bisa punya spread lebar sehingga kamu langsung rugi kecil sesaat setelah membeli.",
            example = "Bid 1.000 dan Offer 1.040 memiliki spread Rp40 (4%). Untuk sekadar impas saja harga harus naik 4%.",
            proTip = "Day trader wajib memilih saham dengan spread tipis (1–2 tick) agar mudah masuk dan keluar."
        ),
        StockTerm(
            id = "haka_haki",
            term = "HAKA & HAKI",
            abbreviation = "HAKA/HAKI",
            category = GlossaryCategory.BASICS,
            shortDefinition = "Hajar Kanan (langsung beli di Offer) dan Hajar Kiri (langsung jual di Bid).",
            detailedExplanation = "HAKA adalah istilah trader Indonesia saat memasang order beli langsung di harga antrean Offer agar segera terisi tanpa mengantre. Sebaliknya, HAKI adalah menjual langsung ke antrean Bid untuk keluar cepat.",
            example = "Melihat breakout kencang di 500, trader melakukan HAKA di Offer 505 agar tidak ketinggalan barang.",
            proTip = "Gunakan HAKI tanpa ragu saat harga menembus batas Cut Loss agar kerugian tidak melebar."
        ),
        StockTerm(
            id = "ara_arb",
            term = "ARA & ARB (Auto Reject Atas / Bawah)",
            abbreviation = "ARA/ARB",
            category = GlossaryCategory.BASICS,
            shortDefinition = "Batas maksimum kenaikan (ARA) dan penurunan (ARB) harga saham dalam sehari.",
            detailedExplanation = "BEI membatasi gerak ekstrem harian guna menjaga stabilitas pasar. Saat menyentuh ARA, tidak ada antrean Offer lagi; saat menyentuh ARB, tidak ada antrean Bid lagi sehingga saham sulit dijual hari itu.",
            example = "Jika saham berharga Rp1.000 dengan batas auto reject simetris 25%, maka ARA berada di Rp1.250 dan ARB di Rp750.",
            proTip = "Hindari mengejar saham yang sudah beberapa kali ARB atau ARA tanpa dasar fundamental/volume jelas."
        ),
        StockTerm(
            id = "ohlc",
            term = "OHLC (Open, High, Low, Close)",
            abbreviation = "OHLC",
            category = GlossaryCategory.BASICS,
            shortDefinition = "Empat data harga utama pada setiap periode waktu/candlestick.",
            detailedExplanation = "Open adalah harga pembukaan, High harga tertinggi, Low harga terendah, dan Close harga penutupan. Harga Close biasanya dianggap paling penting karena mencerminkan keputusan akhir pembeli dan penjual.",
            example = "Candle harian: Open 1.000, High 1.080, Low 990, Close 1.060 menandakan tekanan beli kuat sampai penutupan.",
            proTip = "Tunggu candle close sebelum memastikan breakout agar tidak terjebak jarum palsu (fakeout)."
        ),
        StockTerm(
            id = "likuiditas",
            term = "Likuiditas",
            abbreviation = "LIQ",
            category = GlossaryCategory.BASICS,
            shortDefinition = "Seberapa mudah dan cepat saham dijual kembali tanpa menjatuhkan harga.",
            detailedExplanation = "Saham berlikuiditas tinggi memiliki nilai transaksi harian besar (miliaran hingga ratusan miliar rupiah) dan antrean order book padat. Saham tidak likuid rawan membuat modal terkunci saat panik.",
            example = "Saham LQ45 rata-rata bisa dibeli atau dijual ratusan juta rupiah dalam hitungan detik tanpa menggeser harga jauh.",
            proTip = "Jangan alokasikan modal besar di saham yang nilai transaksi hariannya di bawah 1 miliar rupiah."
        ),
        StockTerm(
            id = "volatilitas",
            term = "Volatilitas",
            abbreviation = "VOL",
            category = GlossaryCategory.BASICS,
            shortDefinition = "Tingkat kecepatan dan lebarnya ayunan naik-turun harga saham.",
            detailedExplanation = "Volatilitas tinggi menawarkan peluang profit cepat sekaligus risiko kerugian besar. Volatilitas rendah cenderung bergerak tenang dan lambat seperti saham defensif.",
            example = "Saham yang tiap hari naik-turun 6% jauh lebih volatil dibanding saham bank besar yang rata-rata bergerak 1%–2%.",
            proTip = "Semakin tinggi volatilitas saham, semakin kecil ukuran lot yang sebaiknya kamu gunakan."
        ),
        StockTerm(
            id = "cut_loss",
            term = "Cut Loss (Stop Loss)",
            abbreviation = "CL / SL",
            category = GlossaryCategory.BASICS,
            shortDefinition = "Menjual saham rugi secara disiplin untuk mencegah kerugian lebih dalam.",
            detailedExplanation = "Cut loss adalah rem darurat wajib bagi setiap trader. Titik Cut Loss ditentukan sebelum membeli berdasarkan struktur support atau batas risiko modal (maksimal 1%–2% dari total akun).",
            example = "Beli di 1.000 dengan rencana SL di 950. Saat harga menembus 950, langsung jual agar rugi terkunci hanya 5% harga.",
            proTip = "Cut loss kecil itu mudah dipulihkan; menahan rugi -50% membutuhkan +100% hanya untuk balik modal."
        ),
        StockTerm(
            id = "take_profit",
            term = "Take Profit",
            abbreviation = "TP",
            category = GlossaryCategory.BASICS,
            shortDefinition = "Menjual saham di harga target untuk mengunci keuntungan nyata.",
            detailedExplanation = "Keuntungan yang masih berupa angka hijau di layar belum menjadi uang asli sampai kamu merealisasikannya. Menentukan TP sejak awal mencegah rasa serakah saat harga berbalik arah.",
            example = "Entry di 2.000, SL di 1.900, maka TP1 bisa diletakkan di 2.200 (rasio Risk:Reward 1:2).",
            proTip = "Gunakan Partial Take Profit: jual 50% di TP1, lalu biarkan sisanya berjalan dengan trailing stop."
        ),
        StockTerm(
            id = "trailing_stop",
            term = "Trailing Stop",
            abbreviation = "TS",
            category = GlossaryCategory.BASICS,
            shortDefinition = "Stop loss dinamis yang ikut naik mengawal harga saat sedang profit.",
            detailedExplanation = "Ketika harga saham terus naik membentuk struktur tren baru, trailing stop digeser naik secara bertahap. Tujuannya mengunci profit yang sudah didapat sekaligus memberi ruang tren terus berlari.",
            example = "Beli 1.000, naik ke 1.300 lalu trailing stop dipasang di 1.220. Jika berbalik turun, profit +22% otomatis aman.",
            proTip = "Trailing stop hanya boleh digeser ke arah menguntungkan (naik untuk posisi beli), tidak pernah diturunkan."
        ),
        StockTerm(
            id = "average_down_up",
            term = "Average Down & Average Up",
            abbreviation = "AVG",
            category = GlossaryCategory.BASICS,
            shortDefinition = "Menambah posisi saat harga turun (Down) atau saat harga naik (Up).",
            detailedExplanation = "Average Down menurunkan harga modal rata-rata saat harga turun, namun sangat berbahaya pada saham downtrend karena memperbesar kerugian. Average Up (pyramiding) menambah posisi pada saham yang terbukti menguat.",
            example = "Punya 5 lot di 2.000, lalu saham uptrend kuat breakout ke 2.150 — trader disiplin menambah 3 lot (average up).",
            proTip = "Dalam trading teknikal, average up lebih aman daripada average down pada posisi yang jelas salah arah."
        ),
        StockTerm(
            id = "slippage",
            term = "Slippage",
            abbreviation = "SLIP",
            category = GlossaryCategory.BASICS,
            shortDefinition = "Perbedaan antara harga order yang diharapkan dan harga eksekusi nyata.",
            detailedExplanation = "Slippage sering terjadi saat volatilitas tinggi, rilis berita besar, atau order terlalu besar dibanding antrean tersedia sehingga transaksi tereksekusi di harga yang sedikit lebih buruk.",
            example = "Pasang auto stop loss saat harga menembus 1.000, tapi karena penjualan panik tereksekusi di 985 (slippage 1,5%).",
            proTip = "Gunakan limit order saat masuk posisi dan hindari saham sepi untuk meminimalkan slippage."
        ),
        StockTerm(
            id = "suspensi_uma",
            term = "Suspensi & UMA",
            abbreviation = "SUSP/UMA",
            category = GlossaryCategory.BASICS,
            shortDefinition = "Peringatan gerak tak wajar (UMA) dan penghentian sementara perdagangan (Suspensi).",
            detailedExplanation = "UMA (Unusual Market Activity) adalah peringatan resmi BEI jika ada lonjakan harga/volume tidak biasa. Jika berlanjut, BEI dapat melakukan Suspensi sehingga saham sementara tidak bisa dibeli maupun dijual.",
            example = "Saham naik 150% dalam seminggu tanpa berita resmi lalu masuk status UMA dan disuspensi untuk cooling down.",
            proTip = "Jika kamu masih pemula, jauhi saham yang sudah terkena label UMA beruntun."
        ),
        StockTerm(
            id = "rebalancing",
            term = "Rebalancing Portofolio",
            abbreviation = "REBAL",
            category = GlossaryCategory.BASICS,
            shortDefinition = "Menyesuaikan ulang porsi tiap aset agar sesuai batas risiko awal.",
            detailedExplanation = "Seiring waktu, saham yang naik kencang dapat mengambil porsi portofolio terlalu besar. Rebalancing memangkas sebagian posisi berlebih dan memindahkannya ke cash atau aset defensif lain.",
            example = "Target alokasi maksimal 20% per saham; saat satu saham membengkak jadi 38% modal, sebagian profit diamankan.",
            proTip = "Rebalancing rutin setiap kuartal menjaga portofolio tetap seimbang dan tidak berat sebelah."
        ),
        StockTerm(
            id = "blue_chip_liner",
            term = "Blue Chip, Second & Third Liner",
            abbreviation = "TIER",
            category = GlossaryCategory.BASICS,
            shortDefinition = "Pengelompokan saham berdasarkan besar kapitalisasi dan stabilitas bisnis.",
            detailedExplanation = "Blue chip (first liner) berkapitalisasi besar, fundamental kuat, dan likuid. Second liner menengah dengan potensi pertumbuhan lebih cepat. Third liner berkapitalisasi kecil, sangat volatil, dan berisiko tinggi.",
            example = "Bank raksasa dan telekomunikasi besar masuk Blue Chip; emiten kecil di bawah Rp500 miliar umumnya Third Liner.",
            proTip = "Jadikan saham Blue Chip atau Second Liner likuid sebagai porsi utama portofolio swing trading."
        ),
        StockTerm(
            id = "margin_of_safety",
            term = "Margin of Safety",
            abbreviation = "MOS",
            category = GlossaryCategory.BASICS,
            shortDefinition = "Selisih diskon antara nilai wajar perusahaan dan harga belimu.",
            detailedExplanation = "Konsep klasik value investing untuk memberi bantalan pengaman jika proyeksi kinerja perusahaan meleset atau kondisi ekonomi memburuk.",
            example = "Jika nilai intrinsik saham dihitung Rp2.000 dan kamu membeli di Rp1.400, margin of safety sebesar 30%.",
            proTip = "MOS membantu investor swing/posisi, tapi tetap konfirmasi tren agar modal tidak tertidur lama."
        ),
        StockTerm(
            id = "window_dressing",
            term = "Window Dressing",
            abbreviation = "WD",
            category = GlossaryCategory.BASICS,
            shortDefinition = "Fenomena mempercantik kinerja portofolio manajer investasi di akhir periode.",
            detailedExplanation = "Biasanya terjadi menjelang akhir tahun (Desember) atau akhir kuartal ketika manajer investasi cenderung mendorong saham-saham berfundamental bagus agar laporan kinerja terlihat prima.",
            example = "Saham berkapitalisasi besar sering menguat musiman di pertengahan hingga akhir Desember.",
            proTip = "Tetap gunakan harga teknikal & stop loss — fenomena musiman tidak selalu terjadi setiap tahun."
        ),
        StockTerm(
            id = "free_float",
            term = "Free Float",
            abbreviation = "FLOAT",
            category = GlossaryCategory.BASICS,
            shortDefinition = "Persentase saham yang beredar dan bisa diperdagangkan publik.",
            detailedExplanation = "Semakin kecil free float, semakin mudah harga digerakkan naik atau turun oleh pemodal besar karena suplai saham di publik sangat terbatas.",
            example = "Perusahaan dengan total 1 miliar saham dan free float 15% berarti hanya 150 juta saham yang aktif beredar di publik.",
            proTip = "Waspadai fluktuasi ekstrem dan risiko manipulasi pada saham dengan free float sangat tipis."
        ),

        // === FUNDAMENTAL & VALUASI (12 istilah) ===
        StockTerm(
            id = "market_cap",
            term = "Market Cap (Kapitalisasi Pasar)",
            abbreviation = "MCAP",
            category = GlossaryCategory.FUNDAMENTAL,
            shortDefinition = "Nilai total seluruh saham perusahaan di harga pasar saat ini.",
            detailedExplanation = "Dihitung dengan rumus Harga Saham × Total Saham Beredar. Market cap menunjukkan ukuran raksasa atau kecilnya sebuah emiten — jauh lebih akurat dibanding sekadar melihat murah/mahalnya harga per lembar.",
            example = "Saham harga Rp500 dengan 100 miliar lembar (MCap Rp50 triliun) jauh lebih besar dari saham harga Rp5.000 dengan 100 juta lembar (MCap Rp500 miliar).",
            proTip = "Jangan pernah menilai saham 'murah' hanya karena harganya di bawah Rp200 per lembar."
        ),
        StockTerm(
            id = "eps",
            term = "EPS (Earning Per Share)",
            abbreviation = "EPS",
            category = GlossaryCategory.FUNDAMENTAL,
            shortDefinition = "Laba bersih perusahaan yang dihasilkan untuk setiap 1 lembar saham.",
            detailedExplanation = "EPS mengukur kemampuan perusahaan mencetak untung bagi pemegang saham. Pertumbuhan EPS yang konsisten dari tahun ke tahun adalah bahan bakar utama kenaikan harga saham jangka panjang.",
            example = "Laba bersih Rp500 miliar dibagi 5 miliar lembar saham menghasilkan EPS Rp100 per lembar.",
            proTip = "Cek tren pertumbuhan EPS 3–5 tahun terakhir untuk memisahkan emiten bertumbuh dan emiten stagnan."
        ),
        StockTerm(
            id = "per",
            term = "PER / P/E (Price to Earnings Ratio)",
            abbreviation = "PER",
            category = GlossaryCategory.FUNDAMENTAL,
            shortDefinition = "Berapa kali lipat harga saham dibandingkan laba bersih tahunannya.",
            detailedExplanation = "Rumus: Harga Saham ÷ EPS. Secara sederhana menggambarkan perkiraan berapa tahun modal pembelian balik lewat laba perusahaan (dengan asumsi laba konstan).",
            example = "Harga Rp1.200 dan EPS Rp100 berarti PER = 12×. Bandingkan dengan rata-rata historis saham itu dan kompetitor seindustri.",
            proTip = "PER rendah belum tentu murah jika laba perusahaan sedang menyusut (value trap)."
        ),
        StockTerm(
            id = "pbv",
            term = "PBV (Price to Book Value)",
            abbreviation = "PBV",
            category = GlossaryCategory.FUNDAMENTAL,
            shortDefinition = "Perbandingan harga saham terhadap nilai kekayaan bersih (ekuitas).",
            detailedExplanation = "PBV di bawah 1× berarti saham diperdagangkan di bawah nilai buku bersihnya. Indikator ini sangat populer untuk menilai saham perbankan dan properti.",
            example = "Harga Rp900 dengan nilai buku (BVPS) Rp1.000 memiliki PBV 0,9×.",
            proTip = "Selalu gabungkan PBV dengan ROE — PBV rendah pada perusahaan merugi tetap berisiko tinggi."
        ),
        StockTerm(
            id = "roe",
            term = "ROE (Return on Equity)",
            abbreviation = "ROE",
            category = GlossaryCategory.FUNDAMENTAL,
            shortDefinition = "Efisiensi perusahaan mencetak laba dari modal sendiri (ekuitas).",
            detailedExplanation = "Dihitung dengan Laba Bersih ÷ Ekuitas × 100%. ROE tinggi (umumnya >15%) menandakan manajemen sangat produktif mengelola modal pemegang saham.",
            example = "Ekuitas Rp1 triliun dan laba bersih Rp200 miliar menghasilkan ROE 20%.",
            proTip = "Pastikan ROE tinggi bukan hanya akibat utang berlebihan dengan mengecek rasio DER."
        ),
        StockTerm(
            id = "roa",
            term = "ROA (Return on Assets)",
            abbreviation = "ROA",
            category = GlossaryCategory.FUNDAMENTAL,
            shortDefinition = "Kemampuan perusahaan menghasilkan laba dari seluruh aset yang dimiliki.",
            detailedExplanation = "Berbeda dari ROE, ROA memperhitungkan seluruh aset termasuk yang dibiayai utang. Semakin tinggi ROA, semakin efisien operasional perusahaan.",
            example = "Total aset Rp4 triliun dan laba bersih Rp400 miliar menghasilkan ROA 10%.",
            proTip = "Cocok untuk membandingkan efisiensi dua perusahaan di sektor industri yang sama."
        ),
        StockTerm(
            id = "der",
            term = "DER (Debt to Equity Ratio)",
            abbreviation = "DER",
            category = GlossaryCategory.FUNDAMENTAL,
            shortDefinition = "Perbandingan total utang perusahaan terhadap modal sendiri.",
            detailedExplanation = "DER mengukur tingkat keamanan finansial dan beban bunga. Untuk sektor non-bank, DER di bawah 1× (100%) umumnya dianggap lebih sehat dan tahan resesi.",
            example = "Utang Rp600 miliar dan ekuitas Rp1 triliun menghasilkan DER = 0,6× (60%).",
            proTip = "Pengecualian: sektor perbankan wajar memiliki DER tinggi karena simpanan nasabah tercatat sebagai liabilitas."
        ),
        StockTerm(
            id = "npm",
            term = "NPM (Net Profit Margin)",
            abbreviation = "NPM",
            category = GlossaryCategory.FUNDAMENTAL,
            shortDefinition = "Persentase pendapatan yang tersisa menjadi laba bersih akhir.",
            detailedExplanation = "Menunjukkan seberapa kuat daya saing harga dan efisiensi biaya emiten. Margin tebal memberi bantalan aman saat biaya bahan baku naik.",
            example = "Penjualan Rp10 triliun dan laba bersih Rp1,5 triliun berarti NPM = 15%.",
            proTip = "Amati jika NPM naik stabil — pertanda perusahaan punya keunggulan merek (moat) kuat."
        ),
        StockTerm(
            id = "revenue_net_income",
            term = "Revenue & Net Income",
            abbreviation = "TOP/BOT",
            category = GlossaryCategory.FUNDAMENTAL,
            shortDefinition = "Total penjualan kotor (Top Line) dan laba bersih akhir (Bottom Line).",
            detailedExplanation = "Revenue adalah uang masuk dari penjualan produk/jasa sebelum dikurangi biaya. Net Income adalah keuntungan bersih sesudah seluruh beban operasional, bunga, dan pajak.",
            example = "Jika Revenue naik 20% namun Net Income turun 10%, periksa apakah beban bunga atau biaya bahan baku membengkak.",
            proTip = "Saham swing terbaik biasanya memiliki pertumbuhan Revenue sekaligus Net Income yang searah."
        ),
        StockTerm(
            id = "undervalued_overvalued",
            term = "Undervalued & Overvalued",
            abbreviation = "VALUASI",
            category = GlossaryCategory.FUNDAMENTAL,
            shortDefinition = "Harga pasar di bawah nilai wajar (murah) atau jauh di atas nilai wajar (mahal).",
            detailedExplanation = "Penilaian ini diperoleh lewat perbandingan rasio valuasi (PER/PBV) dengan histori emiten dan sektornya serta proyeksi arus kas masa depan.",
            example = "Saham yang secara historis diperdagangkan di PER 20× namun kini berada di PER 11× dengan laba tetap tumbuh berpotensi undervalued.",
            proTip = "Saham undervalued bisa tetap murah berbulan-bulan — tunggu sinyal pembalikan tren teknikal."
        ),
        StockTerm(
            id = "earnings_report",
            term = "Laporan Keuangan (Earnings)",
            abbreviation = "LK / Q1–Q4",
            category = GlossaryCategory.FUNDAMENTAL,
            shortDefinition = "Rilis kinerja keuangan resmi emiten setiap kuartal dan tahunan.",
            detailedExplanation = "Rilis laporan keuangan sering memicu lonjakan atau gap harga tajam jika hasilnya jauh di atas atau di bawah ekspektasi pasar (earnings surprise).",
            example = "Emiten merilis laba kuartal III naik +45% YoY di luar dugaan analis, sehingga sahamnya gap up esok pagi.",
            proTip = "Bagi swing trader, cek jadwal rilis laporan keuangan agar tidak terjebak risiko gap semalam."
        ),
        StockTerm(
            id = "yoy_qoq",
            term = "YoY & QoQ",
            abbreviation = "YoY/QoQ",
            category = GlossaryCategory.FUNDAMENTAL,
            shortDefinition = "Perbandingan kinerja tahun-ke-tahun (YoY) atau kuartal-ke-kuartal (QoQ).",
            detailedExplanation = "Year-on-Year membandingkan kuartal ini dengan kuartal yang sama tahun lalu (menghilangkan faktor musiman). Quarter-on-Quarter membandingkan dengan kuartal tepat sebelumnya.",
            example = "Membandingkan penjualan ritel Q2 (musim Lebaran) dengan Q1 (QoQ) bisa bias; YoY jauh lebih akurat.",
            proTip = "Gunakan YoY untuk menilai arah tren pertumbuhan fundamental yang sesungguhnya."
        ),

        // === AKSI KORPORASI & DIVIDEN (10 istilah) ===
        StockTerm(
            id = "ipo",
            term = "IPO (Initial Public Offering)",
            abbreviation = "IPO",
            category = GlossaryCategory.CORPORATE,
            shortDefinition = "Penawaran saham perdana perusahaan tertutup menjadi terbuka (Tbk).",
            detailedExplanation = "Perusahaan menjual sebagian saham ke masyarakat untuk menghimpun dana ekspansi dan mulai tercatat di BEI. Harga IPO sering volatil pada hari-hari awal melantai.",
            example = "Emiten baru melepas 20% saham ke publik di harga Rp250 per lembar pada masa penawaran umum.",
            proTip = "Baca prospektus dan tujuan penggunaan dana IPO — waspadai emiten baru yang dananya hanya untuk bayar utang."
        ),
        StockTerm(
            id = "delisting",
            term = "Delisting",
            abbreviation = "DELIST",
            category = GlossaryCategory.CORPORATE,
            shortDefinition = "Penghapusan saham dari daftar perdagangan resmi BEI.",
            detailedExplanation = "Bisa terjadi sukarela (go private) atau paksa (forced delisting) karena kebangkrutan, suspensi berkepanjangan, atau pelanggaran aturan bursa.",
            example = "Saham yang disuspensi lebih dari 24 bulan tanpa perbaikan kinerja berisiko mengalami forced delisting.",
            proTip = "Selalu cek kesehatan laporan keuangan & riwayat keterbukaan informasi sebelum menahan posisi lama."
        ),
        StockTerm(
            id = "dividen",
            term = "Dividen",
            abbreviation = "DIV",
            category = GlossaryCategory.CORPORATE,
            shortDefinition = "Pembagian sebagian laba bersih perusahaan kepada para pemegang saham.",
            detailedExplanation = "Dividen tunai dibayarkan langsung ke Rekening Dana Nasabah (RDN). Besarnya diusulkan direksi dan disahkan dalam RUPS.",
            example = "Memiliki 100 lot (10.000 lembar) saham dengan dividen Rp120/lembar menghasilkan Rp1.200.000 (sebelum pajak jika ada).",
            proTip = "Waspadai 'dividend trap': harga saham turun melebihi nilai dividen tepat setelah Ex Date."
        ),
        StockTerm(
            id = "cum_ex_date",
            term = "Cum Date & Ex Date",
            abbreviation = "CUM/EX",
            category = GlossaryCategory.CORPORATE,
            shortDefinition = "Hari terakhir berhak dividen (Cum Date) dan hari mulai tidak berhak (Ex Date).",
            detailedExplanation = "Selama kamu memegang saham hingga penutupan pasar pada Cum Date, kamu berhak menerima dividen meski menjualnya keesokan harinya di Ex Date.",
            example = "Cum Date jatuh Selasa: beli Selasa sore dan jual Rabu pagi (Ex Date) tetap tercatat berhak dividen.",
            proTip = "Di pagi Ex Date harga saham secara matematis sering terkoreksi mendekati nominal dividennya."
        ),
        StockTerm(
            id = "dividend_yield",
            term = "Dividend Yield & DPR",
            abbreviation = "DY / DPR",
            category = GlossaryCategory.CORPORATE,
            shortDefinition = "Persentase imbal hasil dividen terhadap harga (DY) dan porsi laba yang dibagikan (DPR).",
            detailedExplanation = "DY = Dividen per Lembar ÷ Harga Saham × 100%. DPR (Dividend Payout Ratio) = Dividen ÷ EPS × 100%.",
            example = "Harga saham Rp2.000 dengan dividen Rp140 menghasilkan Dividend Yield 7%.",
            proTip = "Yield terlalu ekstrem (>20%) sering bersifat satu kali (one-time gain) dan tidak berulang tahun depan."
        ),
        StockTerm(
            id = "stock_split",
            term = "Stock Split & Reverse Split",
            abbreviation = "SPLIT",
            category = GlossaryCategory.CORPORATE,
            shortDefinition = "Pemecahan nominal saham agar lebih terjangkau (Split) atau penggabungan (Reverse).",
            detailedExplanation = "Stock split menambah jumlah lembar dan menurunkan harga secara proporsional tanpa mengubah nilai total investasimu. Reverse split sebaliknya menggabungkan beberapa lembar jadi satu.",
            example = "Stock split 1:5 membuat 1 lot harga Rp10.000 berubah menjadi 5 lot harga Rp2.000 (total tetap Rp1.000.000).",
            proTip = "Stock split biasanya meningkatkan likuiditas, sedangkan reverse split sering menjadi sinyal waspada."
        ),
        StockTerm(
            id = "right_issue",
            term = "Right Issue (HMETD)",
            abbreviation = "RI",
            category = GlossaryCategory.CORPORATE,
            shortDefinition = "Hak memesan saham baru terlebih dahulu bagi pemegang saham lama.",
            detailedExplanation = "Emiten menerbitkan saham baru untuk menambah modal ekspansi atau akuisisi. Pemegang saham lama yang tidak menebus haknya akan mengalami dilusi (persentase kepemilikan menyusut).",
            example = "Rasio 2:1 di harga tebus Rp500 memberi hak bagi pemilik 2 lot lama membeli 1 lot baru seharga Rp500.",
            proTip = "Hitung harga teoritis dan cek apakah pembeli siaga (standby buyer) kuat sebelum ikut Right Issue."
        ),
        StockTerm(
            id = "buyback",
            term = "Buyback Saham",
            abbreviation = "BUYBACK",
            category = GlossaryCategory.CORPORATE,
            shortDefinition = "Perusahaan membeli kembali sahamnya sendiri dari pasar terbuka.",
            detailedExplanation = "Buyback menandakan manajemen menilai harga saham perusahaannya sedang murah dibanding nilai aslinya, sekaligus mengurangi jumlah saham beredar sehingga EPS meningkat.",
            example = "Emiten menganggarkan Rp2 triliun untuk buyback selama 6 bulan guna menopang harga di pasar.",
            proTip = "Amati realisasi buyback aktual — bukan hanya pengumuman rencana di media."
        ),
        StockTerm(
            id = "rups",
            term = "RUPS (Rapat Umum Pemegang Saham)",
            abbreviation = "RUPS",
            category = GlossaryCategory.CORPORATE,
            shortDefinition = "Forum keputusan tertinggi emiten terkait dividen, direksi, dan strategi.",
            detailedExplanation = "Setiap pemegang saham minimal 1 lot berhak hadir dan memberikan suara sesuai jumlah kepemilikan. Keputusan penting seperti dividen dan stock split diketok di sini.",
            example = "RUPS tahunan menyetujui pembagian dividen tunai 50% dari laba bersih tahun buku sebelumnya.",
            proTip = "Pantau hasil RUPS tahunan untuk mengonfirmasi nominal final dividen dan target ekspansi."
        ),
        StockTerm(
            id = "private_placement",
            term = "Private Placement (PMTHMETD)",
            abbreviation = "PP",
            category = GlossaryCategory.CORPORATE,
            shortDefinition = "Penerbitan saham baru terbatas langsung kepada investor strategis.",
            detailedExplanation = "Berbeda dari Right Issue, private placement tidak memberikan hak tebus kepada investor ritel sehingga otomatis mendilusi kepemilikan pemegang saham lama.",
            example = "Emiten menerbitkan 10% saham baru khusus untuk mitra strategis asing guna memperkuat ekspansi bisnis.",
            proTip = "Perhatikan siapa investor masuknya dan berapa harga pelaksanaannya dibanding harga pasar."
        ),

        // === ANALISIS TEKNIKAL & CHART (17 istilah) ===
        StockTerm(
            id = "candlestick",
            term = "Candlestick",
            abbreviation = "CANDLE",
            category = GlossaryCategory.TECHNICAL,
            shortDefinition = "Bentuk grafik harga yang memvisualisasikan pertarungan pembeli vs penjual.",
            detailedExplanation = "Setiap candle terdiri dari body (selisih Open–Close) dan ekor/wick (High–Low). Warna hijau/putih artinya Close di atas Open (naik); merah/hitam artinya Close di bawah Open (turun).",
            example = "Candle dengan ekor bawah panjang (hammer/pin bar) di area support menandakan adanya penolakan penurunan harga.",
            proTip = "Pola candlestick jauh lebih akurat jika muncul di area Support/Resistance kunci dibanding di tengah chart."
        ),
        StockTerm(
            id = "support_resistance",
            term = "Support & Resistance",
            abbreviation = "S / R",
            category = GlossaryCategory.TECHNICAL,
            shortDefinition = "Area lantai penahan turun (Support) dan atap penahan naik (Resistance).",
            detailedExplanation = "Support adalah zona di mana minat beli cukup kuat menghentikan penurunan. Resistance adalah zona di mana minat jual menekan kenaikan. Resistance yang ditembus sering berubah jadi Support baru.",
            example = "Saham 3 kali memantul naik dari area 1.500 (Support kuat) dan tertahan di 1.800 (Resistance).",
            proTip = "Perlakukan S/R sebagai zona/area harga, bukan satu garis angka kaku."
        ),
        StockTerm(
            id = "trend_structure",
            term = "Uptrend, Downtrend & Sideways",
            abbreviation = "TREND",
            category = GlossaryCategory.TECHNICAL,
            shortDefinition = "Tiga fase arah pasar: naik, turun, atau bergerak mendatar.",
            detailedExplanation = "Uptrend ditandai puncak dan lembah yang terus lebih tinggi (Higher High & Higher Low). Downtrend sebaliknya mencetak Lower High & Lower Low. Sideways bergerak bolak-balik dalam rentang sempit.",
            example = "Harga naik 1.000 → 1.200 → 1.100 → 1.350 menunjukkan struktur Uptrend yang sehat.",
            proTip = "'The trend is your friend' — cari posisi beli saat Uptrend dan hindari menangkap pisau jatuh saat Downtrend."
        ),
        StockTerm(
            id = "breakout_fakeout",
            term = "Breakout & Fakeout (False Breakout)",
            abbreviation = "BO / FO",
            category = GlossaryCategory.TECHNICAL,
            shortDefinition = "Tembusan valid melewati resistance (Breakout) vs tembusan jebakan (Fakeout).",
            detailedExplanation = "Breakout sehat disertai candle penutupan tegas dan lonjakan volume transaksi. Fakeout menembus sebentar untuk memicu pembeli FOMO lalu segera turun tajam kembali ke bawah resistance.",
            example = "Resistance 2.000 ditembus dengan volume 3× rata-rata harian dan ditutup di 2.080 — tanda breakout kuat.",
            proTip = "Masuk saat retest di area bekas resistance lebih aman dibanding mengejar di pucuk breakout."
        ),
        StockTerm(
            id = "pullback_retest",
            term = "Pullback & Retest",
            abbreviation = "RETEST",
            category = GlossaryCategory.TECHNICAL,
            shortDefinition = "Koreksi sehat sementara menuju area support atau garis breakout sebelum lanjut naik.",
            detailedExplanation = "Harga jarang naik lurus tanpa napas. Pullback memberi kesempatan trader disiplin membeli di harga diskon dengan jarak Stop Loss yang jauh lebih pendek.",
            example = "Setelah breakout 1.000 ke 1.120, harga turun tenang dengan volume kecil ke 1.010 (retest) lalu memantul.",
            proTip = "Entry pullback menghasilkan rasio Risk:Reward yang jauh lebih unggul dibanding HAKA di pucuk."
        ),
        StockTerm(
            id = "gap",
            term = "Gap Up & Gap Down",
            abbreviation = "GAP",
            category = GlossaryCategory.TECHNICAL,
            shortDefinition = "Lompatan kosong pada grafik antara penutupan kemarin dan pembukaan hari ini.",
            detailedExplanation = "Gap muncul akibat berita besar, laporan keuangan, atau perubahan sentimen global di luar jam bursa. Banyak gap kecil akhirnya tertutup kembali (gap fill).",
            example = "Kemarin ditutup di 1.000, pagi ini langsung dibuka di 1.080 tanpa transaksi di 1.010–1.070 (Gap Up).",
            proTip = "Jangan panik mengejar Gap Up terlalu jauh dari support; tunggu reaksi candle 15 menit pertama."
        ),
        StockTerm(
            id = "volume",
            term = "Volume Transaksi",
            abbreviation = "VOL",
            category = GlossaryCategory.TECHNICAL,
            shortDefinition = "Jumlah lembar atau lot saham yang berpindah tangan pada satu periode.",
            detailedExplanation = "Volume adalah 'detektor kebohongan' harga. Kenaikan harga disertai volume besar menandakan partisipasi kuat; kenaikan dengan volume tipis sering mudah rontok.",
            example = "Breakout disertai volume 200% di atas MA20 Volume menandakan institusi ikut mendorong harga.",
            proTip = "Pola pullback sehat idealnya diiringi volume yang semakin mengecil."
        ),
        StockTerm(
            id = "ma_ema",
            term = "Moving Average (MA / EMA)",
            abbreviation = "MA/EMA",
            category = GlossaryCategory.TECHNICAL,
            shortDefinition = "Garis rata-rata harga untuk melihat arah tren dan support dinamis.",
            detailedExplanation = "SMA (Simple MA) menghitung rata-rata biasa, sedangkan EMA (Exponential MA) memberi bobot lebih besar pada harga terbaru sehingga lebih cepat merespons perubahan arah.",
            example = "MA 20 memantau tren pendek, MA 50 tren menengah, dan MA 200 sebagai patokan tren besar jangka panjang.",
            proTip = "Hindari membeli saham swing jika harga masih berada jauh di bawah MA 50 dan MA 200 yang menukik turun."
        ),
        StockTerm(
            id = "golden_death_cross",
            term = "Golden Cross & Death Cross",
            abbreviation = "GC / DC",
            category = GlossaryCategory.TECHNICAL,
            shortDefinition = "Persilangan MA jangka pendek memotong ke atas (Golden) atau ke bawah (Death) MA panjang.",
            detailedExplanation = "Golden Cross klasik terjadi saat MA 50 memotong ke atas MA 200 (sinyal awal tren naik besar). Death Cross sebaliknya menandakan melemahnya momentum jangka panjang.",
            example = "Setelah berbulan-bulan sideways, MA 50 memotong naik MA 200 diiringi volume meningkat.",
            proTip = "Moving average adalah indikator lambat (lagging) — selalu konfirmasi dengan struktur harga terbaru."
        ),
        StockTerm(
            id = "rsi",
            term = "RSI (Relative Strength Index)",
            abbreviation = "RSI",
            category = GlossaryCategory.TECHNICAL,
            shortDefinition = "Indikator momentum skala 0–100 untuk mendeteksi jenuh beli/jual.",
            detailedExplanation = "Secara umum level di atas 70 disebut Overbought (jenuh beli) dan di bawah 30 disebut Oversold (jenuh jual). Pada tren sangat kuat, RSI bisa bertahan lama di area atas.",
            example = "Harga cetak Higher High baru, tapi RSI justru turun dari 78 ke 65 — sinyal bearish divergence.",
            proTip = "Jangan langsung jual hanya karena RSI > 70; tunggu struktur support kecil benar-benar patah."
        ),
        StockTerm(
            id = "overbought_oversold",
            term = "Overbought & Oversold",
            abbreviation = "OB / OS",
            category = GlossaryCategory.TECHNICAL,
            shortDefinition = "Kondisi harga naik terlalu cepat (Overbought) atau jatuh terlalu dalam (Oversold).",
            detailedExplanation = "Kedua istilah ini menggambarkan kelelahan momentum sementara, bukan jaminan harga akan langsung berbalik 180 derajat.",
            example = "Saham jatuh 7 hari beruntun sehingga masuk area oversold (RSI 22) dan berpeluang technical rebound singkat.",
            proTip = "Dalam tren turun tajam, saham oversold bisa tetap semakin turun — tunggu candle pembalikan terkonfirmasi."
        ),
        StockTerm(
            id = "macd",
            term = "MACD",
            abbreviation = "MACD",
            category = GlossaryCategory.TECHNICAL,
            shortDefinition = "Indikator tren dan momentum berbasis selisih dua EMA (12 dan 26).",
            detailedExplanation = "Terdiri dari garis MACD, Signal Line, dan Histogram. Persilangan naik MACD di atas Signal Line mengisyaratkan momentum beli mulai menguat.",
            example = "Histogram MACD berubah dari merah memendek menjadi hijau membesar tepat saat harga memantul dari support.",
            proTip = "MACD paling efektif digunakan di market trending dan sering memberi sinyal palsu saat sideways."
        ),
        StockTerm(
            id = "bollinger_bands",
            term = "Bollinger Bands",
            abbreviation = "BB",
            category = GlossaryCategory.TECHNICAL,
            shortDefinition = "Pita volatilitas atas–bawah yang mengapit garis MA 20.",
            detailedExplanation = "Saat kedua pita menyempit tajam (squeeze), artinya volatilitas sedang sangat tenang dan sering diikuti ledakan pergerakan harga besar ke salah satu arah.",
            example = "Pita BB menyempit 3 minggu lalu tiba-tiba candle menembus pita atas dengan volume tinggi.",
            proTip = "Gunakan BB bersama arah tren besar — jangan asal counter-trend menyentuh pita atas saat uptrend kuat."
        ),
        StockTerm(
            id = "atr",
            term = "ATR (Average True Range)",
            abbreviation = "ATR",
            category = GlossaryCategory.TECHNICAL,
            shortDefinition = "Pengukur rata-rata rentang gerak harian harga (termasuk gap).",
            detailedExplanation = "ATR sangat berguna bagi swing trader untuk menentukan jarak Stop Loss yang ideal agar tidak tersapu fluktuasi normal harian (whipsaw).",
            example = "Saham harga Rp5.000 dengan ATR(14) Rp150 sebaiknya diberi buffer SL minimal 1,5×–2× ATR (Rp225–Rp300).",
            proTip = "Semakin lebar ATR saham, perkecil jumlah lot agar risiko uang tetap 1%–2% modal."
        ),
        StockTerm(
            id = "divergence",
            term = "Divergence (Bullish & Bearish)",
            abbreviation = "DIVG",
            category = GlossaryCategory.TECHNICAL,
            shortDefinition = "Perbedaan arah antara pergerakan harga dan indikator momentum (RSI/MACD).",
            detailedExplanation = "Bullish divergence: harga mencetak lembah lebih rendah namun RSI mencetak lembah lebih tinggi (pelemahan tekanan jual). Bearish divergence adalah kebalikannya.",
            example = "Harga naik tipis ke 2.100 (lebih tinggi dari 2.050), tapi puncak RSI justru melemah — waspada koreksi.",
            proTip = "Anggap divergence sebagai lampu kuning peringatan, bukan sinyal entry tunggal tanpa konfirmasi price action."
        ),
        StockTerm(
            id = "timeframe",
            term = "Timeframe (Multi-Timeframe)",
            abbreviation = "TF",
            category = GlossaryCategory.TECHNICAL,
            shortDefinition = "Rentang waktu yang diwakili oleh satu batang candlestick.",
            detailedExplanation = "M5 (5 menit) & M15 dipakai day trader untuk eksekusi presisi. H4, Daily (D1), dan Weekly (W1) dipakai swing trader membaca struktur tren utama.",
            example = "Selalu cek arah H1/Daily terlebih dahulu sebelum mengeksekusi sinyal beli di timeframe M5.",
            proTip = "Sinyal dari timeframe lebih besar selalu mengalahkan sinyal dari timeframe lebih kecil."
        ),
        StockTerm(
            id = "rebound_dead_cat",
            term = "Technical Rebound & Dead Cat Bounce",
            abbreviation = "DCB",
            category = GlossaryCategory.TECHNICAL,
            shortDefinition = "Pantulan naik sementara setelah penurunan tajam di dalam tren turun.",
            detailedExplanation = "Dead cat bounce adalah kenaikan singkat karena aksi tutup posisi atau bargain hunting sebelum harga kembali melanjutkan tren turun besarnya.",
            example = "Saham turun dari 1.000 ke 600, memantul ke 720 dengan volume tipis, lalu kembali turun ke 520.",
            proTip = "Jangan terkecoh pantulan 1–2 hari sebagai pembalikan tren penuh sebelum struktur Higher High terbentuk."
        ),

        // === BANDARMOLOGI & ALIRAN DANA (7 istilah) ===
        StockTerm(
            id = "akumulasi_distribusi",
            term = "Akumulasi & Distribusi",
            abbreviation = "ACC/DIST",
            category = GlossaryCategory.FLOW,
            shortDefinition = "Fase pengumpulan barang oleh pemodal besar (Akumulasi) vs pelepasan (Distribusi).",
            detailedExplanation = "Pada fase akumulasi, pemodal besar membeli perlahan di rentang harga tenang agar harga belum melonjak. Saat distribusi, barang dijual bertahap di puncak kepada pembeli ritel yang euforia.",
            example = "Harga sideways 2 bulan namun 2 broker teratas terus net buy besar tanpa banyak menjual — indikasi akumulasi.",
            proTip = "Selalu padukan data akumulasi dengan price action teknikal sebelum memutuskan entry."
        ),
        StockTerm(
            id = "foreign_flow",
            term = "Foreign Flow (Net Foreign Buy / Sell)",
            abbreviation = "FF / NFB",
            category = GlossaryCategory.FLOW,
            shortDefinition = "Arus keluar-masuk bersih dana investor asing pada sebuah saham atau IHSG.",
            detailedExplanation = "Investor asing masih memegang porsi transaksi signifikan di saham blue chip BEI. Aliran masuk asing konsisten sering membantu menopang tren naik saham berkapitalisasi besar.",
            example = "Saham perbankan besar mencatatkan Net Foreign Buy Rp500 miliar selama 5 hari beruntun disertai kenaikan harga.",
            proTip = "Gunakan foreign flow terutama pada saham big cap; di saham kecil peran investor lokal lebih dominan."
        ),
        StockTerm(
            id = "broker_summary",
            term = "Broker Summary (Broksum)",
            abbreviation = "BROKSUM",
            category = GlossaryCategory.FLOW,
            shortDefinition = "Ringkasan pembelian dan penjualan bersih tiap kode broker pada saham.",
            detailedExplanation = "Alat analisis khas pasar Indonesia untuk membaca apakah pembelian terkonsentrasi di sedikit broker kuat atau tersebar di banyak broker ritel.",
            example = "Top 3 buyer menguasai 70% total pembelian di harga rata-rata 1.250 sementara seller tersebar di 20 broker.",
            proTip = "Satu broker bisa dipakai banyak nasabah sekaligus — jangan bergantung 100% pada satu kode broker saja."
        ),
        StockTerm(
            id = "big_money",
            term = "Big Money / Smart Money",
            abbreviation = "SM",
            category = GlossaryCategory.FLOW,
            shortDefinition = "Institusi keuangan, dana pensiun, dan pemodal raksasa penggerak likuiditas.",
            detailedExplanation = "Karena ukuran dananya sangat besar, jejak masuk dan keluar mereka kerap terlihat dari lonjakan volume tak biasa di area konsolidasi atau support kunci.",
            example = "Volume melonjak 5× lipat di area support historis dengan penutupan kuat mengisyaratkan minat institusi.",
            proTip = "Tugas trader ritel yang fleksibel adalah menumpang arus Big Money, bukan melawannya."
        ),
        StockTerm(
            id = "mark_up_down",
            term = "Mark Up & Mark Down",
            abbreviation = "MKUP/DN",
            category = GlossaryCategory.FLOW,
            shortDefinition = "Tahap mendorong harga naik setelah akumulasi (Mark Up) atau menekan turun (Mark Down).",
            detailedExplanation = "Bagian dari siklus klasik pasar: Akumulasi → Mark Up (tren naik) → Distribusi → Mark Down (tren turun).",
            example = "Setelah akumulasi selesai, harga menembus resistance dengan volume besar memasuki fase Mark Up.",
            proTip = "Titik profit ternyaman adalah ikut di awal fase Mark Up dan keluar sebelum Mark Down dimulai."
        ),
        StockTerm(
            id = "saham_gorengan",
            term = "Saham Gorengan",
            abbreviation = "GORENG",
            category = GlossaryCategory.FLOW,
            shortDefinition = "Saham berkapitalisasi kecil dengan gerak harga ekstrem akibat spekulasi/pom-pom.",
            detailedExplanation = "Pergerakan harga saham ini sering tidak sejalan dengan laporan keuangan maupun fundamental bisnisnya. Bisa terbang cepat namun sering terjun ARB berhari-hari tanpa memberi kesempatan keluar.",
            example = "Emiten terus merugi namun harga meroket +200% dalam 2 minggu hanya karena rumor di media sosial.",
            proTip = "Jika tidak punya disiplin eksekusi kilat dan pengalaman, jauhkan modal utama dari saham gorengan."
        ),
        StockTerm(
            id = "crossing_nego",
            term = "Pasar Nego & Crossing Saham",
            abbreviation = "NEGO",
            category = GlossaryCategory.FLOW,
            shortDefinition = "Transaksi blok saham dalam jumlah besar langsung antar pihak di luar pasar reguler.",
            detailedExplanation = "Biasanya terjadi untuk pemindahan kepemilikan strategis antar institusi atau pemegang saham utama. Harga di pasar nego tidak langsung menggerakkan harga di pasar reguler.",
            example = "Nilai transaksi hari ini terlihat jumbo Rp1 triliun, ternyata Rp800 miliar merupakan crossing di pasar negosiasi.",
            proTip = "Selalu pisahkan transaksi pasar reguler vs pasar nego saat membaca volume harian."
        ),

        // === RISIKO & PSIKOLOGI (11 istilah) ===
        StockTerm(
            id = "drawdown",
            term = "Drawdown",
            abbreviation = "DD",
            category = GlossaryCategory.RISK_PSY,
            shortDefinition = "Persentase penurunan modal dari titik puncak tertinggi ke titik terendah.",
            detailedExplanation = "Drawdown mengukur seberapa dalam 'luka' akunmu. Karena sifat matematika recovery bersifat eksponensial, menjaga drawdown di bawah 10%–15% jauh lebih mudah dipulihkan.",
            example = "Akun turun dari Rp50 juta ke Rp40 juta berarti mengalami drawdown sebesar -20% (butuh +25% untuk kembali).",
            proTip = "Saat drawdown mencapai 10%, kurangi risiko per transaksi menjadi separuh (misal 0,5%) sampai ritme pulih."
        ),
        StockTerm(
            id = "rr_ratio",
            term = "Risk-to-Reward Ratio (R:R)",
            abbreviation = "R : R",
            category = GlossaryCategory.RISK_PSY,
            shortDefinition = "Perbandingan potensi kerugian (SL) terhadap potensi keuntungan (TP).",
            detailedExplanation = "Menjadi fondasi profitabilitas jangka panjang. Dengan R:R 1:2, kamu cukup benar 4 kali dari 10 transaksi untuk tetap menghasilkan laba bersih.",
            example = "Risiko Rp200.000 untuk mengejar target Rp500.000 berarti R:R sebesar 1 : 2,5.",
            proTip = "Tolak setiap setup yang rasio R:R realistisnya kurang dari 1:2."
        ),
        StockTerm(
            id = "position_sizing",
            term = "Position Sizing",
            abbreviation = "SIZE",
            category = GlossaryCategory.RISK_PSY,
            shortDefinition = "Teknik menghitung jumlah lot tepat agar kerugian maksimal tetap 1%–2% modal.",
            detailedExplanation = "Rumus: (Modal × % Risiko) ÷ Jarak Harga Entry ke Stop Loss. Ini mencegah satu kesalahan menghancurkan hasil disiplin berbulan-bulan.",
            example = "Modal Rp20 juta, risiko 1% (Rp200 ribu), jarak SL Rp100/lembar → beli 2.000 lembar (20 lot).",
            proTip = "Selalu gunakan tab Kalkulator di aplikasi ini sebelum memasukkan order."
        ),
        StockTerm(
            id = "floating_realized",
            term = "Floating P/L & Realized P/L",
            abbreviation = "P/L",
            category = GlossaryCategory.RISK_PSY,
            shortDefinition = "Untung/rugi sementara di atas kertas (Floating) vs sudah terkunci tunai (Realized).",
            detailedExplanation = "Angka merah/hijau selama saham masih dipegang disebut Floating. Baru berubah menjadi Realized Profit/Loss setelah tombol jual dieksekusi.",
            example = "Saham naik +15% tapi belum dijual (Floating Profit); jika esok turun ke -2%, keuntungan tadi hilang.",
            proTip = "Jangan merayakan Floating Profit terlalu dini atau meremehkan Floating Loss dengan kalimat 'belum rugi kalau belum dijual'."
        ),
        StockTerm(
            id = "cuan_boncos",
            term = "Cuan & Boncos",
            abbreviation = "PROFIT/LOSS",
            category = GlossaryCategory.RISK_PSY,
            shortDefinition = "Istilah populer trader Indonesia untuk keuntungan (Cuan) dan rugi berat (Boncos).",
            detailedExplanation = "Cuan berkelanjutan lahir dari proses manajemen risiko yang rapi, bukan keberuntungan sesaat. Boncos umumnya terjadi akibat all-in, tanpa stop loss, atau revenge trading.",
            example = "Trader yang mengunci profit 2R konsisten akan cuan jangka panjang dibanding pemburu jackpot sekali pakai.",
            proTip = "Fokus menjaga agar tidak boncos besar — profit akan datang sendiri sebagai efek samping disiplin."
        ),
        StockTerm(
            id = "nyangkut",
            term = "Nyangkut (Bagholding)",
            abbreviation = "NYANGKUT",
            category = GlossaryCategory.RISK_PSY,
            shortDefinition = "Kondisi modal terjebak rugi dalam pada saham karena enggan Cut Loss.",
            detailedExplanation = "Biasanya bermula dari pembelian impulsif di pucuk diikuti rasa sayang memotong kerugian kecil. Selain menggerus modal, saham nyangkut mengunci kesempatan (opportunity cost).",
            example = "Beli di puncak 3.000, enggan SL di 2.850, akhirnya tertahan bertahun-tahun di harga 900 (-70%).",
            proTip = "Pasang Hard Stop Loss otomatis sebelum klik beli agar kata 'nyangkut' hilang dari kamus tradingmu."
        ),
        StockTerm(
            id = "fomo",
            term = "FOMO (Fear of Missing Out)",
            abbreviation = "FOMO",
            category = GlossaryCategory.RISK_PSY,
            shortDefinition = "Rasa takut ketinggalan cuan yang memicu pembelian panik di harga tinggi.",
            detailedExplanation = "Emosi paling sering membuat ritel menjadi pembeli di puncak saat pemodal besar justru sedang melepas barang (distribusi).",
            example = "Melihat saham naik +18% lalu ramai dibahas di grup, langsung HAKA tanpa melihat jarak resistance.",
            proTip = "Ingat selalu: pasar buka setiap minggu — melewatkan satu peluang tidak pernah bikin modal berkurang."
        ),
        StockTerm(
            id = "revenge_trading",
            term = "Revenge Trading",
            abbreviation = "REVENGE",
            category = GlossaryCategory.RISK_PSY,
            shortDefinition = "Membalas kerugian barusan dengan entry emosional dan lot berlipat.",
            detailedExplanation = "Salah satu penyebab tercepat kehabisan akun (blown account). Saat ego terluka, otak berhenti menghitung risiko dan memperlakukan pasar seperti meja judi.",
            example = "Baru kena SL Rp300 ribu, langsung masuk saham lain dengan 3× lipat lot tanpa setup jelas agar cepat impas.",
            proTip = "Wajib jeda minimal 2 jam atau akhiri sesi harian saat emosi terasa panas."
        ),
        StockTerm(
            id = "overtrading",
            term = "Overtrading",
            abbreviation = "OVER",
            category = GlossaryCategory.RISK_PSY,
            shortDefinition = "Terlalu sering membuka posisi tanpa kualitas setup yang memadai.",
            detailedExplanation = "Overtrading menguras fokus mental (decision fatigue) dan diam-diam menggerus modal lewat akumulasi fee transaksi broker serta pajak jual.",
            example = "Melakukan 20 transaksi bolak-balik sehari saat pasar sideways hanya menghasilkan profit nol dan rugi fee.",
            proTip = "Tetapkan kuota maksimal 2–3 transaksi berkualitas tinggi (A+) per hari."
        ),
        StockTerm(
            id = "leverage_margin",
            term = "Leverage & Fasilitas Margin",
            abbreviation = "MARGIN",
            category = GlossaryCategory.RISK_PSY,
            shortDefinition = "Meminjam daya beli tambahan dari sekuritas untuk memperbesar ukuran posisi.",
            detailedExplanation = "Margin melipatgandakan potensi untung sekaligus potensi rugi secara simetris. Jika ekuitas jatuh di bawah batas aman, sekuritas berhak melakukan Force Sell paksa.",
            example = "Modal Rp50 juta dengan margin 2× dapat membeli saham Rp100 juta — namun turun 10% artinya modalmu terpotong 20%.",
            proTip = "Jangan sentuh fasilitas margin sebelum terbukti profit konsisten dengan modal tunai selama minimal 1 tahun."
        ),
        StockTerm(
            id = "uang_dingin",
            term = "Uang Dingin vs Uang Panas",
            abbreviation = "MODAL",
            category = GlossaryCategory.RISK_PSY,
            shortDefinition = "Dana nganggur yang aman berfluktuasi (Dingin) vs uang kebutuhan/utang (Panas).",
            detailedExplanation = "Trading memakai uang cicilan, biaya kuliah, atau pinjaman akan menghancurkan ketenangan pikiran sehingga kamu selalu membuat keputusan panik saat candle merah muncul.",
            example = "Sisihkan dana darurat minimal 6 bulan pengeluaran sebelum menyetorkan modal ke rekening saham.",
            proTip = "Jika angka minus di layar membuatmu sulit tidur malam, berarti posisi terlalu besar atau uangmu bukan uang dingin."
        )
    )
}
