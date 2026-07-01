package Singleton.first;

public class PathToFiles {
    private String path;

    public PathToFiles(String path) {
        this.path = path;
    }

    public String getPath() {
        return path;
    }

    @Override
    public String toString() {
        return "PathToFiles{" +
                "path='" + path + '\'' +
                '}';
    }
}
