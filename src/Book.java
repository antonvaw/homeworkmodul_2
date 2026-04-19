public class Book {
    private String title;
    private String author;
    private Integer numberPages;
    private Integer yearRelease;

    public Book(String title, String author, Integer numberPages, Integer yearRelease) {
        this.title = title;
        this.author = author;
        this.numberPages = numberPages;
        this.yearRelease = yearRelease;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public Integer getNumberPages() {
        return numberPages;
    }

    public Integer getYearRelease() {
        return yearRelease;
    }

    @Override
    public String toString() {
        return "Book: " +
                "title " + title +
                ", author " + author +
                ", numberPages " + numberPages +
                ", yearRelease " + yearRelease + "}";
    }
}
