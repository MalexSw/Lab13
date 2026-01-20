package lib;

public final class Film extends LibraryItem {

    private final String genre;
    private final String director;
    private final int year;
    private final int runtimeMinutes;
    private final String rating;

    public Film(int libraryId, String title, String genre, String director, int year, int runtimeMinutes,
            String rating) {
        super(libraryId, title, 5.0, 2, 2);
        this.genre = genre;
        this.director = director;
        this.year = year;
        this.runtimeMinutes = runtimeMinutes;
        this.rating = rating;
    }

    public String getGenre() {
        return genre;
    }

    public String getDirector() {
        return director;
    }

    public int getYear() {
        return year;
    }

    public int getRuntimeMinutes() {
        return runtimeMinutes;
    }

    public String getRating() {
        return rating;
    }

    @Override
    protected int getSortYear() {
        return year;
    }

    @Override
    public boolean matches(String keyword) {
        return super.matches(keyword)
                || matchesField(genre, keyword)
                || matchesField(director, keyword)
                || matchesField(rating, keyword);
    }

    @Override
    public ItemType getType() {
        return ItemType.FILM;
    }
}
