package Library_management_system;



public class main {
    public static void main(String[] args) {
        Author Valmiki =new Author("Valmiki");
        EBook Ramayana = new EBook("Ramayana", Valmiki, "PDF");
        Reader Nithin = new Reader("Nithin",Ramayana);
        Nithin.readBook(Ramayana);
        System.out.println("File format of "+Ramayana.title+" is :");
        System.out.println(Ramayana.fileFormat);

        Author Vyasa = new Author("Vyasa");
        EBook Mahabharatha = new EBook("Mahabharatha", Vyasa, "PDF");
        Reader Nishanth = new Reader("Nishanth", Mahabharatha);
        Nishanth.readBook(Mahabharatha);
        System.out.println("File format of "+Mahabharatha.title+" is :");
        System.out.println(Mahabharatha.fileFormat);
 

        Readingclub BengaluruClub = new Readingclub("Bengaluru Reading Club");
        BengaluruClub.addReaders(Nishanth);
        BengaluruClub.addReaders(Nithin);

        System.out.println("In a Reading club name is :"+BengaluruClub.clubName);
        for(var reader : BengaluruClub.Readers){
            System.out.println(reader.name+" has subcribed to the reading club");
            System.out.println("And read the book of name "+reader.Which_Book_read_reader.title);
        }




    }
}
