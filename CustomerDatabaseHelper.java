package com.example.noree.helloworld;

import android.content.ContentValues;
import android.database.Cursor; // Import statement added
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class CustomerDatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "customers.db";
    private static final int DATABASE_VERSION = 2;
    private static final String TABLE_NAME = "customers";
    private static final String COLUMN_ID = "id";
    private static final String COLUMN_NAME = "name";
    private static final String COLUMN_BOOKS_PURCHASED = "books_purchased";
    private static final String COLUMN_AMOUNT_SPENT = "amount_spent";

    public CustomerDatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTableQuery = "CREATE TABLE Customers (" +
                "name TEXT PRIMARY KEY, " +
                "password TEXT, " +
                "booksPurchased INTEGER DEFAULT 0, " +  // Add this line
                "totalAmountSpent REAL DEFAULT 0.0)";     // Add this line
        db.execSQL(createTableQuery);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Handle database upgrades if needed
    }

    public long insertCustomer(String name) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_NAME, name);
        return db.insert(TABLE_NAME, null, values);
    }

    public Cursor getAllCustomers() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_NAME, null);
    }

    public Cursor getCustomer(int id) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_NAME + " WHERE " + COLUMN_ID + " = ?", new String[]{String.valueOf(id)});
    }
    public boolean checkCustomerExists(String name) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_NAME + " WHERE " + COLUMN_NAME + " = ?", new String[]{name});
        boolean exists = cursor.getCount() > 0;
        cursor.close();
        return exists;
    }
    public void updateCustomerBooksPurchased(String customerName) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.execSQL("UPDATE " + TABLE_NAME + " SET " + COLUMN_BOOKS_PURCHASED + " = " + COLUMN_BOOKS_PURCHASED + " + 1 WHERE " + COLUMN_NAME + " = ?", new String[]{customerName});
    }
    public void updateCustomerPurchase(String customerName, double price) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("booksPurchased", getBooksPurchased(customerName) + 1); // Increment booksPurchased
        values.put("totalAmountSpent", getTotalAmountSpent(customerName) + price); // Add price to totalAmountSpent
        db.update("Customers", values, "name = ?", new String[]{customerName});
    }
    public int getBooksPurchased(String customerName) {
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "SELECT booksPurchased FROM Customers WHERE name = ?";
        Cursor cursor = db.rawQuery(query, new String[]{customerName});

        int booksPurchased = 0;
        if (cursor.moveToFirst()) {
            booksPurchased = cursor.getInt(cursor.getColumnIndexOrThrow("booksPurchased"));
        }
        cursor.close();
        return booksPurchased;
    }
    public double getTotalAmountSpent(String customerName) {
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "SELECT totalAmountSpent FROM Customers WHERE name = ?";
        Cursor cursor = db.rawQuery(query, new String[]{customerName});

        double totalAmountSpent = 0.0;
        if (cursor.moveToFirst()) {
            totalAmountSpent = cursor.getDouble(cursor.getColumnIndexOrThrow("totalAmountSpent"));
        }
        cursor.close();
        return totalAmountSpent;
    }
}