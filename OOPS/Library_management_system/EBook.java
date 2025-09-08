package Library_management_system;

//PDF, DOCX, TXT etc
class EBook extends Book {
    String fileFormat;
    EBook(String title, Author author, String fileFormat){
       super(title, author);
       this.fileFormat =fileFormat;

    }
}
