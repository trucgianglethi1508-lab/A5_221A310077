package vn.edu.vhu.ltdd.a5intent;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.IntentCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class DetailActivity extends AppCompatActivity {

    private static final String TAG = "A5_221a310077";

    private Contact contact;
    private EditText edtHoTenMoi;
    private TextView tvGhiChu;

    /** NC1: Bộ nhận kết quả ghi chú trả về từ NoteActivity (màn hình 3). */
    private final ActivityResultLauncher<Intent> ghiChuLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                    String ghiChuMoi = result.getData().getStringExtra(NoteActivity.EXTRA_GHI_CHU);
                    if (contact != null && ghiChuMoi != null) {
                        contact.setGhiChu(ghiChuMoi);
                        hienThiGhiChu(ghiChuMoi);
                        Log.d(TAG, "DetailActivity nhận ghi chú từ NoteActivity: " + ghiChuMoi);
                    }
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.d(TAG, "DetailActivity.onCreate");
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_detail);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return insets;
        });

        TextView tvThongTin = findViewById(R.id.tvThongTin);
        TextView tvNguoiGui = findViewById(R.id.tvNguoiGui);
        tvGhiChu = findViewById(R.id.tvGhiChu);
        edtHoTenMoi = findViewById(R.id.edtHoTenMoi);
        Button btnThemGhiChu = findViewById(R.id.btnThemGhiChu);
        Button btnLuu = findViewById(R.id.btnLuu);
        Button btnHuy = findViewById(R.id.btnHuy);

        // Lấy dữ liệu do màn hình trước gửi sang
        contact = IntentCompat.getParcelableExtra(getIntent(),
                MainActivity.EXTRA_CONTACT, Contact.class);
        String nguoiGui = getIntent().getStringExtra(MainActivity.EXTRA_NGUOI_GUI);

        if (contact == null) {
            tvThongTin.setText(R.string.no_data);
            Log.w(TAG, "Không nhận được Contact từ Intent");
            return;
        }

        tvThongTin.setText(getString(R.string.detail_format,
                contact.getHoTen(), contact.getDienThoai(), contact.getEmail()));
        tvNguoiGui.setText(getString(R.string.sent_by, nguoiGui));
        edtHoTenMoi.setText(contact.getHoTen());
        hienThiGhiChu(contact.getGhiChu());

        btnThemGhiChu.setOnClickListener(v -> moManHinhGhiChu());
        btnLuu.setOnClickListener(v -> luuVaQuayLai());
        btnHuy.setOnClickListener(v -> {
            setResult(RESULT_CANCELED);
            Log.d(TAG, "DetailActivity bấm Hủy -> RESULT_CANCELED");
            finish();
        });
    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.d(TAG, "DetailActivity.onStart");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG, "DetailActivity.onResume");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d(TAG, "DetailActivity.onPause");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d(TAG, "DetailActivity.onStop");
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        Log.d(TAG, "DetailActivity.onRestart");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "DetailActivity.onDestroy");
    }

    private void hienThiGhiChu(String ghiChu) {
        if (ghiChu != null && !ghiChu.trim().isEmpty()) {
            tvGhiChu.setText(getString(R.string.note_display, ghiChu.trim()));
        } else {
            tvGhiChu.setText(R.string.note_none);
        }
    }

    /** NC1: Mở màn hình thứ 3 (NoteActivity) để nhập ghi chú. */
    private void moManHinhGhiChu() {
        Intent intent = new Intent(this, NoteActivity.class);
        intent.putExtra(MainActivity.EXTRA_CONTACT, contact);
        ghiChuLauncher.launch(intent);
    }

    /** Trả dữ liệu đã sửa về màn hình gọi. */
    private void luuVaQuayLai() {
        String hoTenMoi = edtHoTenMoi.getText().toString().trim();
        if (hoTenMoi.isEmpty()) {
            edtHoTenMoi.setError(getString(R.string.err_empty));
            return;
        }
        contact.setHoTen(hoTenMoi);

        Intent ketQua = new Intent();
        ketQua.putExtra(MainActivity.EXTRA_CONTACT, contact);
        setResult(RESULT_OK, ketQua);
        Log.d(TAG, "Trả kết quả về: " + hoTenMoi);
        finish();
    }
}
