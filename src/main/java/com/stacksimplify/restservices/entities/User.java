package com.stacksimplify.restservices.entities;

import java.util.List;

import org.springframework.hateoas.RepresentationModel;

import com.fasterxml.jackson.annotation.JsonFilter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonView;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

//Entity 
@Entity
// "USER" is a reserved SQL keyword in H2 and many production databases.
@Table(name = "users")
//@JsonIgnoreProperties({"firstName","lastName"})  -- Static Filtering

//@JsonFilter(value = "userFilter")  - MappingJackson Vlue Dynamic Filtering
@Schema(description = "Model used to create or represent a user")
public class User extends RepresentationModel<User> {

	@Id
	@GeneratedValue
	@JsonView(Views.External.class)
	@Schema(description = "Unique identifier of the user", example = "101", accessMode = Schema.AccessMode.READ_ONLY)
	private Long id;

	@NotEmpty(message = "Username is mandatory field")
	@Column(name = "USER_NAME", length = 50, nullable = false, unique = true)
	@JsonView(Views.External.class)
	@Schema(description = "Username of the user", example = "kreddy", requiredMode = Schema.RequiredMode.REQUIRED)
	private String userName;

	@Size(min = 2, message = " FirstName should have atleast 2 characters")
	@JsonView(Views.External.class)
	@Column(name = "FIRST_NAME", length = 50, nullable = false)
	@Schema(description = "First name of the user", example = "Kalyan", minLength = 2)
	private String firstName;

	@Column(name = "LAST_NAME", length = 50, nullable = false)
	@JsonView(Views.External.class)
	@Schema(description = "Last name of the user", example = "Reddy")
	private String lastName;

	@Column(name = "EMAIL", length = 50, nullable = false)
	@Schema(description = "Email address of the user", example = "kreddy@example.com")
	private String email;

	@Column(name = "ROLE", length = 50, nullable = false)
	@JsonView(Views.Internal.class)
	@Schema(description = "Role assigned to the user", example = "admin")
	private String role;
	@Column(name = "SSN", length = 50, nullable = false, unique = true)
     //@JsonIgnore
	@JsonView(Views.Internal.class)
	@Schema(description = "Social Security Number of the user", example = "SSN1010", requiredMode = Schema.RequiredMode.REQUIRED)
	private String ssn;
	
	@Column(name = "Address", length = 50)
	@Schema(description = "Address of the user", example = "Hyderabad")
	private String address;

	@OneToMany(mappedBy = "user")
	@JsonView(Views.Internal.class)
	@Schema(description = "Orders placed by the user", accessMode = Schema.AccessMode.READ_ONLY)
	private List<Order> orders;

	// Constructor with no fields
	public User() {
		super();
	}

	// Constructor with fields
	

	// Getter and Setters

	public Long getId() {
		return id;
	}

	public User(Long id, @NotEmpty(message = "Username is mandatory field") String userName,
			@Size(min = 2, message = " FirstName should have atleast 2 characters") String firstName, String lastName,
			String email, String role, String ssn, String address, List<Order> orders) {
		super();
		this.id = id;
		this.userName = userName;
		this.firstName = firstName;
		this.lastName = lastName;
		this.email = email;
		this.role = role;
		this.ssn = ssn;
		this.address = address;
		this.orders = orders;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public String getSsn() {
		return ssn;
	}

	public void setSsn(String ssn) {
		this.ssn = ssn;
	}

	public List<Order> getOrders() {
		return orders;
	}

	public void setOrders(List<Order> orders) {
		this.orders = orders;
	}
	
	

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	@Override
	public String toString() {
		return "User [id=" + id + ", userName=" + userName + ", firstName=" + firstName + ", lastName=" + lastName
				+ ", email=" + email + ", role=" + role + ", ssn=" + ssn + ", address=" + address + ", orders=" + orders
				+ "]";
	}

}
