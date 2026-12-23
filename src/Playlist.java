public class Playlist
    {
        private final String name;
        private final Song[] songs;
        private int count;

        public Playlist(String name, int capacity){
            if (name == null || name.isBlank()) {
                this.name = "New playlist";
            }
            else {
                this.name = name;
            }
            if (capacity < 1) {
                this.songs = new Song[1];
            }
            else if (capacity > 100)
            {
                this.songs = new Song[100];
            }
            else {
                this.songs = new Song[capacity];
            }
            this.count = 0;
        }

        public String getName() {return this.name;}
        public int getCount() {return this.count;}
        public int getCapacity() {return this.songs.length;}

        public boolean add(Song s){
            if (s == null || count >= songs.length) return false;
            for (int i = 0; i < count; i++) {
                if (songs[i] == s) return false;
            }
            songs [count] = s;
            count++;
            return true;
        }

        public Song get(int index){
            if (index >= 0 && index < count) return songs [index];
            return null;
        }

        public Song remove(int index) {
            if (index < 0 || index >= count) return null;
            Song removed = songs[index];

            for (int i = index; i < count - 1; i++) {
                songs[i] = songs[i + 1];
            }
            songs[count - 1] = null;
            count--;

            return removed;
        }
        public boolean moveUp(int index){
            if (index < 1 || index >= count) return false;

            Song mUp = songs[index];
            songs[index] = songs[index - 1];
            songs[index - 1] = mUp;

            return  true;
        }

        public void playAll()
        {
            for (int i = 0; i < count; i++) {
                songs[i].play();
            }
        }

        public int totalSeconds()
        {
            int totalSeconds = 0;
            for (int i = 0; i < count; i++) {
                totalSeconds += songs[i].getSeconds();
            }
            return totalSeconds;
        }

        public Song mostPlayed()
        {
            if (count == 0) {
                return null;
            }
            Song mostPlayedSong = songs[0];

            for (int i = 1; i < count; i++) {
                if (mostPlayedSong.getPlays() < songs[i].getPlays())
                {
                    mostPlayedSong = songs[i];
                }
            }
            return mostPlayedSong;
        }

        public Song[] getSongs(){
            Song[] copy = new Song[count];
            for (int i = 0; i < count; i++)
            {
                copy[i] = songs[i];
            }
            return copy;
        }
        public void printReport() {
            System.out.println(this.toString());
            for (int i = 0; i < count; i++) {
                System.out.println((i + 1) + ". " + songs[i]);
            }
        }


        @Override
        public String toString() {
            int total = totalSeconds();
            int m = total / 60;
            int s = total % 60;
            return String.format("%s (%d/%d) - %d:%02d", name, count, songs.length, m, s);
        }
    }