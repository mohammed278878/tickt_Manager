
package mainapp;

class Ticket {
    private String name;
    private String number;
    private String stadiumName;
    private String seatNumber;
    private double price;

    public Ticket(String name, String number, String stadiumName, String seatNumber, double price) {
        this.name = name;
        this.number = number;
        this.stadiumName = stadiumName;
        this.seatNumber = seatNumber;
        this.price = price;
    }

    // ===== Getters & Setters =====
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getNumber() { return number; }
    public void setNumber(String number) { this.number = number; }
    public String getStadiumName() { return stadiumName; }
    public void setStadiumName(String stadiumName) { this.stadiumName = stadiumName; }
    public String getSeatNumber() { return seatNumber; }
    public void setSeatNumber(String seatNumber) { this.seatNumber = seatNumber; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    // ===== Overriding =====
    public String toString() {
        return "Ticket{" +
                "name='" + name + '\'' +
                ", number='" + number + '\'' +
                ", stadiumName='" + stadiumName + '\'' +
                ", seatNumber='" + seatNumber + '\'' +
                ", price=" + price +
                '}';
    }

    Object getSNumber() {
        throw new UnsupportedOperationException("Not supported yet."); 
    }
}
