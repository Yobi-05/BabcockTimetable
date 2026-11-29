// ExcelExporter.java
// Saves the timetable as a real Excel file (.xlsx) using only plain Java.
//
// How it works: an .xlsx file is just a ZIP folder with a few small text files
// inside it (written in a format called XML). This class writes those text files
// into a ZIP and names it .xlsx, and Excel opens it as a normal spreadsheet.

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

public class ExcelExporter {

    // ===== The main job: save all the lectures into an Excel file =====
    public static void export(ArrayList<Lecture> lectures, String fileName) throws IOException {
        ZipOutputStream zip = new ZipOutputStream(new FileOutputStream(fileName));

        // The 5 small files every .xlsx needs, plus 1 for styles (bold headers)
        addFile(zip, "[Content_Types].xml", contentTypes());
        addFile(zip, "_rels/.rels", rootRelationships());
        addFile(zip, "xl/workbook.xml", workbook());
        addFile(zip, "xl/_rels/workbook.xml.rels", workbookRelationships());
        addFile(zip, "xl/styles.xml", styles());
        addFile(zip, "xl/worksheets/sheet1.xml", sheet(lectures));

        zip.close();
    }

    // ===== The sheet itself: the title, the header row, then one row per lecture =====
    private static String sheet(ArrayList<Lecture> lectures) {
        String xml = "<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?>"
                + "<worksheet xmlns=\"http://schemas.openxmlformats.org/spreadsheetml/2006/main\">"
                // Column widths, so the text fits nicely
                + "<cols>"
                + "<col min=\"1\" max=\"1\" width=\"12\" customWidth=\"1\"/>"
                + "<col min=\"2\" max=\"3\" width=\"9\" customWidth=\"1\"/>"
                + "<col min=\"4\" max=\"4\" width=\"12\" customWidth=\"1\"/>"
                + "<col min=\"5\" max=\"5\" width=\"40\" customWidth=\"1\"/>"
                + "<col min=\"6\" max=\"6\" width=\"32\" customWidth=\"1\"/>"
                + "<col min=\"7\" max=\"7\" width=\"26\" customWidth=\"1\"/>"
                + "</cols>"
                + "<sheetData>";

        // Row 1: the title (style 1 = bold)
        xml = xml + "<row r=\"1\">" + cell("Babcock University - Course, Venue and Lecture Timetable", 1) + "</row>";

        // Row 3: the column headers (style 2 = bold with a grey fill)
        xml = xml + "<row r=\"3\">"
                + cell("Day", 2) + cell("Start", 2) + cell("End", 2) + cell("Course Code", 2)
                + cell("Course Title", 2) + cell("Lecturer", 2) + cell("Venue", 2)
                + "</row>";

        // Row 4 onwards: one row for each lecture
        int rowNumber = 4;
        for (int i = 0; i < lectures.size(); i++) {
            Lecture lec = lectures.get(i);
            xml = xml + "<row r=\"" + rowNumber + "\">"
                    + cell(lec.getDay(), 0)
                    + cell(lec.getStartTime(), 0)
                    + cell(lec.getEndTime(), 0)
                    + cell(lec.getCourse().getCode(), 0)
                    + cell(lec.getCourse().getTitle(), 0)
                    + cell(lec.getCourse().getLecturer(), 0)
                    + cell(lec.getVenue().getName(), 0)
                    + "</row>";
            rowNumber++;
        }

        xml = xml + "</sheetData></worksheet>";
        return xml;
    }

    // One cell of text. "style" picks the look: 0 = normal, 1 = title, 2 = header
    private static String cell(String text, int style) {
        return "<c t=\"inlineStr\" s=\"" + style + "\"><is><t>" + clean(text) + "</t></is></c>";
    }

    // Some characters (& < >) have a special meaning in XML, so we swap them for safe codes
    private static String clean(String text) {
        return text.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
    }

    // Puts one small text file inside the ZIP
    private static void addFile(ZipOutputStream zip, String name, String content) throws IOException {
        zip.putNextEntry(new ZipEntry(name));
        zip.write(content.getBytes("UTF-8"));
        zip.closeEntry();
    }

