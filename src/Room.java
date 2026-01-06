public class Room {
    private int number;
    private int beds;
    private double pricePerNight;
    private boolean occupied;

    public Room(int number, int beds, double pricePerNight, boolean occupied) {
        this.number = number;
        this.beds = beds;
        this.pricePerNight = pricePerNight;
        this.occupied = occupied;
    }

    public int getNumber() {
        return number;
    }

    public int getBeds() {
        return beds;
    }

    public double getPricePerNight() {
        return pricePerNight;
    }

    public boolean isOccupied() {
        return occupied;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public void setBeds(int beds) {
        this.beds = beds;
    }

    public void setPricePerNight(double pricePerNight) {
        this.pricePerNight = pricePerNight;
    }

    public void setOccupied(boolean occupied) {
        this.occupied = occupied;
    }

    @Override
    public String toString() {
        return "Pokoj c. " + number + 
               " Luzka: " + beds + 
               " Cena/noc: " + pricePerNight + " Kc" +
               "  " + (occupied ? "Obsazeno" : "Volno");
    }
}
