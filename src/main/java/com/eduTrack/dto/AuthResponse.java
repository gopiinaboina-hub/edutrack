package com.eduTrack.dto;

public class AuthResponse {
	
	private Long userId;
    private String userName;
    private String empId;
    private String name;
    private String surname;
    private String mobileNo;
    private String token;

    public AuthResponse(Long userId, String userName, String empId, String name, String surname, String mobileNo, String token) {
        this.userId = userId;
        this.userName = userName;
        this.empId = empId;
        this.name = name;
        this.surname = surname;
        this.mobileNo = mobileNo;
        this.token = token;
    }

    
    public AuthResponse(  String empId, String name, String token) {
      
        this.userName = userName;
        this.empId = empId;
        this.name = name;
     
        this.token = token;
    }
	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getEmpId() {
		return empId;
	}

	public void setEmpId(String empId) {
		this.empId = empId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getSurname() {
		return surname;
	}

	public void setSurname(String surname) {
		this.surname = surname;
	}

	public String getMobileNo() {
		return mobileNo;
	}

	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}

	public String getToken() {
		return token;
	}

	public void setToken(String token) {
		this.token = token;
	}
    

}
