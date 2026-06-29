package com.example.teacherarchive.service;

import com.example.teacherarchive.entity.Teacher;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;

@Service
public class ExcelExportService {

    public byte[] exportTeachersToExcel(List<Teacher> teachers) throws IOException {
        try (Workbook workbook = new XSSFWorkbook()) {
            Sheet sheet = workbook.createSheet("教师信息");
            
            // 创建标题样式
            CellStyle headerStyle = workbook.createCellStyle();
            Font headerFont = workbook.createFont();
            headerFont.setBold(true);
            headerFont.setFontHeightInPoints((short) 12);
            headerStyle.setFont(headerFont);
            headerStyle.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
            headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
            headerStyle.setBorderBottom(BorderStyle.THIN);
            headerStyle.setBorderTop(BorderStyle.THIN);
            headerStyle.setBorderLeft(BorderStyle.THIN);
            headerStyle.setBorderRight(BorderStyle.THIN);
            headerStyle.setAlignment(HorizontalAlignment.CENTER);
            
            // 创建数据样式
            CellStyle dataStyle = workbook.createCellStyle();
            dataStyle.setBorderBottom(BorderStyle.THIN);
            dataStyle.setBorderTop(BorderStyle.THIN);
            dataStyle.setBorderLeft(BorderStyle.THIN);
            dataStyle.setBorderRight(BorderStyle.THIN);
            dataStyle.setAlignment(HorizontalAlignment.LEFT);
            
            // 创建表头
            Row headerRow = sheet.createRow(0);
            String[] headers = {"教师编号", "姓名", "性别", "出生日期", "部门", "职称", "学历", 
                               "专业", "研究方向", "邮箱", "手机", "地址", "入职日期", "状态"};
            
            for (int i = 0; i < headers.length; i++) {
                Cell cell = headerRow.createCell(i);
                cell.setCellValue(headers[i]);
                cell.setCellStyle(headerStyle);
                sheet.setColumnWidth(i, 4000);
            }
            
            // 填充数据
            for (int i = 0; i < teachers.size(); i++) {
                Teacher teacher = teachers.get(i);
                Row row = sheet.createRow(i + 1);
                
                createCell(row, 0, teacher.getTeacherNo(), dataStyle);
                createCell(row, 1, teacher.getName(), dataStyle);
                createCell(row, 2, "1".equals(teacher.getGender()) ? "男" : "女", dataStyle);
                createCell(row, 3, teacher.getBirthDate() != null ? teacher.getBirthDate().toString() : "", dataStyle);
                createCell(row, 4, teacher.getDepartmentName() != null ? teacher.getDepartmentName() : "", dataStyle);
                createCell(row, 5, teacher.getTitleName() != null ? teacher.getTitleName() : "", dataStyle);
                createCell(row, 6, teacher.getEducationName() != null ? teacher.getEducationName() : "", dataStyle);
                createCell(row, 7, teacher.getMajor() != null ? teacher.getMajor() : "", dataStyle);
                createCell(row, 8, teacher.getResearchDirection() != null ? teacher.getResearchDirection() : "", dataStyle);
                createCell(row, 9, teacher.getEmail() != null ? teacher.getEmail() : "", dataStyle);
                createCell(row, 10, teacher.getPhone() != null ? teacher.getPhone() : "", dataStyle);
                createCell(row, 11, teacher.getAddress() != null ? teacher.getAddress() : "", dataStyle);
                createCell(row, 12, teacher.getEntryDate() != null ? teacher.getEntryDate().toString() : "", dataStyle);
                createCell(row, 13, teacher.getStatus() != null && teacher.getStatus() == 1 ? "在职" : "离职", dataStyle);
            }
            
            // 冻结首行
            sheet.createFreezePane(0, 1);
            
            // 写入字节数组
            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            workbook.write(outputStream);
            return outputStream.toByteArray();
        }
    }
    
    private void createCell(Row row, int column, String value, CellStyle style) {
        Cell cell = row.createCell(column);
        cell.setCellValue(value != null ? value : "");
        cell.setCellStyle(style);
    }
}