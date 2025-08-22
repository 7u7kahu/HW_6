public class HW_6 {
    public static void main(String[] args) {
        // Создаем босса
        Weapon bossWeapon = new Weapon(WeaponType.SWORD, "Excalibur");
        Boss boss = new Boss(1000, 80, bossWeapon);
        boss.printInfo();

        System.out.println("Skeletons");
        Weapon bow = new Weapon(WeaponType.MAGIC_GUN, "Dark Gun");
        Skeleton skeleton1 = new Skeleton(300, 40, bow, 25);

        Weapon bow2 = new Weapon(WeaponType.MAGIC_GUN, "Mega Gun");
        Skeleton skeleton2 = new Skeleton(280, 35, bow2, 18);

        skeleton1.printInfo();
        System.out.println();
        skeleton2.printInfo();
    }

}
