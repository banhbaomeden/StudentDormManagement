package model;

import java.sql.Date;

public class Student {
    private int student_id;
    private int user_id;
    private String full_name;
    private String gender;
    private Date dob;
    private String cccd;
    private String school;
    private String phone;
    private String email;
    private String address;
    private String avatar;
    private String status;

    public Student(int student_id, int user_id, String full_name, String gender, Date dob, String cccd, String school, String phone, String email, String address, String avatar, String status) {
        this.setStudent_id(student_id);
        this.setUser_id(user_id);
        this.setFull_name(full_name);
        this.setGender(gender);
        this.setDob(dob);
        this.setCccd(cccd);
        this.setSchool(school);
        this.setPhone(phone);
        this.setEmail(email);
        this.setAddress(address);
        this.setAvatar(avatar);
        this.setStatus(status);
    }

    // 1. student_id
    public int getStudent_id() {
        return student_id;
    }

    public void setStudent_id(int student_id) {
        if (student_id < 0) {
            throw new IllegalArgumentException("Student ID must be a negative number");
        }
        this.student_id = student_id;
    }

    // 2. user_id
    public int getUser_id() {
        return user_id;
    }

    public void setUser_id(int user_id) {
        if (user_id < 0) {
            throw new IllegalArgumentException("User ID must be a negative number!");
        }
        this.user_id = user_id;
    }

    // 3. full_name
    public String getFull_name() {
        return full_name;
    }

    public void setFull_name(String full_name) {
        if (full_name == null || full_name.trim().isEmpty()) {
            throw new IllegalArgumentException("Full name cant be Empty!");
        }
        this.full_name = full_name.trim();
    }

    // 4. gender
    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        if (gender == null || gender.trim().isEmpty()) {
            throw new IllegalArgumentException("Gender cant be empty");
        }
//        if(!gender.equalsIgnoreCase("male") && !gender.equalsIgnoreCase("female")){
//            throw new IllegalArgumentException("Gender must be Male or Female.");
//        }
        this.gender = gender.trim();
    }

    // 5. dob (Date of Birth)
    public Date getDob() {
        return dob;
    }

    public void setDob(Date dob) {
        if (dob == null) {
            throw new IllegalArgumentException("Birth date cant be Empty!");
        }
        if (dob.after(new java.util.Date())) {
            throw new IllegalArgumentException("Birth date must not be later than the current date!");
        }
        this.dob = dob;
    }

    // 6. cccd
    public String getCccd() {
        return cccd;
    }

    public void setCccd(String cccd) {
        if (cccd == null || !cccd.trim().matches("\\d{12}")) {
            throw new IllegalArgumentException("CCCD must include 12 number!");
        }
        this.cccd = cccd.trim();
    }

    // 7. school
    public String getSchool() {
        return school;
    }

    public void setSchool(String school) {
        if (school == null || school.trim().isEmpty()) {
            throw new IllegalArgumentException("School cant be Empty!");
        } else {
            this.school = school.trim();
        }
    }

    // 8. phone
    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        if (phone == null || !phone.trim().matches("0\\d{9}")) {
            throw new IllegalArgumentException("Invalid phone number(must begin with 0)!");
        }
        this.phone = phone.trim();
    }

    // 9. email
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        String emailRegex = "^[a-zA-Z0-9_.-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";
        if (email == null || !email.trim().matches(emailRegex)) {
            throw new IllegalArgumentException("Invalid Email Format");
        }
        this.email = email.trim().toLowerCase();
    }

    // 10. address
    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        if (address == null || address.trim().isEmpty()) {
            throw new IllegalArgumentException("Address cant be Empty!");
        }
        this.address = address.trim();
    }

    // 11. avatar
    public String getAvatar() {
        return avatar;
    }

    public void setAvatar(String avatar) {
        if (avatar == null || avatar.trim().isEmpty()) {
            this.avatar = "default-avatar.png"; // Default Avatar
        } else {
            this.avatar = avatar.trim();
        }
    }

    // 12. status
    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        if (status != null && (status.equalsIgnoreCase("ACTIVE") || status.equalsIgnoreCase("INACTIVE"))) {
            this.status = status.toUpperCase();
        } else {
            throw new IllegalArgumentException("Status is only allowed to be ACTIVE or INACTIVE");
        }
    }
}
