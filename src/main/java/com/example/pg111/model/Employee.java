package com.example.pg111.model;

import jakarta.persistence.*;
import jakarta.validation.constraints .Pattern;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.DecimalMin;
import java.time.LocalDate;

@Entity
@Table(name = "employees")
public class Employee {

	@Id
	@Column(name = "employee_id", length = 36)
	private String id;

	@Column(name = "first_name", nullable = false)
	private String firstName;

	@Column(name = "last_name", nullable = false)
	private String lastName;

	@Column(name = "email", nullable = false, unique = true)
	private String email;

	@Column(name = "phone")
	@Pattern(regexp = "^\\d{10}$|^$", message = "Phone must be exactly 10 digits")
	private String phone;

	@Column(name = "date_of_birth")
	private String dateOfBirth;

	@Column(name = "gender")
	private String gender;

	@Column(name = "address")
	private String address;

	@Column(name = "position")
	private String position;

	@Column(name = "department")
	private String department;

	@Column(name = "start_date")
	private LocalDate startDate;

	@Column(name = "employment_type")
	private String employmentType;

	@Column(name = "basic_salary")
	private String basicSalary;

	@Column(name = "contract_end_date")
	private String contractEndDate;

	@Column(name = "contact_name")
	private String contactName;

	@Column(name = "contact_phone")
	@Pattern(regexp = "^\\d{10}$|^$", message = "Contact phone must be exactly 10 digits")
	private String contactPhone;

	@Column(name = "relationship")
	private String relationship;

	// Constructors
	public Employee() {}

	public Employee(String id, String firstName, String lastName, String email) {
		this.id = id;
		this.firstName = firstName;
		this.lastName = lastName;
		this.email = email;
	}

	// Getters and Setters
	public String getId() { return id; }
	public void setId(String id) { this.id = id; }
	public String getFirstName() { return firstName; }
	public void setFirstName(String firstName) { this.firstName = firstName; }
	public String getLastName() { return lastName; }
	public void setLastName(String lastName) { this.lastName = lastName; }
	public String getEmail() { return email; }
	public void setEmail(String email) { this.email = email; }
	public String getPhone() { return phone; }
	public void setPhone(String phone) { this.phone = phone; }
	public String getDateOfBirth() { return dateOfBirth; }
	public void setDateOfBirth(String dateOfBirth) { this.dateOfBirth = dateOfBirth; }
	public String getGender() { return gender; }
	public void setGender(String gender) { this.gender = gender; }
	public String getAddress() { return address; }
	public void setAddress(String address) { this.address = address; }
	public String getPosition() { return position; }
	public void setPosition(String position) { this.position = position; }
	public String getDepartment() { return department; }
	public void setDepartment(String department) { this.department = department; }
	public LocalDate getStartDate() { return startDate; }
	public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
	public String getEmploymentType() { return employmentType; }
	public void setEmploymentType(String employmentType) { this.employmentType = employmentType; }
	public String getBasicSalary() { return basicSalary; }
	public void setBasicSalary(String basicSalary) { this.basicSalary = basicSalary; }
	public String getContractEndDate() { return contractEndDate; }
	public void setContractEndDate(String contractEndDate) { this.contractEndDate = contractEndDate; }
	public String getContactName() { return contactName; }
	public void setContactName(String contactName) { this.contactName = contactName; }
	public String getContactPhone() { return contactPhone; }
	public void setContactPhone(String contactPhone) { this.contactPhone = contactPhone; }
	public String getRelationship() { return relationship; }
	public void setRelationship(String relationship) { this.relationship = relationship; }
}
