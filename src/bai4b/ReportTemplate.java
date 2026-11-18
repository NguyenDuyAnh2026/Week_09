package bai4b;

import java.util.ArrayList;
import java.util.List;

public class ReportTemplate implements Cloneable {

    private String title;
    private String footer;
    private List<String> sections;

    public ReportTemplate(String title, String footer, List<String> sections) {
        this.title = title;
        this.footer = footer;
        this.sections = sections;
    }

    @Override
    public ReportTemplate clone() {
        try {
            // shallow copy truoc: title, footer la String bat bien nen an toan
            ReportTemplate copy = (ReportTemplate) super.clone();
            // deep copy: tao List moi de ban sao khong dung chung voi ban goc
            copy.sections = new ArrayList<>(this.sections);
            return copy;
        } catch (CloneNotSupportedException e) {
            // khong xay ra vi lop da implements Cloneable
            throw new AssertionError(e);
        }
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getFooter() {
        return footer;
    }

    public void setFooter(String footer) {
        this.footer = footer;
    }

    public List<String> getSections() {
        return sections;
    }

    public void addSection(String section) {
        sections.add(section);
    }

    public void print() {
        System.out.println("=== " + title + " ===");
        for (String s : sections) {
            System.out.println("- " + s);
        }
        System.out.println("(" + footer + ")");
        System.out.println();
    }
}