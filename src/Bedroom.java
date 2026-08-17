public class Bedroom {
    private String name;
    private Bed bed;
    private Ceiling ceiling;
    private Lamp lamp;
    private Wall wall1;
    private Wall wall2;
    private Wall wall3;
    private Wall wall4;

    public Bedroom(String name){
        this.name = name;
        bed = new Bed("Modern" , 4 , 3 , 2 , 1);
        ceiling = new Ceiling(10 , 4);
        lamp = new Lamp("modern" , true , 5);
        wall1 = new Wall("North");
        wall2 = new Wall("East");
        wall3 = new Wall("West");
        wall4 = new Wall("South");
    }

    public void makeBed(){
        System.out.println("....Calling make bed");
        bed.make();
    }

    public Lamp getLamp(){
        return lamp;
    }

    public Bed getBed() {
        return bed;
    }

    public Ceiling getCeiling() {
        return ceiling;
    }

    public Wall getWall1() {
        return wall1;
    }

    public Wall getWall2() {
        return wall2;
    }

    public Wall getWall3() {
        return wall3;
    }

    public Wall getWall4() {
        return wall4;
    }

    @Override
    public String toString() {
        return "Bedroom{" +
                "name='" + name + '\'' +
                ", bed=" + bed +
                ", ceiling=" + ceiling +
                ", lamp=" + lamp +
                ", wall1=" + wall1 +
                ", wall2=" + wall2 +
                ", wall3=" + wall3 +
                ", wall4=" + wall4 +
                '}';
    }
}
