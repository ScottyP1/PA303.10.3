class KidUser implements LibraryUser{
    int age;
    String bookType;

    public KidUser(int age, String bookType) {
        this.age = age;
        this.bookType = bookType;
    }


    @Override()
    public String registerAccount(){
        return this.age <= 11 ?
                "You have successfully registered under a Kids Account."
                :
                "Sorry, age must be less than 12 to register as a kid.";
    }

    @Override()
    public String requestBook(){
        return this.bookType.equals("Kids") ?
                "Book issued successfully, please return the book within 10 days"
                :
                "Oops, you are allowed to take only kids books";
    }


}
