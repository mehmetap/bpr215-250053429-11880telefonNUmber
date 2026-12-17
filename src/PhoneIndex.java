public class PhoneIndex {
    private static class Entry {
        final String phone;
        Contact contact;
        Entry next;

        Entry(String phone, Contact contact, Entry next) {
            this.phone = phone;
            this.contact = contact;
            this.next = next;
        }
    }

    private Entry[] buckets = new Entry[8];
    private int size;

    private int bucketIndex(String phone) {
        return Math.floorMod(phone.hashCode(), buckets.length);
    }

    public void put(String phone, Contact contact) {
        int index = bucketIndex(phone);
        Entry current = buckets[index];
        while (current != null) {
            if (current.phone.equals(phone)) {
                current.contact = contact;
                return;
            }
            current = current.next;
        }

        buckets[index] = new Entry(phone, contact, buckets[index]);
        size++;
        if (size > buckets.length * 0.75) {
            resize();
        }
    }

    private void resize() {
        Entry[] oldBuckets = buckets;
        buckets = new Entry[oldBuckets.length * 2];

        for (Entry head : oldBuckets) {
            Entry current = head;
            while (current != null) {
                Entry nextInOldBucket = current.next;
                int newIndex = bucketIndex(current.phone);
                current.next = buckets[newIndex];
                buckets[newIndex] = current;
                current = nextInOldBucket;
            }
        }
    }

    public Contact get(String phone) {
        Entry current = buckets[bucketIndex(phone)];
        while (current != null) {
            if (current.phone.equals(phone)) {
                return current.contact;
            }
            current = current.next;
        }
        return null;
    }

    public boolean remove(String phone) {
        int index = bucketIndex(phone);
        Entry current = buckets[index];
        Entry previous = null;

        while (current != null) {
            if (current.phone.equals(phone)) {
                if (previous == null) {
                    buckets[index] = current.next;
                } else {
                    previous.next = current.next;
                }
                size--;
                return true;
            }
            previous = current;
            current = current.next;
        }
        return false;
    }

    public int size() {
        return size;
    }

    public int capacity() {
        return buckets.length;
    }

    public void printBuckets() {
        for (int i = 0; i < buckets.length; i++) {
            int count = 0;
            for (Entry current = buckets[i]; current != null; current = current.next) {
                count++;
            }
            System.out.println(i + ": " + count + " kayıt");
        }
    }
}
