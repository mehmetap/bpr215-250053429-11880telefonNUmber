import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

public class Main {
    public static void main(String[] args) {

        System.out.println("BPR215 Ödev 3 | Mehmetcan Sütsatan | 250053429");

        Contact[] contacts = createContacts();
        ContactTree tree = new ContactTree();
        for (Contact contact : contacts) {
            tree.insert(contact);
        }

        System.out.println("\n2. İlk ağaç");
        System.out.println("Inorder");
        tree.printInOrder();
        System.out.println("Preorder");
        tree.printPreOrder();
        int originalHeight = tree.height();
        System.out.println("Kişi sayısı: " + tree.size());
        System.out.println("Yükseklik: " + originalHeight);

        System.out.println("\n3. İsimle arama ve önekle listeleme");
        printSearchResult(tree.find("Pelin Ateş"));
        printSearchResult(tree.find("Mert Deniz"));

        System.out.println("K ile başlayanlar");
        tree.printByPrefix("K");
        System.out.println("Le ile başlayanlar");
        tree.printByPrefix("Le");

        Contact duplicateName = new Contact("Hande Yurt", "5320000000", "Antalya");
        System.out.println("Aynı isimle ikinci kişi eklendi mi? " + tree.insert(duplicateName));

        System.out.println("\n4. Ağaçtan silme");
        deleteAndPrint(tree, "Ahmet Kaya");
        deleteAndPrint(tree, "Berk Aslan");
        deleteAndPrint(tree, "Hande Yurt");

        System.out.println("\n5. Dengesiz ağaç deneyi");
        Contact[] sortedContacts = contacts.clone();
        Arrays.sort(sortedContacts,
                (first, second) -> first.getName().compareTo(second.getName()));

        ContactTree sortedTree = new ContactTree();
        for (Contact contact : sortedContacts) {
            sortedTree.insert(contact);
        }
        System.out.println("Tablo sırasıyla kurulan ağacın yüksekliği: " + originalHeight);
        System.out.println("Alfabetik sırayla kurulan ağacın yüksekliği: " + sortedTree.height());
        System.out.println("Alfabetik sırayla kurulan ağaçta arama");
        printSearchResult(sortedTree.find("Pelin Ateş"));
        System.out.println("İlk ağaçtaki aynı aramanın sonucu 3. bölümde gösterildi.");

        System.out.println("\n6. Telefon indeksi");
        PhoneIndex phoneIndex = new PhoneIndex();
        for (Contact contact : contacts) {
            int previousCapacity = phoneIndex.capacity();
            phoneIndex.put(contact.getPhone(), contact);
            if (phoneIndex.capacity() != previousCapacity) {
                System.out.println(phoneIndex.size() + ". kayıtta kapasite "
                        + previousCapacity + " -> " + phoneIndex.capacity());
            }
        }
        phoneIndex.printBuckets();

        String existingPhone = "5376397250";
        String missingPhone = "5320000000";
        printPhoneSearch(phoneIndex, existingPhone);
        printPhoneSearch(phoneIndex, missingPhone);
        System.out.println(existingPhone + " silindi mi? " + phoneIndex.remove(existingPhone));
        printPhoneSearch(phoneIndex, existingPhone);

        System.out.println("\n7. Java Collections");
        Contact[] importedContacts = {
                new Contact("Selin Ak", "5459990001", "Alanya"),
                new Contact("Tolga Yaman", "5459990002", "Konya"),
                new Contact("Selin Ak", "5459990001", "Alanya"),
                new Contact("Umut Ece", "5459990003", "Antalya"),
                new Contact("Veli Oral", "5459990004", "İzmir"),
                new Contact("Tolga Yaman", "5459990002", "Konya")
        };

        HashSet<Contact> uniqueContacts = new HashSet<>();
        for (Contact contact : importedContacts) {
            uniqueContacts.add(contact);
        }
        System.out.println("HashSet boyutu: " + uniqueContacts.size());

        HashMap<String, Integer> cityCounts = new HashMap<>();
        for (Contact contact : contacts) {
            String city = contact.getCity();
            cityCounts.put(city, cityCounts.getOrDefault(city, 0) + 1);
        }
        for (Map.Entry<String, Integer> cityCount : cityCounts.entrySet()) {
            System.out.println(cityCount.getKey() + ": " + cityCount.getValue());
        }
    }

    private static Contact[] createContacts() {
        return new Contact[]{
                new Contact("Hande Yurt", "5376397250", "Alanya"),
                new Contact("Derya Polat", "5334234785", "Antalya"),
                new Contact("Murat Er", "5366496171", "Konya"),
                new Contact("Berk Aslan", "5463383683", "Manavgat"),
                new Contact("Fatma Gezer", "5550951092", "Alanya"),
                new Contact("Kerem Bal", "5312597620", "Alanya"),
                new Contact("Okan Tekin", "5403804733", "Antalya"),
                new Contact("Cansu Er", "5458085012", "Alanya"),
                new Contact("Emre Tan", "5500282669", "İzmir"),
                new Contact("Ahmet Kaya", "5559778857", "Alanya"),
                new Contact("Gökhan Uslu", "5496843463", "Konya"),
                new Contact("Irmak Sezer", "5379343270", "Antalya"),
                new Contact("Leyla Kurt", "5342604684", "Alanya"),
                new Contact("Nazlı Koç", "5302996023", "Manavgat"),
                new Contact("Pelin Ateş", "5387180606", "Alanya")
        };
    }

    private static void deleteAndPrint(ContactTree tree, String name) {
        System.out.println(name + " silindi mi? " + tree.delete(name));
        System.out.println("Preorder");
        tree.printPreOrder();
        System.out.println("Yükseklik: " + tree.height());
    }

    private static void printPhoneSearch(PhoneIndex phoneIndex, String phone) {
        System.out.println(phone + " aranıyor.");
        printSearchResult(phoneIndex.get(phone));
    }

    private static void printSearchResult(Contact contact) {
        System.out.println(contact == null ? "Kişi bulunamadı." : contact);
    }
}
