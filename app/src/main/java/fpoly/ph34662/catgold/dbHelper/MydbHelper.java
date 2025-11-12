package fpoly.ph34662.catgold.dbHelper;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class MydbHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "my_database.db";
    private static final int DATABASE_VERSION = 2; // Version updated

    public MydbHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase sqLiteDatabase) {
        String sqlCat = "CREATE TABLE tb_cat (id INTEGER NOT NULL PRIMARY KEY AUTOINCREMENT, name TEXT NOT NULL);";
        sqLiteDatabase.execSQL(sqlCat);

        // Insert sample data
        sqLiteDatabase.execSQL("INSERT INTO tb_cat (name) VALUES ('meo anh long ngan')");
        sqLiteDatabase.execSQL("INSERT INTO tb_cat (name) VALUES ('mèo ai cập')");
        sqLiteDatabase.execSQL("INSERT INTO tb_cat (name) VALUES ('mèo anh lông dài')");

        String sqlProduct = "CREATE TABLE tb_product (id INTEGER NOT NULL PRIMARY KEY AUTOINCREMENT, name TEXT NOT NULL, price NUMBER NOT NULL DEFAULT 0, id_cat integer, CONSTRAINT fk_category FOREIGN KEY (id_cat) REFERENCES tb_cat (id))";
        sqLiteDatabase.execSQL(sqlProduct);
    }

    @Override
    public void onUpgrade(SQLiteDatabase sqLiteDatabase, int i, int i1) {
        if(i < i1) {
            sqLiteDatabase.execSQL("DROP TABLE IF EXISTS tb_cat");
            sqLiteDatabase.execSQL("DROP TABLE IF EXISTS tb_product");
            onCreate(sqLiteDatabase);
        }
    }
}
