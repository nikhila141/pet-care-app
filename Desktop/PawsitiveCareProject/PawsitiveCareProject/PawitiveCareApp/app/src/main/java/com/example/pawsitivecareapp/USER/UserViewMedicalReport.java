package com.example.pawsitivecareapp.USER;

import android.graphics.Bitmap;
import android.graphics.pdf.PdfRenderer;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.util.Base64;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.pawsitivecareapp.R;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

public class UserViewMedicalReport extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_view_medical_report);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            String resumeData = extras.getString("report");

            // Decode the Base64 PDF data
            byte[] decodedPdfData = Base64.decode(resumeData, Base64.DEFAULT);

            // Save the decoded data to a temporary file
            File tempPdfFile;
            try {
                tempPdfFile = File.createTempFile("temp_report", ".pdf", getCacheDir());
                FileOutputStream fos = new FileOutputStream(tempPdfFile);
                fos.write(decodedPdfData);
                fos.close();
            } catch (IOException e) {
                e.printStackTrace();
                return;
            }

            // Display the PDF using PdfRenderer
            displayPdf(tempPdfFile);
        }
    }

    private void displayPdf(File pdfFile) {
        try {
            ParcelFileDescriptor fileDescriptor =
                    ParcelFileDescriptor.open(pdfFile, ParcelFileDescriptor.MODE_READ_ONLY);

            PdfRenderer pdfRenderer = new PdfRenderer(fileDescriptor);
            PdfRenderer.Page currentPage = pdfRenderer.openPage(0);

            // Create a bitmap with a fixed size (you can adjust as needed)
            int width = getResources().getDisplayMetrics().densityDpi / 72 * currentPage.getWidth();
            int height = getResources().getDisplayMetrics().densityDpi / 72 * currentPage.getHeight();
            Bitmap bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);

            // Render the PDF page onto the bitmap
            currentPage.render(bitmap, null, null, PdfRenderer.Page.RENDER_MODE_FOR_DISPLAY);

            // Display the bitmap in the ImageView
            ImageView imageView = findViewById(R.id.pdfImageView);
            imageView.setImageBitmap(bitmap);

            // Close the PdfRenderer
            currentPage.close();
            pdfRenderer.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}