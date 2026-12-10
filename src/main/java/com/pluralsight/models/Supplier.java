package com.pluralsight.models;

public class Supplier {
    private int supplierID;
    private String companyName;
    private String contactName;
    private String country;

    public Supplier(int supplierID, String companyName, String contactName, String country) {
        this.supplierID = supplierID;
        this.companyName = companyName;
        this.contactName = contactName;
        this.country = country;
    }

    public int getSupplierID() {
        return supplierID;
    }

    public String getCompanyName() {
        return companyName;
    }

    public String getContactName() {
        return contactName;
    }

    public String getCountry() {
        return country;
    }
}
