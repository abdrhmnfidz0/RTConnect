package com.example.rtconnect.ui.screens.warga

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowForward
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.rtconnect.data.model.Warga
import com.example.rtconnect.data.repository.AppRepository
import com.example.rtconnect.data.repository.MockData
import com.example.rtconnect.ui.components.EmptyStateView
import com.example.rtconnect.ui.components.RTButton
import com.example.rtconnect.ui.components.RTTopAppBar
import com.example.rtconnect.ui.theme.*

@Composable
fun PengumumanScreen(
    onDetailClick: (String) -> Unit,
    onBackClick: () -> Unit
) {
    val list by AppRepository.pengumumanList.collectAsState()

    Scaffold(
        topBar = {
            RTTopAppBar(
                title = "Pengumuman RT",
                subtitle = "Informasi kegiatan warga RT 06",
                showBackButton = true,
                onBackClick = onBackClick,
                showNotification = false
            )
        },
        containerColor = RTCanvas
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Spacer(modifier = Modifier.height(8.dp))
            }

            items(list) { item ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .border(1.dp, RTBorder, RoundedCornerShape(16.dp))
                        .clickable { onDetailClick(item.id) },
                    colors = CardDefaults.cardColors(containerColor = RTWhite),
                    elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = item.judul,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis,
                                style = MaterialTheme.typography.labelLarge.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = RTText,
                                    fontSize = 15.sp,
                                    lineHeight = 20.sp
                                ),
                                modifier = Modifier.weight(1f)
                            )
                            if (item.penting) {
                                Spacer(modifier = Modifier.width(8.dp))
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(8.dp))
                                        .background(RTDanger)
                                        .padding(horizontal = 8.dp, vertical = 3.dp)
                                ) {
                                    Text(
                                        text = "PENTING",
                                        style = MaterialTheme.typography.labelSmall.copy(color = RTRed, fontWeight = FontWeight.Bold, fontSize = 10.sp)
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = item.isi,
                            style = MaterialTheme.typography.bodyMedium.copy(color = RTMuted, fontSize = 13.sp, lineHeight = 19.sp),
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(imageVector = Icons.Outlined.CalendarMonth, contentDescription = null, tint = RTTeal, modifier = Modifier.size(14.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(text = "${item.tanggal} • ${item.waktu}", style = MaterialTheme.typography.bodySmall.copy(color = RTMuted, fontSize = 12.sp))
                            }
                            Icon(imageVector = Icons.AutoMirrored.Outlined.ArrowForward, contentDescription = null, tint = RTTeal, modifier = Modifier.size(16.dp))
                        }
                    }
                }
            }

            if (list.isEmpty()) {
                item {
                    EmptyStateView(
                        title = "Belum Ada Pengumuman",
                        message = "Informasi dan kegiatan terbaru dari pengurus RT 06 akan tampil di sini.",
                        icon = Icons.Outlined.Announcement
                    )
                }
            }

            item {
                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }
}

