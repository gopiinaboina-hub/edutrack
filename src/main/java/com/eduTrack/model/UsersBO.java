package com.eduTrack.model;

import java.util.Collection;
import java.util.Collections;
import java.util.Date;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;


@Entity
@Table(name = "t_user")
public class UsersBO implements UserDetails 	{
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "USER_ID")
    private Long userId;
 
    @Column(name = "SURNAME")
    private String surname;
 
    @Column(name = "NAME")
    private String name;
 
    @Column(name = "GENDER")
    private String gender;
 
    @Column(name = "DOB")
    private Date dob;
 
    @Column(name = "DOJ")
    private Date doj;
 
    @Column(name = "DOL")
    private Date dol;
 
    @Column(name = "EMP_ID")
    private String empId;
 
    @Column(name = "USER_NAME")
    private String userName;
 
    @Column(name = "PASS_WORD")
    private String password;
 
    @Column(name = "IP_ADDRESS")
    private String ipAddress;
 
    @Column(name = "LAST_LOGIN_TIME")
    private Date lastLoginTime;
 
    @Column(name = "MOBILENO")
    private String mobileNo;
 
    @Column(name = "STATUS")
    private String status;
 
   
 
    @Column(name = "DESIGNATION")
    private String designation;
 
 
    @Column(name = "CREATED_ON")
    private Date createdOn;
    
    
 
	public Long getUserId() {
		return userId;
	}
 
	public void setUserId(Long userId) {
		this.userId = userId;
	}
 
	public String getSurname() {
		return surname;
	}
 
	public void setSurname(String surname) {
		this.surname = surname;
	}
 
	public String getName() {
		return name;
	}
 
	public void setName(String name) {
		this.name = name;
	}
 
	public String getGender() {
		return gender;
	}
 
	public void setGender(String gender) {
		this.gender = gender;
	}
 
	public Date getDob() {
		return dob;
	}
 
	public void setDob(Date dob) {
		this.dob = dob;
	}
 
	public Date getDoj() {
		return doj;
	}
 
	public void setDoj(Date doj) {
		this.doj = doj;
	}
 
	public Date getDol() {
		return dol;
	}
 
	public void setDol(Date dol) {
		this.dol = dol;
	}
 
	public String getEmpId() {
		return empId;
	}
 
	public void setEmpId(String empId) {
		this.empId = empId;
	}
 
	public String getUserName() {
		return userName;
	}
 
	public void setUserName(String userName) {
		this.userName = userName;
	}
 
	
 
	public void setPassword(String password) {
		this.password = password;
	}
 
	public String getIpAddress() {
		return ipAddress;
	}
 
	public void setIpAddress(String ipAddress) {
		this.ipAddress = ipAddress;
	}
 
	public Date getLastLoginTime() {
		return lastLoginTime;
	}
 
	public void setLastLoginTime(Date lastLoginTime) {
		this.lastLoginTime = lastLoginTime;
	}
 
	public String getMobileNo() {
		return mobileNo;
	}
 
	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}
 
	public String getStatus() {
		return status;
	}
 
	public void setStatus(String status) {
		this.status = status;
	}
 
	public String getDesignation() {
		return designation;
	}
 
	public void setDesignation(String designation) {
		this.designation = designation;
	}
 

	public Date getCreatedOn() {
		return createdOn;
	}
 
	public void setCreatedOn(Date createdOn) {
		this.createdOn = createdOn;
	}

	  @Override
	    public Collection<? extends GrantedAuthority> getAuthorities() {
	        return Collections.emptyList(); // Add roles if needed
	    }

	    @Override
	    public String getUsername() {
	        return userName;
	    }

	    @Override
	    public String getPassword() {
	        return password;
	    }

	    @Override
	    public boolean isAccountNonExpired() {
	        return true;
	    }

	    @Override
	    public boolean isAccountNonLocked() {
	        return true;
	    }

	    @Override
	    public boolean isCredentialsNonExpired() {
	        return true;
	    }

	    @Override
	    public boolean isEnabled() {
	        return "ACTIVE".equalsIgnoreCase(status); // Only allow active users
	    }
 

}
