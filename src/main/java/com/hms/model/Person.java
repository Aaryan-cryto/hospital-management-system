package com.hms.model;

/**
 * Abstract base class representing a person in the hospital system.
 *
 * OOP Concepts Demonstrated:
 * - ABSTRACTION: This is an abstract class that cannot be instantiated directly.
 *   It defines the common blueprint for Patient and Doctor.
 * - ENCAPSULATION: All fields are private with public getters/setters.
 * - POLYMORPHISM: The abstract method getRole() is overridden by subclasses.
 *
 * @author HMS Team
 */
public abstract class Person {

    // ─── Private Fields (Encapsulation) ────────────────────────────────
    private int id;
    private String name;
    private int age;
    private String phone;
    private String email;

    // ─── Constructors ──────────────────────────────────────────────────

    /**
     * Default no-argument constructor.
     */
    protected Person() {
    }

    /**
     * Parameterized constructor to initialize all fields.
     *
     * @param id    unique identifier
     * @param name  full name of the person
     * @param age   age in years
     * @param phone contact phone number
     * @param email email address
     */
    protected Person(int id, String name, int age, String phone, String email) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.phone = phone;
        this.email = email;
    }

    // ─── Abstract Method (Abstraction + Polymorphism) ──────────────────

    /**
     * Returns the role of this person (e.g., "Patient" or "Doctor").
     * Each subclass MUST provide its own implementation — this is polymorphism.
     *
     * @return role description string
     */
    public abstract String getRole();

    // ─── Getters and Setters (Encapsulation) ───────────────────────────

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    // ─── toString Override (Polymorphism) ───────────────────────────────

    /**
     * Provides a human-readable representation of the person.
     * Overrides Object.toString() — demonstrating polymorphism.
     */
    @Override
    public String toString() {
        return String.format("[%s] ID: %d | Name: %s | Age: %d | Phone: %s | Email: %s",
                getRole(), id, name, age, phone, email);
    }
}
