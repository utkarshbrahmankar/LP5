import UppercaseModule.*;

class UppercaseImpl extends UppercasePOA {
    public String to_uppercase(String str) {
        return str.toUpperCase();
    }
}