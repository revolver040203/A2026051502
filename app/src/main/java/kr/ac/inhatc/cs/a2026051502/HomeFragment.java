package kr.ac.inhatc.cs.a2026051502;

import android.content.Context;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

public class HomeFragment extends Fragment {
    // UI에서 사용한 컴포넌트(위젯)를 관리할 객체 변수
    TextView textView;

    // 생성자 메서드
    public HomeFragment() {
        // Required empty public constructor
    }

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        // 프래그먼트를 activity에 붙일 때 실행
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // 프래그먼트의 디자인(레잉아웃) 해석
        // 해석된 결과를 반환한다. - 반환하는 내용을 onViewCreated에 전달
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_home, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        // onCreateView에서 해석한 레이아웃 정보를 받아서 ...
        // findViewById 가능
        textView = view.findViewById(R.id.textViewHome);
        textView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String text = textView.getText().toString();
                text = text + "" + "\n" + "클릭 이벤트 처리";
                textView.setText(text);
            }
        });

    }
    // onCreate - onCreateView - onViewCreated 3가지 라이프싸이클 메서드가
    // 액티비티에서 onCreate에 해당


    @Override
    public void onStart() {
        super.onStart();
    }

    @Override
    public void onResume() {
        super.onResume();
    }

    @Override
    public void onPause() {
        super.onPause();
    }

    @Override
    public void onStop() {
        super.onStop();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
    }

    @Override
    public void onDetach() {
        super.onDetach();
        // 프래그먼트를 액티비티에서 띄어내는 작업 수행
    }
}