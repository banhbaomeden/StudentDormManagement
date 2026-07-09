package model;

public class Bill {
    private int billId;
    private int roomId;
    private int month;
    private int year;
    private double roomFee;
    private double electricFee;
    private double waterFee;
    private double internetFee;
    private double serviceFee;
    private double total;
    private String status;

    public Bill() {
    }

    public Bill(int billId, int roomId, int month, int year, double roomFee, double electricFee, double waterFee, double internetFee, double serviceFee, double total, String status) {
        this.billId = billId;
        this.roomId = roomId;
        this.setMonth(month);
        this.setYear(year);
        this.setRoomFee(roomFee);
        this.setElectricFee(electricFee);
        this.setWaterFee(waterFee);
        this.setInternetFee(internetFee);
        this.setServiceFee(serviceFee);
        this.setTotal(total);
        this.status = status;
    }

    public int getBillId() {
        return billId;
    }

    public void setBillId(int billId) {
        this.billId = billId;
    }

    public int getRoomId() {
        return roomId;
    }

    public void setRoomId(int roomId) {
        this.roomId = roomId;
    }

    public int getMonth() {
        return month;
    }

    public void setMonth(int month) {
        if (month < 1 || month > 12) throw new IllegalArgumentException("Invalid month! Must be between 1 and 12.");
        this.month = month;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        if (year < 2000) throw new IllegalArgumentException("Invalid year!");
        this.year = year;
    }

    public double getRoomFee() {
        return roomFee;
    }

    public void setRoomFee(double roomFee) {
        if (roomFee < 0) throw new IllegalArgumentException("Room fee cannot be negative!");
        this.roomFee = roomFee;
    }

    public double getElectricFee() {
        return electricFee;
    }

    public void setElectricFee(double electricFee) {
        if (electricFee < 0) throw new IllegalArgumentException("Electric fee cannot be negative!");
        this.electricFee = electricFee;
    }

    public double getWaterFee() {
        return waterFee;
    }

    public void setWaterFee(double waterFee) {
        if (waterFee < 0) throw new IllegalArgumentException("Water fee cannot be negative!");
        this.waterFee = waterFee;
    }

    public double getInternetFee() {
        return internetFee;
    }

    public void setInternetFee(double internetFee) {
        if (internetFee < 0) throw new IllegalArgumentException("Internet fee cannot be negative!");
        this.internetFee = internetFee;
    }

    public double getServiceFee() {
        return serviceFee;
    }

    public void setServiceFee(double serviceFee) {
        if (serviceFee < 0) throw new IllegalArgumentException("Service fee cannot be negative!");
        this.serviceFee = serviceFee;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        if (total < 0) throw new IllegalArgumentException("Total amount cannot be negative!");
        this.total = total;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
