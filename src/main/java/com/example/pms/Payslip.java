package com.example.pms;

public class Payslip {
    private int payrollId;       // for admin view
    private int employeeId;      // for both
    private String name;         // for employee view
    private double salary;       // basic salary
    private double deduction;    // deductions
    private double netSalary;    // net salary
    private int overtimeHours;   // for employee view
    private String date;         // month or date

    // Constructor for admin view (no overtime, no name)
    public Payslip(int payrollId, int employeeId, double salary,
                   double deduction, double netSalary, String date) {
        this.payrollId = payrollId;
        this.employeeId = employeeId;
        this.salary = salary;
        this.deduction = deduction;
        this.netSalary = netSalary;
        this.date = date;
    }

    // Constructor for employee view (with name and overtime)
    public Payslip(int employeeId, String name, double salary,
                   double deduction, double netSalary, int overtimeHours) {
        this.employeeId = employeeId;
        this.name = name;
        this.salary = salary;
        this.deduction = deduction;
        this.netSalary = netSalary;
        this.overtimeHours = overtimeHours;
    }

    // Getters
    public int getPayrollId() { return payrollId; }
    public int getEmployeeId() { return employeeId; }
    public String getName() { return name; }
    public double getSalary() { return salary; }
    public double getDeduction() { return deduction; }
    public double getNetSalary() { return netSalary; }
    public int getOvertimeHours() { return overtimeHours; }
    public String getDate() { return date; }
}


/*package com.example.pms;

import javafx.beans.property.*;

public class Payslip {

    private final IntegerProperty payrollId;
    private final IntegerProperty employeeId;
    private final DoubleProperty salary;
    //private final DoubleProperty allowance;
    private final DoubleProperty deduction;
    private final DoubleProperty netSalary;
    private final StringProperty date;

    public Payslip(int payrollId, int employeeId, double salary, double deduction, double netSalary, String date) {

        this.payrollId = new SimpleIntegerProperty(payrollId);
        this.employeeId = new SimpleIntegerProperty(employeeId);
        this.salary = new SimpleDoubleProperty(salary);
        this.deduction = new SimpleDoubleProperty(deduction);
        this.netSalary = new SimpleDoubleProperty(netSalary);
        this.date = new SimpleStringProperty(date);
    }

    public int getPayrollId() { return payrollId.get(); }
    public int getEmployeeId() { return employeeId.get(); }
    public double getSalary() { return salary.get(); }
    //public double getAllowance() { return allowance.get(); }
    public double getDeduction() { return deduction.get(); }
    public double getNetSalary() { return netSalary.get(); }
    public String getDate() { return date.get(); }
}*/