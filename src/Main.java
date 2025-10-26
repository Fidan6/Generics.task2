import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        PrinterService printer = new PrinterService();

        List<Invoice> invoices = new ArrayList<>();

        List<Report> reports = new ArrayList<>();

        List<Certificate> certificates = new ArrayList<>();

        System.out.println("Invoices:");
        invoices.add(new Invoice(250.50, "INV001"));
        invoices.add(new Invoice(430.75, "INV002"));


        System.out.println("\nReports:");
        reports.add(new Report(50, "Annual Report"));
        reports.add(new Report(30, "Financial Report"));


        System.out.println("\nCertificates:");
        certificates.add(new Certificate("Fidan", "Java Programming"));
        certificates.add(new Certificate("Elvin", "Data Science"));





    }
    }
