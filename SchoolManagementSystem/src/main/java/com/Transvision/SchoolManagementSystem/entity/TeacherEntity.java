package com.Transvision.SchoolManagementSystem.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name="Teacher")
@Data  // reduce the getter setter boiler plate code
public class TeacherEntity {
    // @GeneratedValue(strategy = GenerationType.IDENTITY) //the database will generate the primary key value (auto-increment). With IDENTITY the DB handles key generation when inserting rows.
    // private Long id;
    @Id
    private Integer tid;
    private String name;
    private String dob;
    private String gender;
    private String email;
    private String phone;
    private String place;

    // public Integer getTid() {
    //     return tid;
    // }
    // public void setTid(Integer tid) {
    //     this.tid = tid;
    // }
    // public String getName() {
    //     return name;
    // }
    // public void setName(String name) {
    //     this.name = name;
    // }
    // public String getDob() {
    //     return dob;
    // }
    // public void setDob(String dob) {
    //     this.dob = dob;
    // }
    // public String getGender() {
    //     return gender;
    // }
    // public void setGender(String gender) {
    //     this.gender = gender;
    // }
    // public String getEmail() {
    //     return email;
    // }
    // public void setEmail(String email) {
    //     this.email = email;
    // }
    // public Integer getPhone() {
    //     return phone;
    // }
    // public void setPhone(Integer phone) {
    //     this.phone = phone;
    // }
    // public String getPlace() {
    //     return place;
    // }
    // public void setPlace(String place) {
    //     this.place = place;
    // }
    
}
