public class DSAHashTable {
    private DSAHashEntry[] hashArray;
    private int count; 
    private static final double UPPER_LOAD_FACTOR = 0.7;
    private static final double LOWER_LOAD_FACTOR = 0.4;


    public DSAHashTable(int tableSize) {
        int actualSize = nextPrime(tableSize);
        hashArray = new DSAHashEntry[actualSize];
        count = 0;
    }

    // Hash function to convert airport codes into indices for the hash table
    private int hash(String inKey) {
        int sum = 0;
        for (int i = 0; i < inKey.length(); i++) {
            sum += (int) inKey.charAt(i);
        }
        return sum % hashArray.length;
    }

    // Linear probing to resolve collisions
    private int stepHash(String inKey) {
        int step = 1;
        return step;
    }

    // Insert airport information into the hash table
    public void put(String inKey, String inValue) {
        int hashIdx = hash(inKey);
        int origIdx = hashIdx;
        boolean giveUp = false;
        while (!giveUp && (hashArray[hashIdx] != null && hashArray[hashIdx].getState() == 1)) {
            if (hashArray[hashIdx].getKey().equals(inKey)) {
                giveUp = true;
            } else {
                hashIdx = (hashIdx + stepHash(inKey)) % hashArray.length;
                if (hashIdx == origIdx) {
                    giveUp = true;
                }
            }
        }
        if (!giveUp) {
            hashArray[hashIdx] = new DSAHashEntry(inKey, inValue);
            count++;
        }
    }

    // Search for airport information based on airport code
    public String get(String inKey) {
        int hashIdx = hash(inKey);
        int origIdx = hashIdx;
        boolean found = false;
        boolean giveUp = false;
        while (!found && !giveUp && (hashArray[hashIdx] != null)) {
            if (hashArray[hashIdx].getKey().equals(inKey) && hashArray[hashIdx].getState() == 1) {
                found = true;
            } else {
                hashIdx = (hashIdx + stepHash(inKey)) % hashArray.length;
                if (hashIdx == origIdx) {
                    giveUp = true;
                }
            }
        }
        if (found) {
            return hashArray[hashIdx].getValue();
        }
        return null;
    }

    // Delete airport information based on airport code
    public void remove(String inKey) {
        int hashIdx = hash(inKey);
        int origIdx = hashIdx;
        boolean found = false;
        boolean giveUp = false;
        while (!found && !giveUp && (hashArray[hashIdx] != null)) {
            if (hashArray[hashIdx].getKey().equals(inKey)) {
                found = true;
            } else {
                hashIdx = (hashIdx + stepHash(inKey)) % hashArray.length;
                if (hashIdx == origIdx) {
                    giveUp = true;
                }
            }
        }
        if (found) {
            hashArray[hashIdx].setState(2); // Mark as deleted
            count--;
        }
    }

    // Get load factor of the hash table
    public double getLoadFactor() {
        return (double) count / hashArray.length;
    }

    // Export the hash table
    public void export() {
        for (DSAHashEntry entry : hashArray) {
            if (entry != null && entry.getState() == 1) {
                System.out.println("Key: " + entry.getKey() + ", Value: " + entry.getValue());
            }
        }
    }

    // Helper method to find the next prime number
    private int nextPrime(int inNum) {
        boolean primeFound = false;
        int nextPrime = inNum;
        while (!primeFound) {
            nextPrime++;
            if (isPrime(nextPrime)) {
                primeFound = true;
            }
        }
        return nextPrime;
    }

    // Helper method to check if a number is prime
    private boolean isPrime(int num) {
        if (num <= 1) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0) {
                return false;
            }
        }
        return true;
    }
}

