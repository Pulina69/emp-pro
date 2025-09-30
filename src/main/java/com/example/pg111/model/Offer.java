package com.example.pg111.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import com.fasterxml.jackson.annotation.JsonFormat;

@Entity
@Table(name = "offers")
public class Offer {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "offer_id")
	private Integer id;

	@ManyToOne
	@JoinColumn(name = "application_id")
	private Application application;

	@Column(name = "offer_date")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
	private LocalDate offerDate;

	@Column(name = "status")
	private String status; // Accepted, Rejected, Pending

	@Column(name = "salary_offered")
	private Double salaryOffered;

	@Column(name = "start_date")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
	private LocalDate startDate;

	public Offer() {}

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }
	public Application getApplication() { return application; }
	public void setApplication(Application application) { this.application = application; }
	public LocalDate getOfferDate() { return offerDate; }
	public void setOfferDate(LocalDate offerDate) { this.offerDate = offerDate; }
	public String getStatus() { return status; }
	public void setStatus(String status) { this.status = status; }
	public Double getSalaryOffered() { return salaryOffered; }
	public void setSalaryOffered(Double salaryOffered) { this.salaryOffered = salaryOffered; }
	public LocalDate getStartDate() { return startDate; }
	public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
}
