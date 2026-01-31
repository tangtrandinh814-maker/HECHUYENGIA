/**
 * Lớp Fact - Đại diện cho một sự kiện trong cơ sở tri thức
 * Được sử dụng để lưu trữ thông tin về người dùng
 */
public class Fact {
    private String attribute;  // Thuộc tính (ví dụ: "sở thích")
    private String value;      // Giá trị (ví dụ: "toán học")

    public Fact(String attribute, String value) {
        this.attribute = attribute;
        this.value = value;
    }

    public String getAttribute() { 
        return attribute; 
    }

    public String getValue() { 
        return value; 
    }

    @Override
    public String toString() {
        return attribute + " = " + value;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Fact fact = (Fact) obj;
        return attribute.equals(fact.attribute) && value.equals(fact.value);
    }

    @Override
    public int hashCode() {
        return attribute.hashCode() + value.hashCode();
    }
}