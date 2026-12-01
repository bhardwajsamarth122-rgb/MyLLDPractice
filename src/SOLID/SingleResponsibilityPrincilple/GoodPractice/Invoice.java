package SOLID.SingleResponsibilityPrincilple.GoodPractice;

public class Invoice {
    private String email;
    private double sumtotal;

    public Invoice(String email, double sumtotal) {
        this.email = email;
        this.sumtotal = sumtotal;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public double getSumtotal() {
        return sumtotal;
    }

    public void setSumtotal(double sumtotal) {
        this.sumtotal = sumtotal;
    }
}
