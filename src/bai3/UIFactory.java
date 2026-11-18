package bai3;

public interface UIFactory {

    // tao nut bam thuoc dong san pham cua factory nay
    Button createButton();

    // tao o chon thuoc dong san pham cua factory nay
    Checkbox createCheckbox();
}
