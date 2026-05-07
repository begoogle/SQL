package com.alex.doubjw;

public class user
{
    private int id;
    private int userid;
    private String email;
    private String token;
    private String authAt;

    public user(int id, String username, int userid, String email, String token, String authAt)
    {
        this.id = id;
        this.userid = userid;
        this.email = email;
        this.token = token;
        this.authAt = authAt;
    }

    public int getId()
    {
        return id;
    }

    public void setId(int id)
    {
        this.id = id;
    }

    public int getUserid()
    {
        return userid;
    }

    public void setUserid(int userid)
    {
        this.userid = userid;
    }

    public String getEmail()
    {
        return email;
    }

    public void setEmail(String email)
    {
        this.email = email;
    }

    public String getToken()
    {
        return token;
    }

    public void setToken(String token)
    {
        this.token = token;
    }

    public String getAuthAt()
    {
        return authAt;
    }

    public void setAuthAt(String authAt)
    {
        this.authAt = authAt;
    }
}
