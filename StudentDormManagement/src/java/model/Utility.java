package model;

public class Utility {
    private int utilityId;
    private int roomId;
    private int month;
    private int year;
    private int electricOld;
    private int electricNew;
    private int waterOld;
    private int waterNew;
    private double electricPrice;
    private double waterPrice;

    public Utility() {
    }

    public Utility(int utilityId, int roomId, int month, int year, int electricOld, int electricNew, int waterOld, int waterNew, double electricPrice, double waterPrice) {
        this.utilityId = utilityId;
        this.roomId = roomId;
        this.setMonth(month);
        this.setYear(year);
        this.electricOld = electricOld;
        this.setElectricNew(electricNew);
        this.waterOld = waterOld;
        this.setWaterNew(waterNew);
        this.setElectricPrice(electricPrice);
        this.setWaterPrice(waterPrice);
    }

    public int getUtilityId() {
        return utilityId;
    }

    public void setUtilityId(int utilityId) {
        this.utilityId = utilityId;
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
        if (month < 1 || month > 12) {
            throw new IllegalArgumentException("Invalid month! Must be between 1 and 12.");
        }
        this.month = month;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        if (year < 2000) {
            throw new IllegalArgumentException("Invalid year!");
        }
        this.year = year;
    }

    public int getElectricOld() {
        return electricOld;
    }

    public void setElectricOld(int electricOld) {
        this.electricOld = electricOld;
    }

    public int getElectricNew() {
        return electricNew;
    }

    public void setElectricNew(int electricNew) {
        if (electricNew < this.electricOld) {
            throw new IllegalArgumentException("New electricity index cannot be less than the old index!");
        }
        this.electricNew = electricNew;
    }

    public int getWaterOld() {
        return waterOld;
    }

    public void setWaterOld(int waterOld) {
        this.waterOld = waterOld;
    }

    public int getWaterNew() {
        return waterNew;
    }

    public void setWaterNew(int waterNew) {
        if (waterNew < this.waterOld) {
            throw new IllegalArgumentException("New water index cannot be less than the old index!");
        }
        this.waterNew = waterNew;
    }

    public double getElectricPrice() {
        return electricPrice;
    }

    public void setElectricPrice(double electricPrice) {
        if (electricPrice < 0) throw new IllegalArgumentException("Price cannot be negative!");
        this.electricPrice = electricPrice;
    }

    public double getWaterPrice() {
        return waterPrice;
    }

    public void setWaterPrice(double waterPrice) {
        if (waterPrice < 0) throw new IllegalArgumentException("Price cannot be negative!");
        this.waterPrice = waterPrice;
    }
}




