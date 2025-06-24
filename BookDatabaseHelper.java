package com.example.noree.helloworld;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class BookDatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "books.db";
    private static final int DATABASE_VERSION = 2;
    private static final String TABLE_NAME = "books";
    private static final String COLUMN_ISBN = "isbn";
    private static final String COLUMN_TITLE = "title";
    private static final String COLUMN_PRICE = "price";


    public BookDatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTableQuery = "CREATE TABLE " + TABLE_NAME + " (" +
                COLUMN_ISBN + " TEXT PRIMARY KEY, " +
                COLUMN_TITLE + " TEXT, " +
                COLUMN_PRICE + " REAL)";
        db.execSQL(createTableQuery);

        String createPurchasesTable = "CREATE TABLE Purchases (" +
                "isbn TEXT NOT NULL," +
                "customerName TEXT NOT NULL," +
                "title TEXT," +
                "price REAL," +
                "PRIMARY KEY (isbn, customerName)," +
                "FOREIGN KEY (isbn) REFERENCES " + TABLE_NAME + "(" + COLUMN_ISBN + ")," +
                "FOREIGN KEY (customerName) REFERENCES Customers(name)" +
                ")";
        db.execSQL(createPurchasesTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        db.execSQL("DROP TABLE IF EXISTS Purchases");
        onCreate(db);
    }

    public long insertBook(String isbn, String title, double price) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_ISBN, isbn);
        values.put(COLUMN_TITLE, title);
        values.put(COLUMN_PRICE, price);
        return db.insert(TABLE_NAME, null, values);
    }

    public Cursor getAllBooks() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_NAME, null);
    }

    public Cursor getBook(String isbn) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_NAME + " WHERE " + COLUMN_ISBN + " = ?", new String[]{isbn});
    }

    public Cursor getBooksByPriceRange(String priceRange) {
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "SELECT * FROM " + TABLE_NAME;
        switch (priceRange) {
            case "[$0 .. $10]":
                query += " WHERE " + COLUMN_PRICE + " BETWEEN 0 AND 10";
                break;
            case "($10 .. $20]":
                query += " WHERE " + COLUMN_PRICE + " > 10 AND " + COLUMN_PRICE + " <= 20";
                break;
            case "($20 .. $30]":
                query += " WHERE " + COLUMN_PRICE + " > 20 AND " + COLUMN_PRICE + " <= 30";
                break;
            case "($30 .. $∞]":
                query += " WHERE " + COLUMN_PRICE + " > 30";
                break;
            // "all" case: no WHERE clause needed
        }
        return db.rawQuery(query, null);
    }

    public boolean isBookPurchased(String isbn, String customerName) {
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "SELECT * FROM Purchases WHERE isbn = ? AND customerName = ?";
        Cursor cursor = db.rawQuery(query, new String[]{isbn, customerName});
        boolean isPurchased = cursor.getCount() > 0;
        cursor.close();
        return isPurchased;
    }

    public void updateBookPurchasedBy(String isbn, String customerName) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("purchased_by", customerName);
        db.update(TABLE_NAME, values, COLUMN_ISBN + " = ?", new String[]{isbn});
    }

    public void recordPurchase(String isbn, String customerName, String title, double price) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("isbn", isbn);
        values.put("customerName", customerName);
        values.put("title", title);
        values.put("price", price);

        db.insert("Purchases", null, values);
    }

    public Cursor getBookDetails(String isbn) {
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "SELECT * FROM Books WHERE isbn = ?";
        return db.rawQuery(query, new String[]{isbn});
    }

    public Cursor getAllPurchases() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM Purchases", null);
    }

    @Override
    public void onOpen(SQLiteDatabase db) {
        super.onOpen(db);
        if (!db.isReadOnly()) {
            db.execSQL("PRAGMA foreign_keys=ON;");
        }
    }
}