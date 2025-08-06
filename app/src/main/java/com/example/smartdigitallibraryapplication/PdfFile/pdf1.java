package com.example.smartdigitallibraryapplication.PdfFile;

import android.app.DownloadManager;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.example.smartdigitallibraryapplication.R;
import com.github.barteksc.pdfviewer.PDFView;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;

import static android.os.Environment.DIRECTORY_DOWNLOADS;


public class pdf1 extends  AppCompatActivity {
    TextView preView;
    ImageView down;
    PDFView pdfView;
    FirebaseStorage firebaseStorage;
    StorageReference storageReference;
    StorageReference ref;




    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pdf1);

        pdfView = findViewById(R.id.pdfView1);

        pdfView.fromAsset("pdf1.pdf").load();



        down = findViewById(R.id.btn_download);
        down.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                download();
            }
        });


    }

    private void download() {
        storageReference = firebaseStorage.getInstance().getReference();
        ref=storageReference.child("https://firebasestorage.googleapis.com/v0/b/fir-connection-1cfd7.appspot.com/o/Books%2FInformation_Systems_Critical_Perspectives_Routledge_Studies_in_Ortganization.pdf?alt=media&token=ad8b59dd-16fe-41c0-8eec-62a0699f09eb");
        ref.getDownloadUrl().addOnSuccessListener(new OnSuccessListener<Uri>() {
            @Override
            public void onSuccess(Uri uri) {

                String url=uri.toString();
                downloadFile(pdf1.this,"Information_Systems_Critical_Perspectives_Routledge_Studies_in_Ortganization",
                ".pdf", DIRECTORY_DOWNLOADS,url);
            }
        }).addOnFailureListener(new OnFailureListener() {
            @Override
            public void onFailure(@NonNull Exception e) {

            }
        });
    }
    public long downloadFile(Context context, String fileName, String fileExtension, String destinationDirectory, String url) {


        DownloadManager downloadmanager = (DownloadManager) context.
                getSystemService(Context.DOWNLOAD_SERVICE);
        Uri uri = Uri.parse(url);
        DownloadManager.Request request = new DownloadManager.Request(uri);

        request.setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED);
        request.setDestinationInExternalFilesDir(context, destinationDirectory, fileName + fileExtension);

        return downloadmanager.enqueue(request);
    }
}