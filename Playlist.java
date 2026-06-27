package SEM2.Week25;

import java.util.LinkedList;

public class Playlist {
    public static void main(String[] args)
    {
        LinkedList <String> Playlist=new LinkedList();
        Playlist.add("Bohemian Rhapsody");
        Playlist.add("Binding Lights");
        Playlist.add("Imagine");
        Playlist.addFirst("Billie Jean");
        Playlist.addLast("Rolling in the Deep");

        Playlist.remove(1);

        for(String s:Playlist){
            System.out.println(s);
        }
    }
}
