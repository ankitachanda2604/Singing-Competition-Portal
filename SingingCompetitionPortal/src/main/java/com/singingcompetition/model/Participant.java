package com.singingcompetition.model;

import java.io.Serializable;

/**
 * Model class representing a participant in the Singing Competition.
 * Demonstrates standard Java Bean design pattern with private attributes,
 * constructors, and getter/setter methods.
 */
public class Participant implements Serializable {
    private static final long serialVersionUID = 1L;

    // Unique Registration Identifier (e.g., SC001, SC002)
    private String registrationId;

    // Personal Details
    private String name;
    private int age;
    private String gender;
    private String email;
    private String phone;
    private String address;

    // Competition Performance Details
    private String category;   // Solo, Duet, Classical, Western, Folk
    private String experience; // Beginner, Intermediate, Advanced
    private String language;   // Preferred language for performance
    private String songType;   // Classical, Bollywood, Pop, Rock, Folk, Ghazal, etc.
    private String registrationTime;

    // Default Constructor
    public Participant() {
    }

    // Parameterized Constructor
    public Participant(String registrationId, String name, int age, String gender, 
                       String email, String phone, String address, String category, 
                       String experience, String language, String songType, String registrationTime) {
        this.registrationId = registrationId;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.email = email;
        this.phone = phone;
        this.address = address;
        this.category = category;
        this.experience = experience;
        this.language = language;
        this.songType = songType;
        this.registrationTime = registrationTime;
    }

    // Getters and Setters
    public String getRegistrationId() {
        return registrationId;
    }

    public void setRegistrationId(String registrationId) {
        this.registrationId = registrationId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getExperience() {
        return experience;
    }

    public void setExperience(String experience) {
        this.experience = experience;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public String getSongType() {
        return songType;
    }

    public void setSongType(String songType) {
        this.songType = songType;
    }

    public String getRegistrationTime() {
        return registrationTime;
    }

    public void setRegistrationTime(String registrationTime) {
        this.registrationTime = registrationTime;
    }

    @Override
    public String toString() {
        return "Participant [" + registrationId + " - " + name + ", Category: " + category + "]";
    }
}
