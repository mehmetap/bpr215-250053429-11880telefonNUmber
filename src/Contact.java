public final class Contact {
    private final String name;
    private final String phone;
    private final String city;

    public Contact(String name, String phone, String city) {
        if (name == null || name.trim().isBlank()) {
            throw new IllegalArgumentException("Ad boş olamaz.");
        }

        if (phone == null || phone.length() != 10 || phone.charAt(0) != '5') {
            throw new IllegalArgumentException("Telefon 5 ile başlamalı ve 10 rakam olmalıdır.");
        }

        for (int i = 0; i < phone.length(); i++) {
            if (!Character.isDigit(phone.charAt(i))) {
                throw new IllegalArgumentException("Telefon yalnızca rakam içermelidir.");
            }
        }

        this.name = name.trim();
        this.phone = phone;
        this.city = city;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public String getCity() {
        return city;
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof Contact)) {
            return false;
        }

        Contact other = (Contact) obj;
        return phone.equals(other.phone);
    }

    @Override
    public int hashCode() {
        return phone.hashCode();
    }

    @Override
    public String toString() {
        return name + " - " + phone + " (" + city + ")";
    }
}
