package fpoly.ph34662.catgold.DAO;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import java.util.ArrayList;

import fpoly.ph34662.catgold.DTO.CatDTO;
import fpoly.ph34662.catgold.dbHelper.MydbHelper;

public class CatDAO {
    MydbHelper dbHelper;
    SQLiteDatabase db;
    static String TAG="CatDAO";

    public CatDAO(Context context) {
        dbHelper = new MydbHelper(context);
        db= dbHelper.getWritableDatabase();
    }

    public int addCat(CatDTO catDTO) {
        ContentValues values = new ContentValues();
        values.put("name", catDTO.getName());
        return (int) db.insert("tb_cat", null, values);
    }

    public ArrayList<CatDTO> getAllCat(){
        ArrayList<CatDTO> list = new ArrayList<>();
        String sql = "select * from tb_cat";
        Cursor cursor = db.rawQuery(sql, null);

        if (cursor != null && cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(0);
                String name = cursor.getString(1);

                CatDTO catDTO = new CatDTO();
                catDTO.setId(id);
                catDTO.setName(name);
                list.add(catDTO);

            } while (cursor.moveToNext());
            cursor.close();
        } else {
            Log.d(TAG, "getAllCat: No data found");
        }
        return list;
    }

    public CatDTO getOneCat(int id) {
        CatDTO catDTO = null;
        String sql = "select * from tb_cat where id = ?";
        String[] args = {String.valueOf(id)};
        Cursor cursor = db.rawQuery(sql, args);
        if (cursor != null && cursor.moveToFirst()) {
            catDTO = new CatDTO();
            catDTO.setId(cursor.getInt(0));
            catDTO.setName(cursor.getString(1));
            cursor.close();
        }
        return catDTO;
    }

    public boolean updateCat(CatDTO catDTO) {
        ContentValues values = new ContentValues();
        values.put("name", catDTO.getName());
        String[] params = {String.valueOf(catDTO.getId())};
        return db.update("tb_cat", values, "id = ?", params) > 0;
    }

    public boolean deleteCat(int id) {
        String[] params = {String.valueOf(id)};
        return db.delete("tb_cat", "id = ?", params) > 0;
    }
}