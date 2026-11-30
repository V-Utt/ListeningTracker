# ListeningTracker

Java Swing app that runs locally. It allows you to search through music albums, E.Ps and collections of the sort, and permanently track and save listening progress through saving it into a collection. 

# Problem Statement

With the significant increase in music releases from the onset of the streaming era, people often drown in, and forget all the albums they listenend to over a long period of time. ListeningTracker helps to combat this issue by creating a permanent list of albums and projects that a user can revisit over the course of time. 

# How It Works

Via a Java Swing interface, a user searches for an album, project, or artist in the search field and then search results are displayed through the musicbrainz api, which out of the results, the user can select a certain result and add it to their collection. In the collection displayed at the bottom, the user can edit the score and listening status, and it auto saves and stays there permanently as an entry in the data.txt file. The user can also choose to remove an entry.  

# Tech Stack

Java
Java Swing
Apache Maven + Maven shade plugin
musicbrainz api

# step-by-step setup instructions

Install jdk 17 at least
Install Apache Maven 3.9 at least

Clone the repo: 
git clone https://github.com/V-Utt/ListeningTracker.git

Then:
cd ListeningTracker

run: mvn clean package

To run app, run: java -jar target/ListeningTracker-1.0.jar 
OR 
go to target folder and find the jar file in there and run it by opening the file instead.

# Roadmap

- [x] Build the ui with Java Swing.
- [x] Search album release groups using musicbrainz api.
- [x] Display user's collection as a table.
- [x] Edit an album's rating and listening status.
- [x] Remove an album from the collection.
- [x] Create Search Bar (Scheduled Feature)
- [x] Display album search results with title, artist, and year.
- [x] Add a selected search result to the personal collection.
- [x] Permanently store the collection locally and reload it when the app starts.
- [x] Package the application as an executable jar using maven shade. 
- [ ] Improve showing the error messages for api or network failures.
- [ ] Add sorting and filtering options for the collection.
- [ ] Improve the ui. 
