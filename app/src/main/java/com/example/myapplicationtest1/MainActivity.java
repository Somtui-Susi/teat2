package com.example.myapplicationtest1;

import android.os.Build;
import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @RequiresApi(api = Build.VERSION_CODES.O)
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

        // Create a TextNote object
        Note note1 = new TextNote(
                "Lab3",
                "Do and send Lab3 before due date",
                "Arial"
        );
        note1.getSummary();

        TextNote textNote = new TextNote(
                "Study Java",
                "Review inheritance and polymorphism",
                "Times New Roman"
        );
        textNote.showNote();

        CheckListNote checkListNote = new CheckListNote(
                "Daily Tasks",
                "Things to do today"
        );
        checkListNote.addItem("Complete Lab 3");
        checkListNote.addItem("Submit assignment");
        checkListNote.addItem("Review Java OOP");
        checkListNote.checkItem(0);
        checkListNote.showList();
        checkListNote.getSummary();

        User user1 = new User(
                "Phatipol Torsheep",
                "wasinee678678@gmail.com",
                "Male",
                "Somtui",
                "123456",
                "27/04/2548"
        );

        user1.getSummary();
    }
}
