NAMAI - Fabric 1.21.11

BUILD
  1. Pasang JDK 21.
  2. Buka folder ini di IntelliJ IDEA (Gradle akan import otomatis),
     atau jalankan: gradle build   (Gradle 9.x)
  3. Hasil: build/libs/namai-1.0.0.jar
  4. Taruh jar di folder mods (client DAN server), bersama Fabric API.

PAKAI
  - Anvil: kolom nama kosong saat item dimasukkan.
    Kode: &c merah, &l tebal, &r reset, &#FF8800 hex, &_ = nama kosong.
    Contoh: &#FF8800Pedang &bApi
  - /namai <nama>   beri nama item di tangan (tanpa argumen = hapus)
  - /warna FF8800   ganti warna nama item di tangan
