package kr.ac.inhatc.cs.a2026051502;

import android.os.Bundle;
import android.view.MenuItem;
import android.widget.FrameLayout;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationBarView;

public class MainActivity extends AppCompatActivity {
    // UI 컴포넌트 관리용 객체 변수 선언
    FrameLayout fragmentContainer;
    BottomNavigationView bottomNavigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // UI 컴포넌트 관리용 객체 변수 초기화
        fragmentContainer = findViewById(R.id.fragment_container);
        bottomNavigationView = findViewById(R.id.bottom_navigation);

        // 기본 프래그먼트 설정
        replaceFragment(new HomeFragment());

        // 툴바는 생략
        bottomNavigationView.setOnItemSelectedListener(
                new NavigationBarView.OnItemSelectedListener(){

                    @Override
                    public boolean onNavigationItemSelected(@NonNull MenuItem menuItem) {
                        // 메뉴 선택할 때 해야할 일
                        // 프래그먼트 바꾸기
                        // onNavigationItemSelected의 매개 변수는 선택한 메뉴 Item
//                        switch (menuItem.getItemId()){
//                            case R.id.home: replaceFragment(new HomeFragment()); break;
//                            case R.id.settings: replaceFragment(new SettingsFragment()); break;
//                            case R.id.about: replaceFragment(new AboutFragment()); break;
//                        }
                        if(menuItem.getItemId() == R.id.home){
                            replaceFragment(new HomeFragment());
                        }
                        else if(menuItem.getItemId() == R.id.settings){
                            replaceFragment(new SettingsFragment("추가 생성자 사용"));
                        }
                        else if(menuItem.getItemId() == R.id.about){
                            replaceFragment(new AboutFragment());
                        }

                        return false;
                    }
                });
    }

    private void replaceFragment(Fragment fragment) {
        // 매개변수로 전달받은 프래그먼트 객체를 framelayout에 넣으면 된다.
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .commit();
    }
}