@Composable
fun DetailPengumumanScreen(
    pengumumanId: String,
    onBackClick: () -> Unit
) {
    val pengumumanList by AppRepository.pengumumanList.collectAsState()
    val item = pengumumanList.find { it.id == pengumumanId } ?: pengumumanList.firstOrNull() ?: MockData.pengumumanList.first()

    Scaffold(
        topBar = {
            RTTopAppBar(
                title = "Detail Pengumuman",
                showBackButton = true,
                onBackClick = onBackClick,
                showNotification = false
            )
        },
        containerColor = RTCanvas
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(20.dp)
                .verticalScroll(rememberScrollState())
        ) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .border(1.dp, RTBorder, RoundedCornerShape(16.dp)),
                colors = CardDefaults.cardColors(containerColor = RTWhite)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text(
                        text = item.judul,
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = RTText,
                            fontSize = 22.sp
                        )
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Dipublikasikan oleh ${item.penulis} • ${item.tanggal}",
                        style = MaterialTheme.typography.bodySmall.copy(color = RTMuted, fontSize = 12.sp)
                    )

                    HorizontalDivider(modifier = Modifier.padding(vertical = 16.dp), color = RTBorder)

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(imageVector = Icons.Outlined.AccessTime, contentDescription = null, tint = RTTeal, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(text = "Waktu: ${item.waktu}", style = MaterialTheme.typography.bodyMedium.copy(color = RTText, fontWeight = FontWeight.SemiBold))
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(imageVector = Icons.Outlined.Place, contentDescription = null, tint = RTTeal, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(text = "Lokasi: ${item.lokasi}", style = MaterialTheme.typography.bodyMedium.copy(color = RTText, fontWeight = FontWeight.SemiBold))
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = "Isi Pengumuman",
                        style = MaterialTheme.typography.labelLarge.copy(color = RTText, fontWeight = FontWeight.Bold)
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = item.isi,
                        style = MaterialTheme.typography.bodyLarge.copy(color = RTText, lineHeight = 22.sp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
fun BantuanSosialScreen(
    onBackClick: () -> Unit
) {
    val list = MockData.bantuanSosialList

    Scaffold(
        topBar = {
            RTTopAppBar(
                title = "Bantuan Sosial",
                subtitle = "Program bantuan untuk warga RT 06",
                showBackButton = true,
                onBackClick = onBackClick,
                showNotification = false
            )
        },
        containerColor = RTCanvas
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Spacer(modifier = Modifier.height(8.dp))
                // Info banner
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(RTMint)
                        .padding(14.dp)
                ) {
                    Text(
                        text = "Program bansos disalurkan secara transparan dan diverifikasi langsung oleh Pengurus RT 06.",
                        style = MaterialTheme.typography.bodySmall.copy(color = RTNavy, fontSize = 12.sp)
                    )
                }
            }

            items(list) { item ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(14.dp))
                        .border(1.dp, RTBorder, RoundedCornerShape(14.dp)),
                    colors = CardDefaults.cardColors(containerColor = RTWhite)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = item.namaProgram,
                                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold, color = RTText, fontSize = 15.sp),
                                modifier = Modifier.weight(1f)
                            )
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(6.dp))
                                    .background(RTMint)
                                    .padding(horizontal = 8.dp, vertical = 4.dp)
                            ) {
                                Text(text = item.status, style = MaterialTheme.typography.labelSmall.copy(color = RTTeal, fontWeight = FontWeight.Bold, fontSize = 10.sp))
                            }
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(text = "Sasaran: ${item.kriteria}", style = MaterialTheme.typography.bodySmall.copy(color = RTMuted))
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(text = "Periode: ${item.periode} • Kuota: ${item.jumlahPenerima} Keluarga", style = MaterialTheme.typography.bodySmall.copy(color = RTMuted))
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }
}

@Composable
fun NotifikasiScreen(
    onBackClick: () -> Unit
) {
    val notifications by AppRepository.notifications.collectAsState()
    // Warga hanya melihat notifikasi untuk warga (bukan alert internal admin)
    val notifs = notifications.filter { !it.forAdmin }

    Scaffold(
        topBar = {
            RTTopAppBar(
                title = "Notifikasi",
                showBackButton = true,
                onBackClick = onBackClick,
                showNotification = false
            )
        },
        containerColor = RTCanvas
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            item { Spacer(modifier = Modifier.height(8.dp)) }

            items(notifs, key = { it.id }) { notif ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(14.dp))
                        .border(1.dp, if (!notif.isRead) RTTeal else RTBorder, RoundedCornerShape(14.dp))
                        .clickable { AppRepository.markNotificationAsRead(notif.id) },
                    colors = CardDefaults.cardColors(containerColor = RTWhite),
                    elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .background(RTMint),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(imageVector = Icons.Outlined.Notifications, contentDescription = null, tint = RTTeal, modifier = Modifier.size(20.dp))
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(text = notif.title, style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold, color = RTText, fontSize = 14.sp))
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(text = notif.message, style = MaterialTheme.typography.bodySmall.copy(color = RTMuted, fontSize = 12.sp))
                        }
                    }
                }
            }

            if (notifs.isEmpty()) {
                item {
                    EmptyStateView(
                        title = "Belum Ada Notifikasi",
                        message = "Pemberitahuan tagihan dan laporan Anda akan tampil di sini.",
                        icon = Icons.Outlined.NotificationsNone
                    )
                }
            }

            item { Spacer(modifier = Modifier.height(24.dp)) }
        }
    }
}

