public class LibraryInterfaceDemo {

    public static void main(String[] args){
        KidUser k1 = new KidUser(10, "kids");
        KidUser k2 = new KidUser(18, "Fiction");

        AdultUser a1 = new AdultUser(5, "Kids");
        AdultUser a2 = new AdultUser(23, "Fiction");




        System.out.println(k1.registerAccount());
        System.out.println(k1.requestBook());

        System.out.println(k2.registerAccount());
        System.out.println(k2.requestBook());

        System.out.println(a1.registerAccount());
        System.out.println(a1.requestBook());

        System.out.println(a2.registerAccount());
        System.out.println(a2.requestBook());


    }
}
