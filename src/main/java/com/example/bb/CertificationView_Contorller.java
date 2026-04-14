package com.example.bb;
import com.itextpdf.text.Document;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.pdf.PdfWriter;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Image;
import javafx.embed.swing.SwingFXUtils;
import javafx.fxml.Initializable;
import java.io.File;
import java.io.FileOutputStream;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.scene.image.WritableImage;
import javafx.scene.text.Text;
import javax.imageio.ImageIO;

public class CertificationView_Contorller implements Initializable {
    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private Text mark;

    @FXML
    private Text partName;

    @FXML
    private Text studentName;


    public void setCertificateData(String name, String part, double markvalue) {
        studentName.setText(name);
        partName.setText(part);
        mark.setText(Double.toString(markvalue));
    }


    public void sendCertificateAsPDFAndEmail(String email) {
        try {
            WritableImage snapshot = studentName.getScene().getRoot().snapshot(null, null);
            File file = new File("certificate.png");
            ImageIO.write(SwingFXUtils.fromFXImage(snapshot, null), "png", file);

            // تحويل الصورة إلى PDF (باستخدام مكتبة iText أو similar)
            File pdfFile = new File("certificate.pdf");
            createPdfFromImage(file, pdfFile);

            // إرسال الإيميل
            EmailSender.sendEmailWithAttachment(email, "شهادة تقدير", "مرفق شهادة التقدير.", String.valueOf(pdfFile));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void createPdfFromImage(File imageFile, File pdfFile) throws Exception {
        // مثال باستخدام iText
        com.itextpdf.text.Document document = new com.itextpdf.text.Document();
        PdfWriter.getInstance(document, new FileOutputStream(pdfFile));
        document.open();
        Image img = Image.getInstance(imageFile.getAbsolutePath());
        img.scaleToFit(PageSize.A4.getWidth(), PageSize.A4.getHeight());
        img.setAlignment(Image.ALIGN_CENTER);
        document.add(img);
        document.close();


    }


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

    }
}
