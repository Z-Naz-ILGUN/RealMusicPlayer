public class Song {
    String title;
    Song next;
    Song previous;

    public Song(String title){
        this.title = title;
        this.next = null;
        this.previous = null;
    }

}
