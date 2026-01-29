package com.codegnan.entity;

public class Player {
	private int id;
	private String name;
	private int age;
	private String sport;
	private double salary;

	public Player() {}

	public Player(int id, String name, String sport, double salary, int age) {
		this.id = id;
		this.name = name;
		this.age = age;
		this.sport = sport;
		this.salary = salary;
	}

	public int getId() { return id; }
	public void setId(int id) { this.id = id; }

	public String getName() { return name; }
	public void setName(String name) { this.name = name; }

	public int getAge() { return age; }
	public void setAge(int age) { this.age = age; }

	public String getSport() { return sport; }
	public void setSport(String sport) { this.sport = sport; }

	public double getSalary() { return salary; }
	public void setSalary(double salary) { this.salary = salary; }

	@Override
	public String toString() {
		return id + " | " + name + " | " + age + " | " + sport + " | " + salary;
	}
}
