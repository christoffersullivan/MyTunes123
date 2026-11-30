package dk.easv.mytunes.GUI.Model;

import dk.easv.mytunes.BE.Song;
import dk.easv.mytunes.BLL.SongManager;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;

import java.io.File;
import java.io.IOException;

/*
Song model sends data to the BLL SongManager layer
 */
public class SongModel {

    private SongManager songManager;
    private ObservableList<Song> songsToBeViewed;
    private FilteredList<Song> filteredList;

    public SongModel() throws Exception {
        songManager = new SongManager();
        songsToBeViewed = FXCollections.observableArrayList();
        songsToBeViewed.addAll(songManager.getAllSongs());
        filteredList = new FilteredList<>(songsToBeViewed);
    }

    /*
    Song filter
     */
    public FilteredList<Song> getObservableSongs() {
        return filteredList;
    }

    /*
    Getter for list of songs
     */
    public ObservableList<Song> getAllSongs() {
        return songsToBeViewed;
    }

    public Song createSong(Song newSong) throws Exception {
        Song created = songManager.createSong(newSong);
        songsToBeViewed.add(created);
        return created;
    }

    /*
    Checks song Id and updates accordingly
     */
    public void updateSong(Song updatedSong) throws Exception {

        songManager.updateSong(updatedSong);

        for (int i = 0; i < songsToBeViewed.size(); i++) {
            if (songsToBeViewed.get(i).getId() == updatedSong.getId()) {
                songsToBeViewed.set(i, updatedSong);
                break;
            }
        }
    }

    public void deleteSong(Song selectedSong) throws Exception {
        songManager.deleteSong(selectedSong);
        songsToBeViewed.remove(selectedSong);
    }

    /*
    Copies song in to the music folder
     */
    public String importSongFile(File file) throws IOException {
        return songManager.importSongFile(file);
    }

    /*
    filters songs that match the query
     */
    public void filter(String query) {
        filteredList.setPredicate(song -> SongManager.matchesFilter(song, query));
    }

    /*
    Clears filter and shows all songs again
     */
    public void clearFilter() {
        filteredList.setPredicate(null);
    }
}
