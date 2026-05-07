package com.alex.doubjw;

public class Order
{
    private int id;
    private String orderNumber;
    private String deliveryAddress;
    private int totalAmount;
    private String currentStatus;
    private String createdAt;

    public Order(int id, String orderNumber, String deliveryAddress, int totalAmount, String currentStatus, String createdAt)
    {
        this.id = id;
        this.orderNumber = orderNumber;
        this.deliveryAddress = deliveryAddress;
        this.totalAmount = totalAmount;
        this.currentStatus = currentStatus;
        this.createdAt = createdAt;
    }

    public int getId()
    {
        return id;
    }

    public void setId(int id)
    {
        this.id = id;
    }

    public String getOrderNumber()
    {
        return orderNumber;
    }

    public void setOrderNumber(String orderNumber)
    {
        this.orderNumber = orderNumber;
    }

    public String getDeliveryAddress()
    {
        return deliveryAddress;
    }

    public void setDeliveryAddress(String deliveryAddress)
    {
        this.deliveryAddress = deliveryAddress;
    }

    public int getTotalAmount()
    {
        return totalAmount;
    }

    public void setTotalAmount(int totalAmount)
    {
        this.totalAmount = totalAmount;
    }

    public String getCurrentStatus()
    {
        return currentStatus;
    }

    public void setCurrentStatus(String currentStatus)
    {
        this.currentStatus = currentStatus;
    }

    public String getCreatedAt()
    {
        return createdAt;
    }

    public void setCreatedAt(String createdAt)
    {
        this.createdAt = createdAt;
    }
}
