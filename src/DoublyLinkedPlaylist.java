public class DoublyLinkedPlaylist {
    private Song head;
    private Song tail;
    private Song current;

    public DoublyLinkedPlaylist(){
        head = tail = current = null;
    }

    public void addSong(String title){
        Song newSong = new Song(title);

        if(head == null){
            head = current = tail = newSong;
            return;
        }
        tail.next = newSong;
        newSong.previous = tail;
        tail = newSong;
    }

    public void nextSong(){
        if(current != null && current.next != null){
            current = current.next;
            System.out.println("Now playing: " + "\t" + current.title);
        }
        System.out.println("End of the playlist. ");
    }

    public void previousSong(){
        if(current != null && current.previous != null){
            current = current.previous;
            System.out.println("Now playing " + "\t" + current.title);
        }
        System.out.println("Start of the playlist. ");
    }

    public void printPlaylist(){
        Song temp = head;
        System.out.println("Playlist: ");

        while(temp != null){
            System.out.print(temp.title + "<->");
            temp = temp.next;
        }
        System.out.println("END");
    }

    public void removeCurrent(){
        if(current == null) return;
        System.out.println("Removing: " + current.title);
        if(current.previous != null)
            current.previous.next =current.next;
        else
            head = current.next;
        if(current.next != null)
            current.next.previous = current.next;
        else
            tail = current.previous;
        current = current.next!= null ? current.next : head;

    }


}
