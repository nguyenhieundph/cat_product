package fpoly.ph34662.catgold;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

import fpoly.ph34662.catgold.Adapter.CatAdapter;
import fpoly.ph34662.catgold.DAO.CatDAO;
import fpoly.ph34662.catgold.DTO.CatDTO;

public class MainActivity extends AppCompatActivity {
    CatDAO catDAO;
    RecyclerView rc;
    CatAdapter adapter;
    ArrayList<CatDTO> list;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        rc = findViewById(R.id.rc_cat);
        catDAO = new CatDAO(this);

        // Lấy danh sách thể loại từ cơ sở dữ liệu
        list = catDAO.getAllCat();

        // Thiết lập RecyclerView
        adapter = new CatAdapter(this, list);
        rc.setLayoutManager(new LinearLayoutManager(this));
        rc.setAdapter(adapter);
    }
}