package homework.employee.model;

public enum Department {
    ENGINEERING("Software_Development"),

    HR("Human_Resources"),

    SALES("Sales_Department"),

    MARKETING("Marketing_Department"),

    FINANCE("Finance_Department"),

    SUPPORT("Customer_Support");

    private String dep;

    Department(String dep) {
        this.dep = dep;
    }

    public String getDep() {
        return dep;
    }
}

