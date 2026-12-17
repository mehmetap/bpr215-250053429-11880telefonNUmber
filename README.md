# Telefon rehberi

**BPR 215 · Veri Yapıları · Ödev 3**  
Mehmetcan Sütsatan · 250053429 · Alanya Üniversitesi

Program aynı 15 kişi üzerinde adla ve telefonla aramayı gösterir. İlk ağaçta Pelin Ateş’i bulmak için 4 düğüm incelenir. Kişiler alfabetik sırayla eklendiğinde aynı arama 15 düğüme çıkar.

## Çalıştırma

JDK 21 ile test edildi. Harici kütüphane gerekmez. Projeyi ilk kez indiriyorsanız terminalde şu komutları çalıştırın.

```powershell
git clone https://github.com/mehmetap/bpr215-250053429-11880telefonNUmber.git
cd bpr215-250053429-11880telefonNUmber
```

Proje kökünde, `src` klasörünün bulunduğu dizinde derleyin ve çalıştırın.

```powershell
javac -encoding UTF-8 -d build src/Main.java src/Contact.java src/ContactTree.java src/TreeNode.java src/PhoneIndex.java
java -cp build Main
```

Program örnek verilerle otomatik çalışır. Çıktıyı dosyaya kaydetmek için son komutu `java -cp build Main > cikti.txt` şeklinde çalıştırın.

## Dosyalar

| Kaynak | Görevi |
| --- | --- |
| [Main.java](src/Main.java) | Örnek kişileri oluşturur, deneyleri çalıştırır ve sonuçları yazdırır. |
| [Contact.java](src/Contact.java) | Adı ve telefonu doğrular. Eşitlik ve hash değeri için telefonu kullanır. |
| [TreeNode.java](src/TreeNode.java) | Bir kişi ile sol ve sağ çocuk bağlantılarını tutar. |
| [ContactTree.java](src/ContactTree.java) | Ada göre ekleme, arama, silme, önekle listeleme ve yükseklik hesabı yapar. |
| [PhoneIndex.java](src/PhoneIndex.java) | Telefonları hash tablosunda saklar. Çakışan kayıtları aynı kovada zincirler. |

## Beklenen sonuçlar

| Deney | Sonuç |
| --- | --- |
| İlk ağaç | 15 kişi, yükseklik 3, kök Hande Yurt |
| Önek araması | K → Kerem Bal, Le → Leyla Kurt |
| Sırayla silme | Ahmet Kaya, Berk Aslan ve Hande Yurt silinir. Yeni kök Irmak Sezer olur. |
| Alfabetik ekleme | Yükseklik 14 olur. |
| Telefon indeksi | 7. kayıtta 8 → 16, 13. kayıtta 16 → 32 kova |
| Telefon silme | 5376397250 önce Hande Yurt’u getirir, silindikten sonra bulunamaz. |
| HashSet | İçe aktarılan 6 kayıttan 4 benzersiz telefon kalır. |
| HashMap | Alanya 7, Antalya 3, Manavgat 2, Konya 2, İzmir 1 |

Ağaçtan silme deneyi başlangıç dizisini değiştirmez. Telefon indeksi ve şehir sayımı bu nedenle 15 kişinin tamamını kullanır. Şehirlerin yazdırılma sırası değişebilir.

## Hata durumları

Mert Deniz aramasında `Kişi bulunamadı.` yazdırılır. Aynı adla ikinci Hande Yurt kaydını ekleme girişimi `false` döndürür. Her iki durumda da program devam eder.

Aşağıdaki istisnalar ayrı testlerde alınmıştır. Örnek girdiler sırasıyla boş ad, 4320000000, 532000000X ve `insert(null)` çağrısıdır.

```text
java.lang.IllegalArgumentException: Ad boş olamaz.
java.lang.IllegalArgumentException: Telefon 5 ile başlamalı ve 10 rakam olmalıdır.
java.lang.IllegalArgumentException: Telefon yalnızca rakam içermelidir.
java.lang.IllegalArgumentException: Contact cannot be null.

```

<details>
<summary>Main programının tam konsol çıktısı</summary>

