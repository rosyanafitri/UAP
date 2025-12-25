package model;

public class Reservation {
    private String customer;
    private String treatment;
    private String date;
    private String time;
    private double price;

    public Reservation(String customer, String treatment, String date, String time, double price) {
        this.customer = customer;
        this.treatment = treatment;
        this.date = date;
        this.time = time;
        this.price = price;
    }

    public String toCSV() {
        return customer + "," + treatment + "," + date + "," + time + "," + price;
    }
}