@Composable
fun ProfilKeluargaScreen(
    onLogout: () -> Unit
) {
    val currentUser by AppRepository.currentUser.collectAsState()
    val wargaList by AppRepository.wargaList.collectAsState()
    val currentWarga = wargaList.find {
        (currentUser.familyId != null && it.id == currentUser.familyId) ||
        (currentUser.phoneNumber.isNotBlank() && it.noHp.replace(" ", "") == currentUser.phoneNumber.replace(" ", "")) ||
        it.namaLengkap.equals(currentUser.fullName, ignoreCase = true)
    }
    val user = currentWarga ?: Warga(
        id = currentUser.familyId ?: currentUser.id,
        noKk = "-",
        namaKepalaKeluarga = currentUser.fullName,
        blokRumah = currentUser.address.substringBefore(", RT").ifBlank { "RT 06 / RW 01" },
        noHp = currentUser.phoneNumber,
        jumlahAnggota = 1
    )
    var showChangePasswordDialog by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            RTTopAppBar(
                title = "Profil Keluarga",
                subtitle = "Data kependudukan RT 06",
                showBackButton = false,
                showNotification = false
            )
        },
        containerColor = RTCanvas
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 20.dp)
                .verticalScroll(rememberScrollState())
        ) {
            Spacer(modifier = Modifier.height(16.dp))

            // User Info Header
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .border(1.dp, RTBorder, RoundedCornerShape(16.dp)),
                colors = CardDefaults.cardColors(containerColor = RTWhite)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(
                        modifier = Modifier
                            .size(70.dp)
                            .clip(RoundedCornerShape(35.dp))
                            .background(RTNavy),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = user.namaKepalaKeluarga.split(" ").filter { it.isNotBlank() }.take(2).joinToString("") { it.take(1).uppercase() }.ifEmpty { "W" },
                            style = MaterialTheme.typography.titleLarge.copy(color = RTWhite, fontWeight = FontWeight.Bold)
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = user.namaKepalaKeluarga,
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = RTText, fontSize = 18.sp)
                    )
                    Text(
                        text = "Kepala Keluarga • ${user.blokRumah}",
                        style = MaterialTheme.typography.bodySmall.copy(color = RTMuted, fontSize = 13.sp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Detail Data KK
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .border(1.dp, RTBorder, RoundedCornerShape(16.dp)),
                colors = CardDefaults.cardColors(containerColor = RTWhite)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text(text = "Informasi Kependudukan", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = RTText, fontSize = 15.sp))
                    Spacer(modifier = Modifier.height(12.dp))

                    ProfileItemRow("Nomor Kartu Keluarga", user.noKk)
                    ProfileItemRow("Alamat / Blok", "${user.blokRumah}, RT 06 / RW 01")
                    ProfileItemRow("Nomor Ponsel", user.noHp)
                    ProfileItemRow("Jumlah Anggota", "${user.jumlahAnggota} Jiwa")
                    ProfileItemRow("Status Iuran", "Aktif (Iuran Bulanan)")
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Keamanan Akun & Ganti Kata Sandi
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .border(1.dp, RTBorder, RoundedCornerShape(16.dp)),
                colors = CardDefaults.cardColors(containerColor = RTWhite)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Keamanan Akun",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = RTNavy, fontSize = 15.sp)
                    )
                    Spacer(modifier = Modifier.height(10.dp))

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(10.dp))
                            .clickable { showChangePasswordDialog = true }
                            .padding(vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(38.dp)
                                .clip(CircleShape)
                                .background(RTMint),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(imageVector = Icons.Outlined.Lock, contentDescription = null, tint = RTTeal, modifier = Modifier.size(18.dp))
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(text = "Ganti Kata Sandi Akun", style = MaterialTheme.typography.labelLarge.copy(color = RTText, fontWeight = FontWeight.Bold))
                            Text(text = "Perbarui kata sandi untuk keamanan akses data warga", style = MaterialTheme.typography.bodySmall.copy(color = RTMuted, fontSize = 11.sp))
                        }
                        Icon(imageVector = Icons.AutoMirrored.Outlined.ArrowForward, contentDescription = null, tint = RTMuted, modifier = Modifier.size(18.dp))
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Logout Button
            OutlinedButton(
                onClick = onLogout,
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 50.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = RTRed),
                border = androidx.compose.foundation.BorderStroke(1.dp, RTRed.copy(alpha = 0.7f))
            ) {
                Icon(imageVector = Icons.Outlined.Logout, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text(text = "Keluar dari Akun", fontWeight = FontWeight.Bold)
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }

    if (showChangePasswordDialog) {
        com.example.rtconnect.ui.screens.admin.ChangePasswordDialog(
            userId = currentUser.id,
            title = "Ganti Kata Sandi Warga",
            onDismiss = { showChangePasswordDialog = false }
        )
    }
}

@Composable
fun ProfileItemRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium.copy(color = RTMuted, fontSize = 13.sp),
            modifier = Modifier.weight(1f)
        )
        Spacer(modifier = Modifier.width(12.dp))
        Text(
            text = value,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
            style = MaterialTheme.typography.labelLarge.copy(color = RTText, fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
        )
    }
}
