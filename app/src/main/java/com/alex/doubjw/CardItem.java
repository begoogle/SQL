package com.alex.doubjw;

public class CardItem
{
    private int id;
    private int productid;
    private Integer quantity;

    public CardItem(int id, int productid, Integer quantity)
    {
        this.id = id;
        this.productid = productid;
        this.quantity = quantity;
    }

    public int getId()
    {
        return id;
    }

    public void setId(int id)
    {
        this.id = id;
    }

    public int getProductid()
    {
        return productid;
    }

    public void setProductid(int productid)
    {
        this.productid = productid;
    }

    public Integer getQuantity()
    {
        return quantity;
    }

    public void setQuantity(Integer quantity)
    {
        this.quantity = quantity;
    }
}