    // ===== The fixed "paperwork" files every .xlsx needs (always the same) =====

    private static String contentTypes() {
        return "<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?>"
                + "<Types xmlns=\"http://schemas.openxmlformats.org/package/2006/content-types\">"
                + "<Default Extension=\"rels\" ContentType=\"application/vnd.openxmlformats-package.relationships+xml\"/>"
                + "<Default Extension=\"xml\" ContentType=\"application/xml\"/>"
                + "<Override PartName=\"/xl/workbook.xml\" ContentType=\"application/vnd.openxmlformats-officedocument.spreadsheetml.sheet.main+xml\"/>"
                + "<Override PartName=\"/xl/worksheets/sheet1.xml\" ContentType=\"application/vnd.openxmlformats-officedocument.spreadsheetml.worksheet+xml\"/>"
                + "<Override PartName=\"/xl/styles.xml\" ContentType=\"application/vnd.openxmlformats-officedocument.spreadsheetml.styles+xml\"/>"
                + "</Types>";
    }

    private static String rootRelationships() {
        return "<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?>"
                + "<Relationships xmlns=\"http://schemas.openxmlformats.org/package/2006/relationships\">"
                + "<Relationship Id=\"rId1\" Type=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships/officeDocument\" Target=\"xl/workbook.xml\"/>"
                + "</Relationships>";
    }

    private static String workbook() {
        return "<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?>"
                + "<workbook xmlns=\"http://schemas.openxmlformats.org/spreadsheetml/2006/main\""
                + " xmlns:r=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships\">"
                + "<sheets><sheet name=\"Timetable\" sheetId=\"1\" r:id=\"rId1\"/></sheets>"
                + "</workbook>";
    }

    private static String workbookRelationships() {
        return "<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?>"
                + "<Relationships xmlns=\"http://schemas.openxmlformats.org/package/2006/relationships\">"
                + "<Relationship Id=\"rId1\" Type=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships/worksheet\" Target=\"worksheets/sheet1.xml\"/>"
                + "<Relationship Id=\"rId2\" Type=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships/styles\" Target=\"styles.xml\"/>"
                + "</Relationships>";
    }

    private static String styles() {
        return "<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?>"
                + "<styleSheet xmlns=\"http://schemas.openxmlformats.org/spreadsheetml/2006/main\">"
                + "<fonts count=\"3\">"
                + "<font><sz val=\"11\"/><name val=\"Calibri\"/></font>"                 // 0: normal
                + "<font><b/><sz val=\"14\"/><name val=\"Calibri\"/></font>"             // 1: big bold title
                + "<font><b/><sz val=\"11\"/><name val=\"Calibri\"/></font>"             // 2: bold header
                + "</fonts>"
                + "<fills count=\"3\">"
                + "<fill><patternFill patternType=\"none\"/></fill>"
                + "<fill><patternFill patternType=\"gray125\"/></fill>"
                + "<fill><patternFill patternType=\"solid\"><fgColor rgb=\"FFD9E1F2\"/></patternFill></fill>"
                + "</fills>"
                + "<borders count=\"1\"><border/></borders>"
                + "<cellStyleXfs count=\"1\"><xf numFmtId=\"0\" fontId=\"0\" fillId=\"0\" borderId=\"0\"/></cellStyleXfs>"
                + "<cellXfs count=\"3\">"
                + "<xf numFmtId=\"0\" fontId=\"0\" fillId=\"0\" borderId=\"0\" xfId=\"0\"/>"
                + "<xf numFmtId=\"0\" fontId=\"1\" fillId=\"0\" borderId=\"0\" xfId=\"0\" applyFont=\"1\"/>"
                + "<xf numFmtId=\"0\" fontId=\"2\" fillId=\"2\" borderId=\"0\" xfId=\"0\" applyFont=\"1\" applyFill=\"1\"/>"
                + "</cellXfs>"
                + "<cellStyles count=\"1\"><cellStyle name=\"Normal\" xfId=\"0\" builtinId=\"0\"/></cellStyles>"
                + "</styleSheet>";
    }
}
