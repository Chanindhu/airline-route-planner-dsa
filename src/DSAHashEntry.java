// Hash entry class to hold airport information
class DSAHashEntry {
    private String key; 
    private String value; 
    private int state; // State of the entry (0: never used, 1: used, 2: formerly used)

    public DSAHashEntry() {
        key = "";
        value = null;
        state = 0;
    }

    public DSAHashEntry(String inKey, String inValue) {
        key = inKey;
        value = inValue;
        state = 1;
    }

    // Getters and setters
    public String getKey() {
        return key;
    }

    public String getValue() {
        return value;
    }

    public int getState() {
        return state;
    }

    public void setState(int state) {
        this.state = state;
    }
}
