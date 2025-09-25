package src;
import java.util.*;

public class Main {
    public static void main(String[] args) {

        Folder folder1 = new Folder() {
            public String getName() { return "Docs"; }
            public String getSize() { return "SMALL"; }
        };

        Folder folder2 = new Folder() {
            public String getName() { return "Images"; }
            public String getSize() { return "MEDIUM"; }
        };

        Folder folder3 = new Folder() {
            public String getName() { return "Videos"; }
            public String getSize() { return "LARGE"; }
        };

        MultiFolder projectFolder = new MultiFolder() {
            public String getName() { return "Project"; }
            public String getSize() { return "LARGE"; }
            public List<Folder> getFolders() { return Arrays.asList(folder1, folder2); }
        };

        FileCabinet cabinet = new FileCabinet(Arrays.asList(projectFolder, folder3));

        System.out.println("Wyszukiwanie folderu o nazwie 'Docs':");
        Optional<Folder> found = cabinet.findFolderByName("Docs");
        System.out.println(found.isPresent() ? "Znaleziono: " + found.get().getName() : "Nie znaleziono");

        System.out.println("\nWyszukiwanie folderow o rozmiarze LARGE:");
        List<Folder> largeFolders = cabinet.findFoldersBySize("LARGE");
        for (Folder f : largeFolders) {
            System.out.println(f.getName());
        }

        System.out.println("\nLaczna liczba folderow: " + cabinet.count());

        System.out.println("\nStruktura:");
        cabinet.printStructure();
    }
}
