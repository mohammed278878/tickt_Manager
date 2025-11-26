
package mainapp;
class Stadium {
    private String name;
    private int capacity;
    private String website; // تمت الإضافة لحفظ موقع الملعب

    public Stadium(String name, int capacity, String website) {
        this.name = name;
        this.capacity = capacity;
        this.website = website;
    }

    // ===== Getters & Setters =====
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) { this.capacity = capacity; }
    public String getWebsite() { return website; }
    public void setWebsite(String website) { this.website = website; }

    // ===== Overriding =====
    public String toString() {
        return "Stadium{" +
                "name='" + name + '\'' +
                ", capacity=" + capacity +
                ", website='" + website + '\'' +
                '}';
    }

    Object getSName() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }
}