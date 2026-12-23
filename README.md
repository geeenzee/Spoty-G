# Spoty G

Aplikasi musik Android gratis seperti Spotify, bagian dari seri aplikasi **G**.
Metadata lagu, artis, dan playlist diambil dari Spotify (login pakai akun
Spotify kamu sendiri), sedangkan audionya diputar lewat YouTube — bukan dari
Spotify langsung. Gratis, tanpa langganan Premium.

Mau yang lebih ringan dan tanpa login? Ada
[G Music](https://github.com/geeenzee/G-Music), versi mungilnya.

## Download

Download APK terbaru di halaman **[Releases](../../releases)**.

- **1.4 (terbaru):** `Spoty-G-1.4.apk` — sekitar 15 MB, Android 8.0+ (API 26),
  layout keseluruhan identitas **G aurora**.
- Dari versi **1.2 ke atas** update bisa **install timpa** langsung, login dan
  data tidak hilang.
- Dari versi **1.1 ke bawah**: uninstall dulu sekali, baru install versi ini
  (tanda tangan aplikasinya sudah berganti sejak 1.2), lalu login lagi.

## Fitur

- **Home & Search** — top result, filter (All, Playlists, Songs, Artists,
  Albums), Browse all, hasil playlist.
- **Player** — lirik synced yang mengikuti lagu, sleep timer, Smart Shuffle,
  autoplay (radio lagu dari Spotify), equalizer, kecepatan playback.
- **Library** — playlist dan lagu tersimpan, filter, sort (termasuk baru
  ditambahkan dan terakhir diputar), pin, buat playlist sendiri — semua
  tersinkron dengan akun Spotify kamu.
- **Wrapped** — slideshow tahunan: Top Artists, Top Songs, Trading Cards
  interaktif, Top Playlists, Listening Receipts, dan Time Machine.
- **Profile & Settings ala Spotify** — statistik dengar, riwayat, kualitas
  audio Auto/High/FLAC (otomatis turun ke High kalau FLAC tidak tersedia),
  DNS-over-HTTPS fallback.
- **Pencocokan YouTube ketat** — judul dan artis harus sama dengan yang di
  Spotify; cover/remix/live/sped-up ditolak kalau yang dicari lagu aslinya
  (kalau memang cover, player menampilkan label " • Cover"). Kalau tidak ketemu
  versi yang cocok, Spoty G memberi tahu dan tidak memutar lagu lain.

## Cara install

1. Download `Spoty-G-1.4.apk` dari halaman Releases.
2. Install (dari 1.2 ke atas langsung timpa; 1.1 ke bawah uninstall dulu).
3. Login Spotify seperti biasa, lalu putar lagu favoritmu.

## Catatan

- Audio berasal dari YouTube, jadi ketersediaan lagu bisa berubah
  sewaktu-waktu dan sesekali bisa gagal karena proteksi YouTube
  (PoToken/bot-check). Kalau sebuah lagu tidak ketemu, Spoty G akan memberi
  tahu, bukan memutar lagu yang salah.
- Spoty G adalah klien tidak resmi dan tidak berafiliasi dengan Spotify AB
  atau YouTube/Google. Spotify adalah merek dagang Spotify AB.

## Untuk pengembang

Dibangun dengan Jetpack Compose (Kotlin).

### Signing — jangan diubah

Spoty G ditandatangani dengan SATU key rilis permanen: `spotyg-release.keystore`
di root repo ini (alias `spotyg`, RSA 2048, berlaku sampai 2051). **Jangan
pernah mengganti atau menghapus file ini.** Kalau hilang, semua pengguna harus
uninstall Spoty G sebelum bisa install build berikutnya, karena Android
menolak update yang ditandatangani key berbeda.

Password **tidak** ada di repo ini. Password hanya ada di GitHub Actions
Secrets (`KEYSTORE_PASSWORD`, `KEY_ALIAS`, `KEY_PASSWORD`); workflow build
menulis `keystore.properties` dari secret tersebut sebelum build. Cadangan
password disimpan pemilik aplikasi di luar repo.

Build sebelum perubahan ini ditandatangani debug key sekali pakai, jadi build
pertama dengan key ini TIDAK bisa update install lama secara langsung —
uninstall sekali, install build ini, dan semua build sesudahnya update normal.

### Kredit

Spoty G dibangun di atas karya open-source:

- Meld — lapisan metadata Spotify + streaming YouTube
- [Neptune](https://github.com/navneet851/spotify-clone-jetpack-compose) —
  clone Spotify Jetpack Compose asal aplikasi ini
- [SimpMusic](https://github.com/maxrave-dev/SimpMusic) — pemrosesan audio
  crossfade / gaya DJ

Lisensi GPL-3.0 — lihat [LICENSE](LICENSE).
