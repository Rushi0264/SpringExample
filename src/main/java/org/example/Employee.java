package org.example;

public class Employee {
    private String empName;
    private String empType;
    private int empId;
    private long phone;

    public String getEmpName() {
        return empName;
    }

    public void setEmpName(String empName) {
        this.empName = empName;
    }

    public String getEmpType() {
        return empType;
    }

    public void setEmpType(String empType) {
        this.empType = empType;
    }

    public int getEmpId() {
        return empId;
    }

    public void setEmpId(int empId) {
        this.empId = empId;
    }

    public long getPhone() {
        return phone;
    }

    public void setPhone(long phone) {
        this.phone = phone;
    }

    public void display(){
        System.out.println("Employee Name : "+empName);
        System.out.println("Employee Type : "+empType);
        System.out.println("Employee Id : "+empId);
        System.out.println("Employee Phone : "+phone);
    }
}
