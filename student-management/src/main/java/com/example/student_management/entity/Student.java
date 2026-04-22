package com.example.student_management.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity; 
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "students")
public class Student {
    
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(length = 50)
    private String id;

    @NotBlank(message = "Họ tên không được để trống")
    @Size(min = 2, max = 50, message = "Tên phải từ 2-50 ký tự")
    @Column(columnDefinition = "NVARCHAR(255)")
    private String name;

    @NotNull(message = "Vui lòng nhập tuổi")
    @Min(value = 18, message = "Tuổi tối thiểu là 18")
    private Integer age;

    @NotBlank(message = "Email không được để trống")
    @Email(message = "Email không đúng định dạng")
    @Column(length = 255)
    private String email;

    @Pattern(regexp = "0[0-9]{9}", message = "Số điện thoại phải có 10 số và bắt đầu bằng số 0")
    @Column(name = "phone_number", length = 255)
    private String phoneNumber;

    @NotBlank(message = "Địa chỉ không được để trống")
    @Column(columnDefinition = "NVARCHAR(500)")
    private String address;

    @NotBlank(message = "CCCD không được để trống")
    @Pattern(regexp = "[0-9]{12}", message = "CCCD phải đúng 12 chữ số")
    @Column(length = 255)
    private String cccd;

    @NotBlank(message = "Vui lòng chọn ngành học")
    @Column(columnDefinition = "NVARCHAR(100)")
    private String major;

    // Constructor mặc định
    public Student() {}

    // --- Hệ thống Getter và Setter hoàn chỉnh ---

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getCccd() {
        return cccd;
    }

    public void setCccd(String cccd) {
        this.cccd = cccd;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }
}