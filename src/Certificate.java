public class Certificate {
    private String name;
    private String course;



    public Certificate(String course, String name) {
        this.course = course;
        this.name = name;
    }

    @Override
    public String toString() {
        return "Certificate{" +
                "course='" + course + '\'' +
                ", name='" + name + '\'' +
                '}';
    }
}