```text
BPR215 Ödev 3 | Mehmetcan Sütsatan | 250053429

2. İlk ağaç
Inorder
Ahmet Kaya - 5559778857 (Alanya)
Berk Aslan - 5463383683 (Manavgat)
Cansu Er - 5458085012 (Alanya)
Derya Polat - 5334234785 (Antalya)
Emre Tan - 5500282669 (İzmir)
Fatma Gezer - 5550951092 (Alanya)
Gökhan Uslu - 5496843463 (Konya)
Hande Yurt - 5376397250 (Alanya)
Irmak Sezer - 5379343270 (Antalya)
Kerem Bal - 5312597620 (Alanya)
Leyla Kurt - 5342604684 (Alanya)
Murat Er - 5366496171 (Konya)
Nazlı Koç - 5302996023 (Manavgat)
Okan Tekin - 5403804733 (Antalya)
Pelin Ateş - 5387180606 (Alanya)
Preorder
Hande Yurt - 5376397250 (Alanya)
Derya Polat - 5334234785 (Antalya)
Berk Aslan - 5463383683 (Manavgat)
Ahmet Kaya - 5559778857 (Alanya)
Cansu Er - 5458085012 (Alanya)
Fatma Gezer - 5550951092 (Alanya)
Emre Tan - 5500282669 (İzmir)
Gökhan Uslu - 5496843463 (Konya)
Murat Er - 5366496171 (Konya)
Kerem Bal - 5312597620 (Alanya)
Irmak Sezer - 5379343270 (Antalya)
Leyla Kurt - 5342604684 (Alanya)
Okan Tekin - 5403804733 (Antalya)
Nazlı Koç - 5302996023 (Manavgat)
Pelin Ateş - 5387180606 (Alanya)
Kişi sayısı: 15
Yükseklik: 3

3. İsimle arama ve önekle listeleme
"Pelin Ateş" aranırken 4 düğüme bakıldı.
Pelin Ateş - 5387180606 (Alanya)
"Mert Deniz" aranırken 4 düğüme bakıldı.
Kişi bulunamadı.
K ile başlayanlar
Kerem Bal - 5312597620 (Alanya)
Le ile başlayanlar
Leyla Kurt - 5342604684 (Alanya)
Aynı isimle ikinci kişi eklendi mi? false

4. Ağaçtan silme
Ahmet Kaya silindi mi? true
Preorder
Hande Yurt - 5376397250 (Alanya)
Derya Polat - 5334234785 (Antalya)
Berk Aslan - 5463383683 (Manavgat)
Cansu Er - 5458085012 (Alanya)
Fatma Gezer - 5550951092 (Alanya)
Emre Tan - 5500282669 (İzmir)
Gökhan Uslu - 5496843463 (Konya)
Murat Er - 5366496171 (Konya)
Kerem Bal - 5312597620 (Alanya)
Irmak Sezer - 5379343270 (Antalya)
Leyla Kurt - 5342604684 (Alanya)
Okan Tekin - 5403804733 (Antalya)
Nazlı Koç - 5302996023 (Manavgat)
Pelin Ateş - 5387180606 (Alanya)
Yükseklik: 3
Berk Aslan silindi mi? true
Preorder
Hande Yurt - 5376397250 (Alanya)
Derya Polat - 5334234785 (Antalya)
Cansu Er - 5458085012 (Alanya)
Fatma Gezer - 5550951092 (Alanya)
Emre Tan - 5500282669 (İzmir)
Gökhan Uslu - 5496843463 (Konya)
Murat Er - 5366496171 (Konya)
Kerem Bal - 5312597620 (Alanya)
Irmak Sezer - 5379343270 (Antalya)
Leyla Kurt - 5342604684 (Alanya)
Okan Tekin - 5403804733 (Antalya)
Nazlı Koç - 5302996023 (Manavgat)
Pelin Ateş - 5387180606 (Alanya)
Yükseklik: 3
Hande Yurt silindi mi? true
Preorder
Irmak Sezer - 5379343270 (Antalya)
Derya Polat - 5334234785 (Antalya)
Cansu Er - 5458085012 (Alanya)
Fatma Gezer - 5550951092 (Alanya)
Emre Tan - 5500282669 (İzmir)
Gökhan Uslu - 5496843463 (Konya)
Murat Er - 5366496171 (Konya)
Kerem Bal - 5312597620 (Alanya)
Leyla Kurt - 5342604684 (Alanya)
Okan Tekin - 5403804733 (Antalya)
Nazlı Koç - 5302996023 (Manavgat)
Pelin Ateş - 5387180606 (Alanya)
Yükseklik: 3

5. Dengesiz ağaç deneyi
Tablo sırasıyla kurulan ağacın yüksekliği: 3
Alfabetik sırayla kurulan ağacın yüksekliği: 14
Alfabetik sırayla kurulan ağaçta arama
"Pelin Ateş" aranırken 15 düğüme bakıldı.
Pelin Ateş - 5387180606 (Alanya)
İlk ağaçtaki aynı aramanın sonucu 3. bölümde gösterildi.

6. Telefon indeksi
7. kayıtta kapasite 8 -> 16
13. kayıtta kapasite 16 -> 32
0: 2 kayıt
1: 0 kayıt
2: 0 kayıt
3: 0 kayıt
4: 0 kayıt
5: 0 kayıt
6: 2 kayıt
7: 0 kayıt
8: 0 kayıt
9: 0 kayıt
10: 0 kayıt
11: 0 kayıt
12: 0 kayıt
13: 1 kayıt
14: 0 kayıt
15: 1 kayıt
16: 1 kayıt
17: 0 kayıt
18: 0 kayıt
19: 0 kayıt
20: 1 kayıt
21: 0 kayıt
22: 1 kayıt
23: 0 kayıt
24: 1 kayıt
25: 2 kayıt
26: 0 kayıt
27: 1 kayıt
28: 0 kayıt
29: 1 kayıt
30: 0 kayıt
31: 1 kayıt
5376397250 aranıyor.
Hande Yurt - 5376397250 (Alanya)
5320000000 aranıyor.
Kişi bulunamadı.
5376397250 silindi mi? true
5376397250 aranıyor.
Kişi bulunamadı.

7. Java Collections
HashSet boyutu: 4
Antalya: 3
Manavgat: 2
Konya: 2
İzmir: 1
Alanya: 7
```

</details>
