public class NovelTest {
    public static void main(String[] args) {
        Novel book1 = new Novel(12345, "The Great Adventure", "John Doe", 19.99);
        book1.display();

        Novel book2 = new Novel();
        book2.setISBN(67890);
        book2.setTitle("Mystery of the Night");
        book2.setAuthor("Jane Smith");
        book2.setPrice(15.49);
        book2.display();
    } // closes main
}
