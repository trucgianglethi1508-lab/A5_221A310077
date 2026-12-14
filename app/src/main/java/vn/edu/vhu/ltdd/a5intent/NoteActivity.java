package vn.edu.vhu.ltdd.a5intent;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.IntentCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

/**
 * NC1: Màn hình thứ 3 cho phép nhập ghi chú cho liên hệ và trả kết quả về DetailActivity.
 */
public class NoteActivity extends AppCompatActivity {

    private static final String TAG = "A5_221a310077";
    public static final String EXTRA_GHI_CHU = "extra_ghi_chu";

    private EditText edtGhiChu;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.d(TAG, "NoteActivity.onCreate");
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_note);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return insets;
        });

        TextView tvLienHe = findViewById(R.id.tvLienHe);
        edtGhiChu = findViewById(R.id.edtGhiChu);
        Button btnLuuGhiChu = findViewById(R.id.btnLuuGhiChu);
        Button btnHuyGhiChu = findViewById(R.id.btnHuyGhiChu);

        Contact contact = IntentCompat.getParcelableExtra(
                getIntent(), MainActivity.EXTRA_CONTACT, Contact.class);
        if (contact != null) {
            tvLienHe.setText(getString(R.string.note_for, contact.getHoTen()));
            edtGhiChu.setText(contact.getGhiChu());
        } else {
            tvLienHe.setText(R.string.no_data);
        }

        btnLuuGhiChu.setOnClickListener(v -> {
            String ghiChu = edtGhiChu.getText().toString().trim();
            if (ghiChu.isEmpty()) {
                edtGhiChu.setError(getString(R.string.err_empty));
                return;
            }
            Intent ketQua = new Intent();
            ketQua.putExtra(EXTRA_GHI_CHU, ghiChu);
            setResult(RESULT_OK, ketQua);
            Log.d(TAG, "NoteActivity trả ghi chú: " + ghiChu);
            finish();
        });

        btnHuyGhiChu.setOnClickListener(v -> {
            setResult(RESULT_CANCELED);
            finish();
        });
    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.d(TAG, "NoteActivity.onStart");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG, "NoteActivity.onResume");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d(TAG, "NoteActivity.onPause");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d(TAG, "NoteActivity.onStop");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "NoteActivity.onDestroy");
    }
}
