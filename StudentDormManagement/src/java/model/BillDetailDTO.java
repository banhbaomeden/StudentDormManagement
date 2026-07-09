package model;

public class BillDetailDTO {
    private int billId;
    private int month;
    private int year;
    private double roomFee;
    private double electricFee;
    private double waterFee;
    private double internetFee;
    private double serviceFee;
    private double total;
    private String status;
    private String roomCode;
    private String studentName;

    public BillDetailDTO() {}

    public BillDetailDTO(int billId, int month, int year, double roomFee, double electricFee, double waterFee, double internetFee, double serviceFee, double total, String status, String roomCode, String studentName) {
        this.billId = billId;
        this.month = month;
        this.year = year;
        this.roomFee = roomFee;
        this.electricFee = electricFee;
        this.waterFee = waterFee;
        this.internetFee = internetFee;
        this.serviceFee = serviceFee;
        this.total = total;
        this.status = status;
        this.roomCode = roomCode;
        this.studentName = studentName;
    }

    public int getBillId() {
        return billId;
    }

    public void setBillId(int billId) {
        this.billId = billId;
    }

    public int getMonth() {
        return month;
    }

    public void setMonth(int month) {
        this.month = month;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public double getRoomFee() {
        return roomFee;
    }

    public void setRoomFee(double roomFee) {
        this.roomFee = roomFee;
    }

    public double getElectricFee() {
        return electricFee;
    }

    public void setElectricFee(double electricFee) {
        this.electricFee = electricFee;
    }

    public double getWaterFee() {
        return waterFee;
    }

    public void setWaterFee(double waterFee) {
        this.waterFee = waterFee;
    }

    public double getInternetFee() {
        return internetFee;
    }

    public void setInternetFee(double internetFee) {
        this.internetFee = internetFee;
    }

    public double getServiceFee() {
        return serviceFee;
    }

    public void setServiceFee(double serviceFee) {
        this.serviceFee = serviceFee;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getRoomCode() {
        return roomCode;
    }

    public void setRoomCode(String roomCode) {
        this.roomCode = roomCode;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }
}