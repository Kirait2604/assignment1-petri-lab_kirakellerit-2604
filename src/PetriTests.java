public class PetriTests {
    private static int passed = 0;
    private static int failed = 0;
    private static void check(String name, boolean condition){
        if (condition){ passed++; System.out.println("PASS " + name);}
        else{ failed++; System.out.println("FAIL " + name);}
    }
    public static void main(String[] args){
        Microbe bob = new Microbe("Bob", "E.coli", 90, 2.0);
        check("constructor sets name", bob.getName().equals("Bob"));
        Microbe daughter = bob.divide();
        check("divide returns a daughter", daughter !=null);
        check("parent energy is halved after divide", bob.getEnergy() == 45);
        check("daughter name is Bob-g2", daughter.getName().equals("Bob-g2"));
        Microbe eater = new Microbe("Eater", "E.coli", 50, 1.0);
        eater.eat(20);
        check("eat adds energy", eater.getEnergy() == 70);




        PetriDish dish = new PetriDish("Lab", 5);
        dish.add(new Microbe("A", "E.coli", 85, 1.0));
        int born = dish.tick();
        check("tick adds one daughter", born == 1);
        check("dish has 2 microbes after tick", dish.getCount() == 2);


        Microbe bad = new Microbe(" ", null, 500, -3);
        check("blank name becomes microbe", bad.getName().equals("microbe"));
        check("null species becomes unknown", bad.getSpecies().equals("unknown"));
        check("energy 500 becomes 50", bad.getEnergy() == 50);
        check("size -3 becomes 1.0", bad.getSize()== 1.0);
        check("setSize rejects NaN",!bad.setSize(Double.NaN));
        check("add(null) returns false", !dish.add(null));
        check("capacity 0 becomes 10", new PetriDish(" ", 0).getCapacity() == 10);


        System.out.println("passed=" + passed + " failed=" + failed);
    }
}
