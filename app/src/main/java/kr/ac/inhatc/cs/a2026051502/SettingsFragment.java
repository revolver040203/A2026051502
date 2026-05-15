package kr.ac.inhatc.cs.a2026051502;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.provider.Settings;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;


public class SettingsFragment extends Fragment {

    String text = "기본 생성자 사용";
    // UI 위젯 관리용 객체 변수 선언
    TextView textView;

    public SettingsFragment() {
        // Required empty public constructor
    }

    public SettingsFragment(String text){
        this.text = text;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_settings, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        //
        textView = view.findViewById(R.id.textViewSettings);

        textView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String text = textView.getText().toString();
                text = text + "\n" + "클릭 이벤트 처리";
                text = text + "\n" + "[" + SettingsFragment.this.text + "]";
                textView.setText(text);
            }
        });
    }
}