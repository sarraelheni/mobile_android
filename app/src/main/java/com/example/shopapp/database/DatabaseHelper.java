package com.example.shopapp.database;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String TAG = "DatabaseHelper";

    // 1. Constantes de la Base de Données
    private static final String DATABASE_NAME = "VenteLigneDB";
    private static final int DATABASE_VERSION = 1;

    // 2. Noms des Tables (Basés sur vos modèles)
    public static final String TABLE_CATEGORIES = "categories";
    public static final String TABLE_USERS = "users";
    public static final String TABLE_PRODUCTS = "products";
    public static final String TABLE_ORDERS = "orders";
    public static final String TABLE_ORDER_ITEMS = "order_items";

    // 3. Constructeur
    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    // 4. Création des Tables
    @Override
    public void onCreate(SQLiteDatabase db) {
        Log.i(TAG, "Création des tables de la base de données...");

        // Requête pour la table CATEGORIES
        String CREATE_CATEGORIES_TABLE = "CREATE TABLE " + TABLE_CATEGORIES + "("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "name TEXT NOT NULL,"
                + "parentId INTEGER," // Clé étrangère vers sa propre table (hiérarchie)
                + "orderIndex INTEGER,"
                + "imageUrl TEXT,"
                + "backgroundColorHex TEXT,"
                + "isFeatured BOOLEAN,"
                + "showOnNavigation BOOLEAN"
                + ")";
        db.execSQL(CREATE_CATEGORIES_TABLE);

        // Requête pour la table USERS
        String CREATE_USERS_TABLE = "CREATE TABLE " + TABLE_USERS + "("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "email TEXT UNIQUE NOT NULL,"
                + "passwordHash TEXT NOT NULL,"
                + "name TEXT,"
                + "phoneNumber TEXT,"
                + "address TEXT,"
                + "role TEXT NOT NULL" // "customer" ou "admin"
                + ")";
        db.execSQL(CREATE_USERS_TABLE);

        // Requête pour la table PRODUCTS
        String CREATE_PRODUCTS_TABLE = "CREATE TABLE " + TABLE_PRODUCTS + "("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "name TEXT NOT NULL,"
                + "description TEXT,"
                + "price REAL," // REAL pour les nombres décimaux
                + "categoryId INTEGER,"
                + "imageUrl TEXT,"
                + "stockQuantity INTEGER,"
                + "isAvailable BOOLEAN,"
                + "isNew BOOLEAN,"
                + "variantType TEXT,"
                // Clé étrangère vers la table CATEGORIES
                + "FOREIGN KEY(categoryId) REFERENCES " + TABLE_CATEGORIES + "(id)"
                + ")";
        db.execSQL(CREATE_PRODUCTS_TABLE);

        // Requête pour la table ORDERS
        String CREATE_ORDERS_TABLE = "CREATE TABLE " + TABLE_ORDERS + "("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "userId INTEGER,"
                + "orderDate INTEGER," // On stocke la Date en format timestamp (Long)
                + "totalAmount REAL,"
                + "shippingAddress TEXT,"
                + "paymentMethod TEXT,"
                + "status TEXT,"
                // Clé étrangère vers la table USERS
                + "FOREIGN KEY(userId) REFERENCES " + TABLE_USERS + "(id)"
                + ")";
        db.execSQL(CREATE_ORDERS_TABLE);

        // Requête pour la table ORDER_ITEMS
        String CREATE_ORDER_ITEMS_TABLE = "CREATE TABLE " + TABLE_ORDER_ITEMS + "("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "orderId INTEGER,"
                + "productId INTEGER,"
                + "quantity INTEGER,"
                + "unitPrice REAL,"
                + "variantDetails TEXT,"
                // Clé étrangère vers la table ORDERS
                + "FOREIGN KEY(orderId) REFERENCES " + TABLE_ORDERS + "(id),"
                // Clé étrangère vers la table PRODUCTS
                + "FOREIGN KEY(productId) REFERENCES " + TABLE_PRODUCTS + "(id)"
                + ")";
        db.execSQL(CREATE_ORDER_ITEMS_TABLE);
    }

    // 5. Mise à Jour de la Base de Données
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        Log.w(TAG, "Mise à jour de la DB de la version " + oldVersion + " à " + newVersion + ", ce qui détruira toutes les anciennes données.");

        // Supprimez les tables plus anciennes si elles existent
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ORDER_ITEMS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ORDERS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_PRODUCTS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CATEGORIES);

        // Recréez les tables
        onCreate(db);
    }
}