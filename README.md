**Nama:**[Eben Heyjer Zai]
**NIM:** [2481014]
**Kelas:** [Teknik Informatika]
**Mata Kuliah:** Pemrograman Berorientasi Objek

## Catatan Pembelajaran
1. Inheritance (Pewarisan)
Child class mewarisi properties dan methods dari parent
Keyword: extends
Contoh: Mobil extends Kendaraan
2. super Keyword
Memanggil constructor parent: super(merk, warna, tahun)
Memanggil method parent: super.klakson()
3. Multilevel Inheritance
Hierarki 3 level: Kendaraan → Mobil → MobilSport
Constructor chain dari parent ke child
4. instanceof Operator
Mengecek tipe object saat runtime
Child class juga instance dari parent class
5. Access Modifier
protected - bisa diakses child class
private - hanya di class sendiri, butuh getter