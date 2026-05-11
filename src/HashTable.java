public class HashTable {
    private LinkedList[] table;
    private int capacity;
    private int size;

    public HashTable(int capacity) {
        this.capacity = capacity;
        this.size = 0;
        this.table = new LinkedList[capacity];

        for (int i = 0; i < capacity; i++) {
            table[i] = new LinkedList();
        }
    }

    private int hash(String password) {
        int hashValue = 0;

        for (int i = 0; i < password.length(); i++) {
            hashValue = (hashValue * 31 + password.charAt(i)) % capacity;
        }

        return Math.abs(hashValue);
    }

    public boolean addPassword(String username, String password) {
        int index = hash(password);

        if (table[index].containsPassword(password)) {
            return false;
        }

        PasswordAnalyzer analyzer = new PasswordAnalyzer();
        int score = analyzer.calculateStrengthScore(password);
        String label = analyzer.getStrengthLabel(score);

        PasswordEntry entry = new PasswordEntry(username, password, score, label);
        boolean added = table[index].add(entry);

        if (added) {
            size++;
        }

        return added;
    }

    public PasswordEntry searchByUsername(String username) {
        for (int i = 0; i < capacity; i++) {
            PasswordEntry found = table[i].searchByUsername(username);
            if (found != null) {
                return found;
            }
        }

        return null;
    }

    public boolean searchByPassword(String password) {
        int index = hash(password);
        return table[index].containsPassword(password);
    }

    public boolean deleteByUsername(String username) {
        for (int i = 0; i < capacity; i++) {
            boolean deleted = table[i].deleteByUsername(username);
            if (deleted) {
                size--;
                return true;
            }
        }

        return false;
    }

    public void displayAllPasswords() {
        if (size == 0) {
            System.out.println("Registry is empty.");
            return;
        }

        for (int i = 0; i < capacity; i++) {
            if (!table[i].isEmpty()) {
                System.out.println("\nBucket " + i + ":");
                table[i].displayAll();
            }
        }
    }

    public void displayStatistics() {
        int weakCount = 0;
        int usedBuckets = 0;

        for (int i = 0; i < capacity; i++) {
            if (!table[i].isEmpty()) {
                usedBuckets++;
            }
            weakCount += table[i].countWeakPasswords();
        }

        System.out.println("\n--- Registry Statistics ---");
        System.out.println("Total passwords: " + size);
        System.out.println("Used buckets: " + usedBuckets + "/" + capacity);
        System.out.println("Weak passwords: " + weakCount);
        System.out.println("Strong or medium passwords: " + (size - weakCount));
    }
}
