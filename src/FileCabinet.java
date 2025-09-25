package src;
import java.util.*;

public class FileCabinet implements Cabinet {

    private List<Folder> folders;

    public FileCabinet(List<Folder> folders) {
        this.folders = folders != null ? folders : new ArrayList<Folder>();
    }

    @Override
    public Optional<Folder> findFolderByName(String name) {
        for (Folder folder : folders) {
            Optional<Folder> found = findByNameRecursive(folder, name);
            if (found.isPresent()) return found;
        }
        return Optional.empty();
    }

    private Optional<Folder> findByNameRecursive(Folder folder, String name) {
        if (folder.getName().equalsIgnoreCase(name)) {
            return Optional.of(folder);
        }
        if (folder instanceof MultiFolder) {
            MultiFolder multi = (MultiFolder) folder;
            for (Folder f : multi.getFolders()) {
                Optional<Folder> found = findByNameRecursive(f, name);
                if (found.isPresent()) return found;
            }
        }
        return Optional.empty();
    }

    @Override
    public List<Folder> findFoldersBySize(String size) {
        List<Folder> result = new ArrayList<Folder>();
        for (Folder folder : folders) {
            findBySizeRecursive(folder, size, result);
        }
        return result;
    }

    private void findBySizeRecursive(Folder folder, String size, List<Folder> result) {
        if (folder.getSize().equalsIgnoreCase(size)) {
            result.add(folder);
        }
        if (folder instanceof MultiFolder) {
            MultiFolder multi = (MultiFolder) folder;
            for (Folder f : multi.getFolders()) {
                findBySizeRecursive(f, size, result);
            }
        }
    }

    @Override
    public int count() {
        int total = 0;
        for (Folder folder : folders) {
            total += countRecursive(folder);
        }
        return total;
    }

    private int countRecursive(Folder folder) {
        int total = 1; 
        if (folder instanceof MultiFolder) {
            MultiFolder multi = (MultiFolder) folder;
            for (Folder f : multi.getFolders()) {
                total += countRecursive(f);
            }
        }
        return total;
    }

    public void printStructure() {
        for (Folder folder : folders) {
            printFolder(folder, 0);
        }
    }

    private void printFolder(Folder folder, int level) {
        System.out.println(repeat("  ", level) + "- " + folder.getName() + " [" + folder.getSize() + "]");
        if (folder instanceof MultiFolder) {
            MultiFolder multi = (MultiFolder) folder;
            for (Folder f : multi.getFolders()) {
                printFolder(f, level + 1);
            }
        }
    }

    private String repeat(String s, int count) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < count; i++) {
            sb.append(s);
        }
        return sb.toString();
    }
}
