package com.example.smartdigitallibraryapplication.PdfFile;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.example.smartdigitallibraryapplication.R;
import com.github.barteksc.pdfviewer.PDFView;

public class pdf5 extends AppCompatActivity {
    PDFView pdfView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pdf5);
        pdfView = findViewById(R.id.pdfView1);

        pdfView.fromAsset("pdf5.pdf").load();
    }
}