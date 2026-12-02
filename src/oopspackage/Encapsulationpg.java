
package oopspackage;

public class Encapsulationpg {

    private int stAge;
    private int stId;
    private String stName;

    public int getstAge() {
        return stAge;
    }

    public void setstAge(int stAge) {
        this.stAge = stAge;
    }

    public int getstId() {
        return stId;
    }

    public void setstId(int stId) {
        this.stId = stId;
    }

    public String getstName() {
        return stName;
    }

    public void setstName(String stName) {
        this.stName = stName;
    }

    public static void main(String[] args) {

        Encapsulationpg obj = new Encapsulationpg();

        obj.setstAge(21);
        obj.setstId(101);
        obj.setstName("Anu");

        System.out.println("Student Age: " + obj.getstAge());
        System.out.println("Student ID: " + obj.getstId());
        System.out.println("Student Name: " + obj.getstName());
    }
}
