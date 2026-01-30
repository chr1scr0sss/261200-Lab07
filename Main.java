public class Main {
    public static void main(String[] args) {

        Character myHeroAC = new Character();

        myHeroAC.swingSword();
        myHeroAC.swingSword();
        myHeroAC.swingSword();
        myHeroAC.swingSword();
        myHeroAC.swingSword();

        System.out.println("-----------------------------------------------");


        myHeroAC.takeDamage(30);
        myHeroAC.takeDamage(50);
        myHeroAC.takeDamage(20);

        System.out.println("-----------------------------------------------");

        myHeroAC.rest();

        System.out.println("Character's health: " + myHeroAC.getHealth() + ", stamina: " + myHeroAC.getStamina() + ".");
    }
}
