package com.example.shopapp.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.example.shopapp.model.Category;

import java.util.ArrayList;

public class CategoryDAO extends SQLiteOpenHelper {

    private static final String DB_NAME = "shop.db";
    private static final int DB_VERSION = 1;
    private static final String TABLE_NAME = "Category";

    // Colonnes
    private static final String COLUMN_ID = "id";
    private static final String COLUMN_NAME = "name";
    private static final String COLUMN_PARENT_ID = "parentId";
    private static final String COLUMN_ORDER_INDEX = "orderIndex";
    private static final String COLUMN_IMAGE_URL = "imageUrl";
    private static final String COLUMN_BG_COLOR = "backgroundColorHex";
    private static final String COLUMN_FEATURED = "isFeatured";
    private static final String COLUMN_SHOW_NAV = "showOnNavigation";
    private static final String COLUMN_HIGHLIGHT_COLOR = "highlightColorHex";
    private static final String COLUMN_BADGE_LABEL = "badgeLabel";
    private static final String COLUMN_ICON_STYLE = "iconStyle";
    private static final String COLUMN_GLOW_LEVEL = "glowLevel";
    private static final String COLUMN_ANIMATION_TYPE = "animationType";

    public CategoryDAO(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String CREATE_TABLE = "CREATE TABLE IF NOT EXISTS " + TABLE_NAME + " (" +
                COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT," +
                COLUMN_NAME + " TEXT UNIQUE," +
                COLUMN_PARENT_ID + " INTEGER," +
                COLUMN_ORDER_INDEX + " INTEGER," +
                COLUMN_IMAGE_URL + " TEXT," +
                COLUMN_BG_COLOR + " TEXT," +
                COLUMN_FEATURED + " INTEGER," +
                COLUMN_SHOW_NAV + " INTEGER," +
                COLUMN_HIGHLIGHT_COLOR + " TEXT," +
                COLUMN_BADGE_LABEL + " TEXT," +
                COLUMN_ICON_STYLE + " TEXT," +
                COLUMN_GLOW_LEVEL + " INTEGER," +
                COLUMN_ANIMATION_TYPE + " TEXT" +
                ")";
        db.execSQL(CREATE_TABLE);

        // Insérer les catégories de base
        insertInitialCategory(db, "Vêtements");
        insertInitialCategory(db, "Accessoires");
        insertInitialCategory(db, "Makeup");
    }

    private void insertInitialCategory(SQLiteDatabase db, String name) {
        ContentValues cv = new ContentValues();
        cv.put(COLUMN_NAME, name);
        cv.put(COLUMN_ORDER_INDEX, 0);
        cv.put(COLUMN_FEATURED, 0);
        cv.put(COLUMN_SHOW_NAV, 1);
        db.insertWithOnConflict(TABLE_NAME, null, cv, SQLiteDatabase.CONFLICT_IGNORE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }

    // Ajouter une catégorie
    public boolean addCategory(Category category) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = categoryToContentValues(category);
        long result = db.insert(TABLE_NAME, null, cv);
        db.close();
        return result != -1;
    }

    // Modifier une catégorie
    public boolean updateCategory(Category category) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = categoryToContentValues(category);
        cv.remove(COLUMN_ID); // Ne pas mettre à jour la clé primaire
        int result = db.update(TABLE_NAME, cv, COLUMN_ID + "=?", new String[]{String.valueOf(category.getId())});
        db.close();
        return result > 0;
    }

    // Supprimer une catégorie
    public boolean deleteCategory(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        int result = db.delete(TABLE_NAME, COLUMN_ID + "=?", new String[]{String.valueOf(id)});
        db.close();
        return result > 0;
    }

    // Récupérer toutes les catégories
    public ArrayList<Category> getAllCategories() {
        ArrayList<Category> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_NAME + " ORDER BY " + COLUMN_ORDER_INDEX, null);

        if (cursor.moveToFirst()) {
            do {
                Category category = new Category(
                        cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_NAME)),
                        cursor.isNull(cursor.getColumnIndexOrThrow(COLUMN_PARENT_ID)) ? null :
                                cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_PARENT_ID)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ORDER_INDEX)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_IMAGE_URL)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_BG_COLOR)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_HIGHLIGHT_COLOR)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_FEATURED)) == 1,
                        cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_SHOW_NAV)) == 1,
                        cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_BADGE_LABEL)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_ICON_STYLE)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_GLOW_LEVEL)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_ANIMATION_TYPE))
                );
                list.add(category);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return list;
    }

    // Récupérer une catégorie par ID
    public Category getCategoryById(int id) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_NAME + " WHERE " + COLUMN_ID + "=?", new String[]{String.valueOf(id)});
        if (cursor.moveToFirst()) {
            Category category = new Category(
                    cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID)),
                    cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_NAME)),
                    cursor.isNull(cursor.getColumnIndexOrThrow(COLUMN_PARENT_ID)) ? null :
                            cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_PARENT_ID)),
                    cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ORDER_INDEX)),
                    cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_IMAGE_URL)),
                    cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_BG_COLOR)),
                    cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_HIGHLIGHT_COLOR)),
                    cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_FEATURED)) == 1,
                    cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_SHOW_NAV)) == 1,
                    cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_BADGE_LABEL)),
                    cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_ICON_STYLE)),
                    cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_GLOW_LEVEL)),
                    cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_ANIMATION_TYPE))
            );
            cursor.close();
            db.close();
            return category;
        }
        cursor.close();
        db.close();
        return null;
    }

    // Convertir Category en ContentValues
    private ContentValues categoryToContentValues(Category category) {
        ContentValues cv = new ContentValues();
        cv.put(COLUMN_NAME, category.getName());
        if (category.getParentId() != null)
            cv.put(COLUMN_PARENT_ID, category.getParentId());
        else
            cv.putNull(COLUMN_PARENT_ID);
        cv.put(COLUMN_ORDER_INDEX, category.getOrderIndex());
        cv.put(COLUMN_IMAGE_URL, category.getImageUrl());
        cv.put(COLUMN_BG_COLOR, category.getBackgroundColorHex());
        cv.put(COLUMN_FEATURED, category.isFeatured() ? 1 : 0);
        cv.put(COLUMN_SHOW_NAV, category.isShowOnNavigation() ? 1 : 0);
        cv.put(COLUMN_HIGHLIGHT_COLOR, category.getHighlightColorHex());
        cv.put(COLUMN_BADGE_LABEL, category.getBadgeLabel());
        cv.put(COLUMN_ICON_STYLE, category.getIconStyle());
        cv.put(COLUMN_GLOW_LEVEL, category.getGlowLevel());
        cv.put(COLUMN_ANIMATION_TYPE, category.getAnimationType());
        return cv;
    }
}
