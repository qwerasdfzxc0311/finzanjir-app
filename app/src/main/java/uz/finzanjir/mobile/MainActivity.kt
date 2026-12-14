package uz.finzanjir.mobile

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch

private val Navy = Color(0xFF10243D)
private val Blue = Color(0xFF2878C8)
private val Teal = Color(0xFF168C87)
private val Canvas = Color(0xFFF3F6FA)
private val Ink = Color(0xFF1D2D42)
private val Muted = Color(0xFF65758B)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { FinzanjirApp() }
    }
}

@Composable
private fun FinzanjirApp() {
    var page by remember { mutableStateOf("Bosh sahifa") }
    MaterialTheme(colorScheme = lightColorScheme(primary = Navy, secondary = Teal, background = Canvas, surface = Color.White)) {
        Surface(Modifier.fillMaxSize(), color = Canvas) {
            MainScreen(page, { page = it })
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun MainScreen(page: String, select: (String) -> Unit) {
    val nav = listOf("Bosh sahifa", "Kartalar", "Jarayon", "Signallar", "16 qatlam", "Case", "Human Review", "AI yordamchi", "Cheklovlar")
    Scaffold(
        topBar = {
            TopAppBar(title = { Column {
                Text("FINZANJIR", color = Navy, fontWeight = FontWeight.ExtraBold, fontSize = 18.sp)
                Text("Ochiq mutaxassislar prototipi · v1", color = Muted, fontSize = 10.sp)
            } }, colors = TopAppBarDefaults.topAppBarColors(containerColor = Canvas))
        },
        bottomBar = {
            NavigationBar(containerColor = Color.White) {
                val bottom = listOf("Bosh sahifa", "Jarayon", "Signallar", "AI yordamchi")
                bottom.forEachIndexed { i, label ->
                    NavigationBarItem(selected = page == label, onClick = { select(label) },
                        icon = { Icon(listOf(Icons.Default.Dashboard, Icons.Default.AccountTree, Icons.Default.Bolt, Icons.Default.Psychology)[i], null) },
                        label = { Text(listOf("Bosh", "Jarayon", "Signal", "AI")[i], fontSize = 9.sp) })
                }
            }
        }, containerColor = Canvas
    ) { padding ->
        Column(Modifier.fillMaxSize().padding(padding)) {
            ScrollableTabRow(selectedTabIndex = nav.indexOf(page).coerceAtLeast(0), edgePadding = 12.dp) {
                nav.forEach { Tab(page == it, { select(it) }, text = { Text(it, fontSize = 10.sp) }) }
            }
            when (page) {
                "Bosh sahifa" -> Home { select("Jarayon") }
                "Kartalar" -> DemoBankScreen()
                "Jarayon" -> InfoList("Yagona ish jarayoni", "Hodisadan inson ko‘rigigacha", listOf(
                    "1. Hodisa va manba — hozircha namoyish ma’lumotlari sintetik",
                    "2. Ma’lumot sifati — yetishmayotgan, eskirgan yoki zid ma’lumotlarni belgilash",
                    "3. 16 qatlam — tegishli talab va nazorat yo‘nalishlarini ko‘rib chiqish",
                    "4. Signal — kuzatuvni qayd etish; signal aybdorlik hukmi emas",
                    "5. Dalil va qarshi dalil — tasdiqlovchi hamda rad etuvchi ma’lumotlar",
                    "6. Rozilik doirasi — qurilma, hisob va aniq o‘tkazma roziligini ajratish",
                    "7. Case mezonlari — yetarli asos bo‘lsa tekshiruv ishini shakllantirish",
                    "8. Human Review — vakolatli inson tekshiradi va natijani qayd etadi",
                    "9. Audit izi — kim, qachon, qaysi manbaga tayanganini saqlash"
                ))
                "Signallar" -> BackendSignalsScreen()
                "16 qatlam" -> BackendLayersScreen()
                "Case" -> InfoList("Case markazi", "Sintetik namuna; real bank Case emas", listOf(
                    "CASE-DEMO-001 · CASE_CANDIDATE",
                    "Tasdiqlovchi dalillar: hali namoyish uchun to‘liq manbali dalil ulanmagan",
                    "Qarshi dalillar: alohida qayd etilishi shart",
                    "Rozilik: qurilma / hisob / aniq o‘tkazma alohida tekshiriladi",
                    "Unknown: qurilma kimning nazoratida bo‘lgan?",
                    "Unknown: o‘tkazma aynan qaysi usulda tasdiqlangan?",
                    "Case ochilishi firibgarlik tasdiqlandi degani emas"
                ))
                "Human Review" -> InfoList("Human Review", "Yakuniy qaror vakolatli insonda qoladi", listOf(
                    "Dalillarni manba, vaqt va ishonchlilik bo‘yicha tekshirish",
                    "Rozilik doirasini alohida aniqlash",
                    "Qarshi dalillar va muqobil izohlarni ko‘rib chiqish",
                    "Noma’lum yoki yetishmayotgan ma’lumotlarni qayd etish",
                    "Natija: tasdiqlash / rad etish / qo‘shimcha ma’lumot / qayta tekshiruv",
                    "AI tavsiyasi rasmiy qaror o‘rnini bosmaydi"
                ))
                "AI yordamchi" -> KnowledgeAssistant()
                else -> InfoList("Prototip cheklovlari", "Mavjud bo‘lmagan imkoniyatlar bor deb ko‘rsatilmaydi", listOf(
                    "Bank API yoki haqiqiy bank ma’lumotlari ulanmagan",
                    "Namoyish signallari va Case sintetik",
                    "FINZANJIR karta, hisob yoki tranzaksiyani avtomatik bloklamaydi",
                    "Signal va Case aybdorlik hukmi emas",
                    "16 qatlam katalogi to‘liq implementatsiya yoki ekspert tasdig‘i emas",
                    "AI bilim mexanizmi hozircha lokal prototip yozuvlari bilan ishlaydi; to‘liq arxiv importi alohida bajariladi",
                    "Production xavfsizlik, server RBAC, audit va bank integratsiyalari hali sinovdan o‘tmagan"
                ))
            }
        }
    }
}

@Composable
private fun KnowledgeAssistant() {
    val context = LocalContext.current
    var question by remember { mutableStateOf("") }
    var answer by remember { mutableStateOf<KnowledgeAnswer?>(null) }
    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text("FINZANJIR AI · bilim yordamchisi", color = Navy, fontSize = 20.sp, fontWeight = FontWeight.ExtraBold)
        Text("Savol bering. Yordamchi ichki bilim yozuvlaridan mos tushunchalarni topib, sodda izoh va manbani ko‘rsatadi.", color = Muted, fontSize = 12.sp, modifier = Modifier.padding(top = 5.dp, bottom = 12.dp))
        OutlinedTextField(value = question, onValueChange = { question = it }, modifier = Modifier.fillMaxWidth(),
            label = { Text("Masalan: Case nima va qachon ochiladi?") }, minLines = 2)
        Button(onClick = { answer = FinzanjirKnowledgeBase.search(context, question) }, modifier = Modifier.fillMaxWidth().padding(top = 8.dp)) {
            Icon(Icons.Default.Search, null); Spacer(Modifier.width(7.dp)); Text("Bilimlardan izlash")
        }
        answer?.let { result ->
            Card(Modifier.fillMaxWidth().padding(top = 14.dp), shape = RoundedCornerShape(16.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
                Column(Modifier.padding(15.dp)) {
                    Text(result.answer, color = Ink, fontSize = 13.sp, lineHeight = 19.sp)
                    if (result.sources.isNotEmpty()) {
                        Text("Manbalar", color = Navy, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 12.dp))
                        result.sources.forEach { Text("• $it", color = Muted, fontSize = 11.sp) }
                    }
                    Text("Holat: ${result.confidence}", color = Blue, fontSize = 10.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 9.dp))
                    Text(result.notice, color = Muted, fontSize = 10.sp, modifier = Modifier.padding(top = 5.dp))
                }
            }
        }
        Spacer(Modifier.height(12.dp))
        Text("Bilimlar bazasi: ${FinzanjirKnowledgeBase.VERSION} · ${FinzanjirKnowledgeBase.count(context)} ta manbali yozuv", color = Muted, fontSize = 10.sp)
    }
}

@Composable
private fun Home(open: () -> Unit) {
    var backendStatus by remember { mutableStateOf<BackendHealth?>(null) }
    var backendBootstrap by remember { mutableStateOf<BackendBootstrap?>(null) }
    var checkingBackend by remember { mutableStateOf(true) }
    val backendScope = rememberCoroutineScope()
    suspend fun refreshBackendStatus() {
        checkingBackend = true
        backendStatus = runCatching { BackendReadClient.health() }.getOrNull()
        backendBootstrap = runCatching { BackendReadClient.bootstrap() }.getOrNull()
        checkingBackend = false
    }
    LaunchedEffect(Unit) {
        refreshBackendStatus()
    }
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(18.dp)) {
        Card(shape = RoundedCornerShape(22.dp), colors = CardDefaults.cardColors(containerColor = Navy)) {
            Column(Modifier.padding(22.dp)) {
                Text("DALIL. KONTEKST. INSON NAZORATI.", color = Color(0xFF8FC7F4), fontSize = 10.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(10.dp))
                Text("Moliyaviy xavfni tizimli ko‘rib chiqish", color = Color.White, fontSize = 23.sp, fontWeight = FontWeight.ExtraBold, lineHeight = 29.sp)
                Text("FINZANJIR signallarni tartiblaydi, dalillar va noaniqliklarni ko‘rsatadi hamda inson ko‘rigini qo‘llab-quvvatlaydi.", color = Color(0xFFD7E4F2), fontSize = 13.sp, modifier = Modifier.padding(top = 9.dp))
                Surface(color = Color(0xFF1D466B), shape = CircleShape, modifier = Modifier.padding(top = 15.dp)) {
                    Text("AVTOMATIK BLOKLASH YO‘Q", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 10.sp, modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp))
                }
            }
        }
        Spacer(Modifier.height(16.dp))
        Text("Prototip holati", color = Navy, fontWeight = FontWeight.Bold, fontSize = 17.sp)
        Row(Modifier.fillMaxWidth().padding(top = 9.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Metric("16", "qatlam", Modifier.weight(1f)); Metric("DEMO", "bank adapter", Modifier.weight(1f)); Metric("DEMO", "ma’lumot", Modifier.weight(1f))
        }
        Card(
            Modifier.fillMaxWidth().padding(top = 12.dp),
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Column(Modifier.fillMaxWidth().padding(13.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("Backend holati", color = Navy, fontWeight = FontWeight.Bold, fontSize = 13.sp, modifier = Modifier.weight(1f))
                    Text(
                        when {
                            checkingBackend -> "Tekshirilmoqda"
                            backendStatus?.status == "ok" -> "Ulangan"
                            else -> "Hozircha ulanmagan"
                        },
                        color = if (backendStatus?.status == "ok") Teal else Muted,
                        fontWeight = FontWeight.Bold,
                        fontSize = 10.sp
                    )
                }
                Text(
                    backendStatus?.let {
                        "Rejim: ${it.dataMode} · Auth: ${it.authMode} · Saqlash: ${it.storageBackend}"
                    } ?: if (checkingBackend) "Serverdan faqat holat tekshiruvi olinmoqda."
                    else "Server javob bermadi. Ilova lokal bilimlar bilan ishlashda davom etadi.",
                    color = Muted, fontSize = 10.sp, modifier = Modifier.padding(top = 5.dp)
                )
                Text(
                    backendStatus?.storageDurability?.let { "Saqlash barqarorligi: $it" } ?: "Bank ma’lumoti yoki shaxsiy ma’lumot yuborilmaydi.",
                    color = Muted, fontSize = 10.sp, modifier = Modifier.padding(top = 3.dp)
                )
                Text(
                    backendBootstrap?.let {
                        "Mobile API: ${it.apiVersion} · ${it.layerCount} qatlam · ${it.stage}"
                    } ?: "Mobile API bootstrap hozircha olinmadi; lokal katalog va health holati saqlanadi.",
                    color = if (backendBootstrap != null) Teal else Muted,
                    fontSize = 10.sp, modifier = Modifier.padding(top = 6.dp)
                )
                backendBootstrap?.let {
                    Text(
                        "Fuqaro portali: ${it.citizenPortal} · Bank integratsiyasi: ${it.bankIntegration} · Production yozuvlari: ${it.productionWrites}",
                        color = Muted, fontSize = 10.sp, modifier = Modifier.padding(top = 3.dp)
                    )
                    Text(
                        "Bloklash/muzlatish/qaytarish/avtomatik tiklash: ${it.transactionBlocking}/${it.transactionFreezing}/${it.transactionReversal}/${it.automatedRecovery}",
                        color = Muted, fontSize = 10.sp, modifier = Modifier.padding(top = 3.dp)
                    )
                }
                TextButton(
                    onClick = {
                        backendScope.launch {
                            refreshBackendStatus()
                        }
                    },
                    enabled = !checkingBackend,
                    contentPadding = PaddingValues(horizontal = 0.dp, vertical = 2.dp)
                ) { Text("Qayta tekshirish", fontSize = 11.sp) }
            }
        }
        Text("Asosiy ketma-ketlik", color = Navy, fontWeight = FontWeight.Bold, fontSize = 17.sp, modifier = Modifier.padding(top = 18.dp, bottom = 8.dp))
        listOf("Hodisa va manba","Ma’lumot sifati","Signal va dalillar","Case mezonlari","Human Review","Audit izi").forEachIndexed { i, s ->
            Row(Modifier.padding(vertical = 5.dp), verticalAlignment = Alignment.CenterVertically) {
                Box(Modifier.size(26.dp).background(Color(0xFFE4EEF8), CircleShape), Alignment.Center) { Text((i+1).toString(), color = Blue, fontWeight = FontWeight.Bold, fontSize = 11.sp) }
                Text(s, color = Ink, fontSize = 13.sp, modifier = Modifier.padding(start = 11.dp))
            }
        }
        Button(open, modifier = Modifier.fillMaxWidth().padding(top = 10.dp)) { Text("Ish jarayonini ko‘rish") }
        Text("Barcha ekranlar mutaxassislar ko‘rishi uchun ochiq. Namoyish prototipi; real bank aniqligini isbotlamaydi.", color = Muted, fontSize = 10.sp, modifier = Modifier.padding(top = 10.dp))
    }
}

