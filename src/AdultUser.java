class AdultUser implements LibraryUser{
    int age;
    String bookType;

    public AdultUser(int age, String bookType) {
        this.age = age;
        this.bookType = bookType;
    }

    @Override()
    public String registerAccount(){
        return this.age >= 12 ?
                "You have successfully registered under an Adult Account"
                :
                "Sorry, age must be greater than 12 to register as an adult";
    }

    @Override()
    public String requestBook(){
        return this.bookType.equals("Fiction") ?
                "Book Issued successfully, please return the book within 7 days"
                :
                "Oops, you are allowed to take only adult Fiction books";
    }

}
