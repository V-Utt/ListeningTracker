package services;
import models.Album;
import utilities.FileManager;
import java.util.ArrayList;

public class AlbumManager {
    private ArrayList<Album> albums;

    public AlbumManager() {
        albums = FileManager.load();
    }

    public ArrayList<Album> getAlbums() {
        return albums;
    }
    
    // addAlbum first checks if an album of the same id exists, and if it doesnt adds into the stored arraylist of albums
    // It uses id since albums can share the same properties like title and artist. 
    // Uses save function from fileManager for perma storage. 
    public boolean addAlbum(Album album) {
        for (int i = 0; i < albums.size(); i++) {
            if (albums.get(i).getId().equals(album.getId())) {
                return false;
            }
        }

        albums.add(album);
        FileManager.save(albums);
        return true;
    }
    
    // removeAlbum removes album from the user's list (arraylist) 
    // Again, it uses id since albums can share the same properties like title and artist.
    public boolean removeAlbum(String id) {
        for (int i = 0; i < albums.size(); i++) {
            if (albums.get(i).getId().equals(id)) {
                albums.remove(i);
                FileManager.save(albums);
                return true;
            }
        }
        return false;
    }

    public void updateRating(String id, int rating) {
        for (int i = 0; i < albums.size(); i++) {
            if (albums.get(i).getId().equals(id)) {
                albums.get(i).setRating(rating);
                FileManager.save(albums);
                return;
            }
        }
    }

    public void updateUserStat(String id, String userStat) {
        for (int i = 0; i < albums.size(); i++) {
            if (albums.get(i).getId().equals(id)) {
                albums.get(i).setUserStat(userStat);
                FileManager.save(albums);
                return;
            }
        }
    }
}