@Composable
private fun BackendLayersScreen() {
    var catalog by remember { mutableStateOf<BackendLayerCatalog?>(null) }
    var loading by remember { mutableStateOf(true) }
    LaunchedEffect(Unit) {
        catalog = runCatching { BackendReadClient.layers() }.getOrNull()
        loading = false
    }
    val localLayers = listOf(
        "L01 Evidence & Data Provenance — dalil kelib chiqishi va manba izi",
        "L02 Data Quality & Reliability — ma’lumot sifati va ishonchliligi",
        "L03 Risk & Uncertainty — xavf va noaniqlikni baholash",
        "L04 Human Oversight & Correction — inson nazorati va tuzatish",
        "L05 Rule & Model Governance — qoida va model boshqaruvi",
        "L06 Data Disclosure & Sharing Control — ma’lumotni oshkor qilish/almashish nazorati",
        "L07 Automation Safety & Control — avtomatlashtirish xavfsizligi",
        "L08 Transaction Chain & Case Correlation — tranzaksiya zanjiri va Case bog‘lanishi",
        "L09 Citizen Transparency & Appeal — fuqaro shaffofligi va e’tiroz",
        "L10 Privacy & Data Lifecycle — maxfiylik va ma’lumot hayot sikli",
        "L11 Security Incident Response — xavfsizlik hodisasiga javob",
        "L12 Knowledge Governance & AI Reliability — bilim boshqaruvi va AI ishonchliligi",
        "L13 Testing & Independent Evaluation — sinov va mustaqil baholash",
        "L14 Bank Integration Readiness — bank integratsiyasiga tayyorlik",
        "L15 Performance & Capacity Management — samaradorlik va quvvatni boshqarish",
        "L16 Impact & Harm Reduction — ta’sir va zarar kamayishini o‘lchash"
    )
    LazyColumn(
        Modifier.fillMaxSize(),
        contentPadding = PaddingValues(15.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        item {
            Text("16 qatlam katalogi", color = Navy, fontSize = 20.sp, fontWeight = FontWeight.ExtraBold)
            Text(
                "Backenddan o‘qiladigan arxitektura holati. Katalog yoki status sertifikat emas.",
                color = Muted, fontSize = 11.sp, modifier = Modifier.padding(top = 4.dp, bottom = 8.dp)
            )
            if (catalog != null) {
                Text(
                    "Manba: backend · ${catalog!!.stage} · ${catalog!!.layerCount} qatlam",
                    color = Teal, fontSize = 11.sp, fontWeight = FontWeight.Bold
                )
                Text(
                    "Tasdiq: ${catalog!!.sourceApproval} · Production sertifikati: ${catalog!!.productionCertified}",
                    color = Muted, fontSize = 10.sp
                )
                Text(
                    "Bank integratsiyasi: ${catalog!!.bankIntegration} · Bank amallari: ${catalog!!.transactionActions}",
                    color = Muted, fontSize = 10.sp, modifier = Modifier.padding(bottom = 4.dp)
                )
            } else {
                Text(
                    if (loading) "Backend katalogi yuklanmoqda; lokal ro‘yxat saqlanadi."
                    else "Backendga ulanilmadi. Quyida ilovadagi lokal katalog ko‘rsatilgan.",
                    color = Muted, fontSize = 10.sp
                )
            }
        }
        if (catalog != null) {
            items(catalog!!.layers) { layer ->
                val statusLabel = when (layer.status) {
                    "partial" -> "Qisman"
                    "boundary_enforced" -> "Chegara nazorati"
                    "blocked" -> "Tashqi tasdiq kerak"
                    else -> layer.status
                }
                Card(shape = RoundedCornerShape(14.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
                    Column(Modifier.fillMaxWidth().padding(13.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(layer.id, color = Blue, fontWeight = FontWeight.ExtraBold, fontSize = 12.sp)
                            Spacer(Modifier.width(8.dp))
                            Text(statusLabel, color = Teal, fontWeight = FontWeight.Bold, fontSize = 10.sp)
                        }
                        Text(layer.name, color = Navy, fontWeight = FontWeight.Bold, fontSize = 13.sp, modifier = Modifier.padding(top = 5.dp))
                        Text(layer.statusDetail, color = Ink, fontSize = 10.sp, lineHeight = 15.sp, modifier = Modifier.padding(top = 5.dp))
                        Text("Keyingi bosqich: ${layer.nextGate}", color = Muted, fontSize = 10.sp, lineHeight = 15.sp, modifier = Modifier.padding(top = 5.dp))
                    }
                }
            }
        } else {
            items(localLayers) { row ->
                Card(shape = RoundedCornerShape(14.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
                    Text(row, color = Ink, fontSize = 11.sp, lineHeight = 17.sp, modifier = Modifier.fillMaxWidth().padding(13.dp))
                }
            }
        }
    }
}

@Composable
private fun BackendSignalsScreen() {
    var catalog by remember { mutableStateOf<BackendSignalCatalog?>(null) }
    var loading by remember { mutableStateOf(true) }
    LaunchedEffect(Unit) {
        catalog = runCatching { BackendReadClient.signals() }.getOrNull()
        loading = false
    }
    val localSignals = listOf(
        "SIG-DEMO-001 · Qurilma atributi mosligi · kontekst talab qiladi",
        "SIG-DEMO-002 · Vaqt ketma-ketligi noodatiy · qayta tekshiruv",
        "SIG-DEMO-003 · Rozilik doirasi noaniq · UNKNOWN",
        "SIG-DEMO-004 · Manba ma’lumoti to‘liq emas · DATA_REVIEW"
    )
    LazyColumn(
        Modifier.fillMaxSize(),
        contentPadding = PaddingValues(15.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        item {
            Text("Signal reyestri", color = Navy, fontSize = 20.sp, fontWeight = FontWeight.ExtraBold)
            Text("Signal — tekshirish indikatori, ayblov yoki yakuniy xulosa emas.", color = Muted, fontSize = 11.sp, modifier = Modifier.padding(top = 4.dp, bottom = 8.dp))
            if (catalog != null) {
                Text(
                    "Backend reyestri: ${catalog!!.registryVersion} · asosiy: ${catalog!!.baseSignalCount} · kichik: ${catalog!!.smallSignalExampleCount} · ilg‘or: ${catalog!!.advancedSignalCount}",
                    color = Teal, fontSize = 10.sp, fontWeight = FontWeight.Bold
                )
                Text(
                    "Faollashtirilgan: ${catalog!!.formalSignalsActive} · vaznlar kalibrlangan: ${catalog!!.weightsCalibrated} · mutaxassis tasdig‘i kerak: ${catalog!!.approvalRequired}",
                    color = Muted, fontSize = 10.sp, modifier = Modifier.padding(top = 4.dp)
                )
                Text(catalog!!.note, color = Muted, fontSize = 10.sp, lineHeight = 15.sp, modifier = Modifier.padding(top = 4.dp, bottom = 4.dp))
            } else {
                Text(
                    if (loading) "Backend reyestri yuklanmoqda; lokal demo ro‘yxati saqlanadi."
                    else "Backendga ulanilmadi. Quyida lokal demo signallari ko‘rsatilgan.",
                    color = Muted, fontSize = 10.sp
                )
            }
        }
        if (catalog != null) {
            items(catalog!!.baseSignals) { signal ->
                Card(shape = RoundedCornerShape(14.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
                    Column(Modifier.fillMaxWidth().padding(13.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(signal.id, color = Blue, fontWeight = FontWeight.ExtraBold, fontSize = 11.sp)
                            Spacer(Modifier.width(8.dp))
                            Text("Faollashtirilmagan", color = Muted, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                        }
                        Text(signal.name, color = Navy, fontWeight = FontWeight.Bold, fontSize = 13.sp, modifier = Modifier.padding(top = 5.dp))
                        Text(signal.logic, color = Ink, fontSize = 10.sp, lineHeight = 15.sp, modifier = Modifier.padding(top = 4.dp))
                        Text("Manba darajasi: ${signal.sourceTier}", color = Muted, fontSize = 10.sp, modifier = Modifier.padding(top = 4.dp))
                    }
                }
            }
        } else {
            items(localSignals) { row ->
                Card(shape = RoundedCornerShape(14.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
                    Text(row, color = Ink, fontSize = 11.sp, lineHeight = 17.sp, modifier = Modifier.fillMaxWidth().padding(13.dp))
                }
            }
        }
    }
}


@Composable
private fun DemoBankScreen() {
    var overview by remember { mutableStateOf<DemoBankOverview?>(null) }
    var loading by remember { mutableStateOf(true) }
    var assessment by remember { mutableStateOf<DemoBankAssessmentResult?>(null) }
    var assessmentError by remember { mutableStateOf<String?>(null) }
    var assessing by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()
    LaunchedEffect(Unit) {
        overview = runCatching { BackendReadClient.demoBankOverview() }.getOrNull()
        loading = false
    }
    val cards = overview?.cards ?: listOf(
        DemoBankCard("SYN-CARD-001", "FINZANJIR Demo Bank", "Uzcard Demo", "UZCARD",
            "8600 **** **** 1122", "1122", "UZS", "ACTIVE_DEMO", 1_250_000),
        DemoBankCard("SYN-CARD-002", "FINZANJIR Demo Bank", "Humo Demo", "HUMO",
            "9860 **** **** 3344", "3344", "UZS", "ACTIVE_DEMO", 485_000)
    )
    val transactions = overview?.transactions ?: listOf(
        DemoBankTransaction("SYN-TXN-0003", "SYN-CARD-001", "2026-12-14 09:15",
            "Nukus Market Demo", "debit", 125_000, "UZS", "COMPLETED_DEMO"),
        DemoBankTransaction("SYN-TXN-0002", "SYN-CARD-002", "2026-12-13 18:42",
            "Taxi Demo", "debit", 32_000, "UZS", "COMPLETED_DEMO"),
        DemoBankTransaction("SYN-TXN-0001", "SYN-CARD-001", "2026-12-13 12:05",
            "Demo incoming transfer", "credit", 500_000, "UZS", "COMPLETED_DEMO")
    )
    LazyColumn(
        Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        item {
            Text("Kartalar va bank servisi", color = Navy, fontSize = 21.sp, fontWeight = FontWeight.ExtraBold)
            Text("Yagona FINZANJIR prototipidagi sinov bank adapteri.", color = Muted, fontSize = 12.sp,
                modifier = Modifier.padding(top = 4.dp, bottom = 6.dp))
            Card(shape = RoundedCornerShape(16.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
                Column(Modifier.fillMaxWidth().padding(14.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.AccountBalance, contentDescription = null, tint = Teal)
                        Text("  ${overview?.providerName ?: "FINZANJIR Demo Bank"}",
                            color = Navy, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                    }
                    Text(
                        when {
                            overview?.isLiveConnection == true -> "Haqiqiy bank ulanishi"
                            loading -> "Sinov adapteri tekshirilmoqda"
                            overview != null -> "DEMO_CONNECTED · backend sandbox"
                            else -> "LOCAL_DEMO · lokal sinov ma’lumotlari"
                        },
                        color = Teal, fontSize = 11.sp, fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(top = 7.dp)
                    )
                    Text("Haqiqiy bankka ulanmagan. Karta va operatsiyalar to‘liq sintetik.",
                        color = Muted, fontSize = 10.sp, modifier = Modifier.padding(top = 4.dp))
                }
            }
        }
        item {
            Text("Mening kartalarim · ${cards.size}", color = Navy, fontWeight = FontWeight.Bold, fontSize = 16.sp)
        }
        items(cards) { card ->
            Card(shape = RoundedCornerShape(18.dp), colors = CardDefaults.cardColors(containerColor = Navy)) {
                Column(Modifier.fillMaxWidth().padding(18.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(card.bankName, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 13.sp,
                            modifier = Modifier.weight(1f))
                        Text("DEMO", color = Color(0xFF9BD7D2), fontWeight = FontWeight.ExtraBold, fontSize = 10.sp)
                    }
                    Text(card.productName + " · " + card.network, color = Color(0xFFD7E4F2),
                        fontSize = 11.sp, modifier = Modifier.padding(top = 12.dp))
                    Text(card.maskedPan, color = Color.White, fontWeight = FontWeight.Bold,
                        fontSize = 19.sp, modifier = Modifier.padding(top = 9.dp))
                    Row(Modifier.fillMaxWidth().padding(top = 12.dp), verticalAlignment = Alignment.Bottom) {
                        Column(Modifier.weight(1f)) {
                            Text("Mavjud demo balans", color = Color(0xFFB8C9D9), fontSize = 9.sp)
                            Text("${card.availableBalance} ${card.currency}",
                                color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                        }
                        Text("•••• ${card.last4}", color = Color(0xFFB8C9D9), fontSize = 10.sp)
                    }
                }
            }
        }
        item {
            Text("Oxirgi operatsiyalar · ${transactions.size}", color = Navy, fontWeight = FontWeight.Bold,
                fontSize = 16.sp, modifier = Modifier.padding(top = 4.dp))
        }
        items(transactions) { txn ->
            Card(shape = RoundedCornerShape(14.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
                Column(Modifier.fillMaxWidth().padding(13.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            if (txn.direction == "credit") Icons.Default.ArrowDownward else Icons.Default.ArrowUpward,
                            contentDescription = null,
                            tint = if (txn.direction == "credit") Teal else Blue
                        )
                        Column(Modifier.weight(1f).padding(start = 10.dp)) {
                            Text(txn.merchant, color = Navy, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                            Text("${txn.occurredAt} · ${txn.status}", color = Muted, fontSize = 9.sp)
                        }
                        Text(
                            (if (txn.direction == "credit") "+" else "−") + txn.amount.toString() + " ${txn.currency}",
                            color = if (txn.direction == "credit") Teal else Ink,
                            fontWeight = FontWeight.Bold, fontSize = 11.sp
                        )
                    }
                    TextButton(
                        enabled = !assessing && txn.transactionRef.startsWith("SYN-TXN-"),
                        onClick = {
                            scope.launch {
                                assessing = true
                                assessmentError = null
                                assessment = null
                                runCatching { BackendReadClient.assessDemoTransaction(txn.transactionRef) }
                                    .onSuccess { assessment = it }
                                    .onFailure { assessmentError = it.message ?: "Demo API hozircha mavjud emas." }
                                assessing = false
                            }
                        },
                        contentPadding = PaddingValues(horizontal = 0.dp, vertical = 0.dp)
                    ) { Text(if (assessing) "Tahlil qilinmoqda..." else "Risk Engine bilan demo tahlil", fontSize = 10.sp) }
                    if (assessment?.transactionRef == txn.transactionRef) {
                        val result = assessment!!
                        Text(
                            "Natija: ${result.score}/100 · ${result.band} · Case: ${result.caseId ?: "tavsiya qilinmadi"}",
                            color = Blue, fontWeight = FontWeight.Bold, fontSize = 10.sp
                        )
                        Text(result.authorityBoundary, color = Muted, fontSize = 9.sp)
                    }
                    assessmentError?.let { Text(it, color = Color(0xFFB3261E), fontSize = 9.sp) }
                }
            }
        }
        item {
            Card(shape = RoundedCornerShape(14.dp), colors = CardDefaults.cardColors(containerColor = Color(0xFFE7EEF6))) {
                Text(
                    "Xavfsizlik: to‘liq karta raqami, CVV va OTP ko‘rsatilmaydi yoki saqlanmaydi. Haqiqiy bank bilan ulanish uchun bankning rasmiy sandbox/API hujjati va yozma ruxsati kerak.",
                    color = Ink, fontSize = 10.sp, lineHeight = 15.sp, modifier = Modifier.padding(13.dp)
                )
            }
        }
    }
}

@Composable
private fun Metric(value: String, label: String, modifier: Modifier) {
    Card(modifier, shape = RoundedCornerShape(14.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
        Column(Modifier.padding(12.dp)) { Text(value, color = Navy, fontWeight = FontWeight.ExtraBold, fontSize = 19.sp); Text(label, color = Muted, fontSize = 10.sp) }
    }
}

@Composable
private fun InfoList(title: String, subtitle: String, rows: List<String>) {
    Column(Modifier.fillMaxSize().padding(horizontal = 17.dp, vertical = 13.dp)) {
        Text(title, color = Navy, fontSize = 20.sp, fontWeight = FontWeight.ExtraBold)
        Text(subtitle, color = Muted, fontSize = 12.sp, modifier = Modifier.padding(top = 4.dp, bottom = 13.dp))
        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(rows) { row ->
                Card(shape = RoundedCornerShape(14.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
                    Text(row, color = Ink, fontSize = 12.sp, lineHeight = 18.sp, modifier = Modifier.fillMaxWidth().padding(14.dp))
                }
            }
        }
    }
}
