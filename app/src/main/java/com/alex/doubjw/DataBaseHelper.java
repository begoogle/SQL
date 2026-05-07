package com.alex.doubjw;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.annotation.Nullable;

public abstract class DataBaseHelper extends SQLiteOpenHelper
{
    private static final String DATABASE_NAME = "shop.db";
    private static final int DATABASE_VERSION = 1;

    public static final String TABLE_AUTH = "user";
    public static final String AUTH_ID = "id";
    public static final String AUTH_USERNAME = "username";
    public static final String AUTH_USERID = "userid";
    public static final String AUTH_EMAIL = "email";
    public static final String AUTH_TOKEN = "token";
    public static final String AUTH_AT = "authAt";

    public static final String TABLE_CARD = "cardItem";
    public static final String CARD_ID = "id";
    public static final String CARD_PRODUCTID = "productid";
    public static final String CARD_QUANTITY = "quantity";

    public static final String TABLE_ORDER = "order";
    public static final String ORDER_ID = "id";
    public static final String ORDER_NUMBER = "orderNumber";
    public static final String ORDER_DELIVERY_ADDRESS = "deliveryAddress";
    public static final String ORDER_TOTAL_AMOUNT = "totalAmount";
    public static final String ORDER_CURRENT_STATUS = "currentStatus";
    public static final String ORDER_CREATED_AT = "createdAt";

    public static final String TABLE_ADDRESS = "address";
    public static final String ADDRESS_ID = "id";
    public static final String ADDRESS_DELIVERY = "deliveryAddress";

    public DataBaseHelper(@Nullable Context context)
    {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db)
    {
        String createAuthTable = "CREATE TABLE " + TABLE_AUTH + " (" + AUTH_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + AUTH_USERNAME + " TEXT, "
                + AUTH_USERID + " INTEGER, "
                + AUTH_EMAIL + " TEXT, "
                + AUTH_TOKEN + " TEXT, "
                + AUTH_AT + " TEXT" + ");";

        String createCartTable = "CREATE TABLE " + TABLE_CARD + " (" + CARD_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + CARD_PRODUCTID + " INTEGER, "
                + CARD_QUANTITY + " INTEGER" + ");";

        String createOrderTable = "CREATE TABLE " + TABLE_ORDER + " (" + ORDER_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + ORDER_NUMBER + " TEXT, "
                + ORDER_DELIVERY_ADDRESS + " TEXT, "
                + ORDER_TOTAL_AMOUNT + " REAL, "
                + ORDER_CURRENT_STATUS + " TEXT, "
                + ORDER_CREATED_AT + " TEXT" + ");";

        String createAddressTable = "CREATE TABLE " + TABLE_ADDRESS + " (" + ADDRESS_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + ADDRESS_DELIVERY + " TEXT" + ");";

        db.execSQL(createAuthTable);
        db.execSQL(createCartTable);
        db.execSQL(createOrderTable);
        db.execSQL(createAddressTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion)
    {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_AUTH);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CARD);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ORDER);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ADDRESS);

        onCreate(db);
    }
}
