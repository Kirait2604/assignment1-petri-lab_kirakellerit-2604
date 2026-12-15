public class Main {
    public static void main(String[] args) {
                Microbe invalid = new Microbe("", "E.coli", 500, -3);
                System.out.println("Invalid input: " + invalid);


                PetriDish dish = new PetriDish("Dish A", 12);
                dish.add(new Microbe("Kira", "E.coli", 75, 1.0));
                dish.add(new Microbe("Alua", "Bacillus", 65, 1.5));
                dish.add(new Microbe("Lika", "E.coli", 40, 2.0));
                dish.add(new Microbe("Mark", "Coccus", 25, 0.6));
                dish.add(new Microbe("Sofa", "Bacillus", 85, 3.0));
                dish.add(new Microbe("Olga", "Coccus", 20, 4.0));
                dish.printReport();



                for (int t = 1; t <= 8; t++) {
                    if (t <= 2) {
                        dish.feedAll(20);
                    }
                    int born = dish.tick();
                    System.out.println("Born: " + born);
                    dish.printReport();

                    int removed = dish.removeDead();
                    System.out.println("Removed dead: " + removed);
                }




                System.out.println();
                System.out.println(dish);
                System.out.println("Strongest: " + dish.strongest());
                System.out.println("Average energy: " + String.format("%.1f", dish.averageEnergy()));
            }
        }