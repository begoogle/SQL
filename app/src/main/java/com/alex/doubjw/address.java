package com.alex.doubjw;

public class address
{
    private int id;
    private String deliveryAddress;

    public address(int id, String deliveryAddress)
    {
        this.id = id;
        this.deliveryAddress = deliveryAddress;
    }

    public int getId()
    {
        return id;
    }

    public void setId(int id)
    {
        this.id = id;
    }

    public String getDeliveryAddress()
    {
        return deliveryAddress;
    }

    public void setDeliveryAddress(String deliveryAddress)
    {
        this.deliveryAddress = deliveryAddress;
    }
}
