package com.example.demo;

import com.spire.xls.FileFormat;
import com.spire.xls.PageOrientationType;
import com.spire.xls.Workbook;
import com.spire.xls.Worksheet;
import org.springframework.stereotype.Service;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;

@Service
public class PdfStaticService {

    // Nhận InputStream thay vì đọc từ path cố định
    public ByteArrayInputStream convertExcelToPdf(InputStream inputStream) {
        try {
            // 1. Load Workbook từ luồng dữ liệu truyền vào
            Workbook workbook = new Workbook();
            workbook.loadFromStream(inputStream);

            // 2. Cấu hình xoay ngang cho tất cả các sheet
            for (int i = 0; i < workbook.getWorksheets().getCount(); i++) {
                Worksheet sheet = workbook.getWorksheets().get(i);

                // Thiết lập xoay ngang (Landscape)
                sheet.getPageSetup().setOrientation(PageOrientationType.Landscape);

                // Tự động căn chỉnh để không bị tràn cột
                sheet.getPageSetup().isFitToPage(true);
                sheet.getPageSetup().setFitToPagesWide(1);
                sheet.getPageSetup().setFitToPagesTall(0);
            }

            // 3. Chuyển đổi và xuất dữ liệu
            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            workbook.saveToStream(outputStream, FileFormat.PDF);

            return new ByteArrayInputStream(outputStream.toByteArray());

        } catch (Exception e) {
            throw new RuntimeException("Lỗi khi xử lý file: " + e.getMessage());
        }
    }
}