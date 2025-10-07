package com.example.user;

import jakarta.persistence.*;

@Entity
@Table(name="customers")
public class UserRecord
{
    @Id
    @Column(nullable=false)
    private String customerID;

    @Column(nullable=true)
    private Integer tenure;

    @Column(name="InternetService",nullable=true)
    private String internetService;

    @Column(name="Contract",nullable=true)
    private String contract;

    @Column(name="PaperlessBilling",nullable=true)
    private Float paperlessBilling;
    
    @Column(name="PaymentMethod",nullable=true)
    private String paymentMethod;

    @Column(name="MonthlyCharges",nullable=true)
    private Float monthlyCharges;

    @Column(name="Churn",nullable=true)
    private Integer churn;

    public String getCustomerID() {
    return customerID;
    }

    public void setCustomerID(String customerID) {
        this.customerID = customerID;
    }

    // Getter and Setter for tenure
    public Integer getTenure() {
        return tenure;
    }

    public void setTenure(Integer tenure) {
        this.tenure = tenure;
    }

    // Getter and Setter for InternetService
    public String getInternetService() {
        return internetService;
    }

    public void setInternetService(String internetService) {
        this.internetService = internetService;
    }

    // Getter and Setter for Contract
    public String getContract() {
        return contract;
    }

    public void setContract(String contract) {
        this.contract = contract;
    }

    // Getter and Setter for paperlessBilling
    public Float getPaperlessBilling() {
        return paperlessBilling;
    }

    public void setPaperlessBilling(Float paperlessBilling) {
        this.paperlessBilling = paperlessBilling;
    }

    // Getter and Setter for PaymentMethod
    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    // Getter and Setter for MonthlyCharges
    public Float getMonthlyCharges() {
        return monthlyCharges;
    }

    public void setMonthlyCharges(Float monthlyCharges) {
        this.monthlyCharges = monthlyCharges;
    }

    // Getter and Setter for Churn
    public Integer getChurn() {
        return churn;
    }

    public void setChurn(Integer churn) {
        this.churn = churn;
    }
}