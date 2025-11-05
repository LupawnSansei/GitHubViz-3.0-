package com.beginsecure;

public class Delegate implements Runnable {

    private String url;

    public Delegate(String url) {
        this.url = url;
    }

    @Override
    public void run() {
        Blackboard.getInstance().clear();
        try {

            String token = System.getenv("token"); // e.g., "ghp_XXXXXXXX"
            GitHubHandler gh = new GitHubHandler(token == null ? "" : token);

            java.util.List<String> allFromUrl = gh.listFilesRecursive(url);
            for (String path : allFromUrl) {
                if (path.endsWith(".java")) {
                    String content = gh.getFileContentFromUrl(convertToBlobUrl(url, path));
                    System.out.println("Content of " + path + ":");
                    int lines = countLines(content);
                    Square square = new Square(path, lines);
                    Blackboard.getInstance().addSquare(square);
                }
            }
            Blackboard.getInstance().setReady();
            Thread.sleep(1000);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private int countLines(String content) {
        if (content == null || content.isEmpty()) return 0;
        int count = 0;
        for (String line : content.split("\\r?\\n")) {
            if (!line.trim().isEmpty()) {
                count++;
            }
        }
        return count;
    }

    private String convertToBlobUrl(String url, String path) {
        GitHubHandler.RepoRef ref = GitHubHandler.RepoRef.fromUrl(url);
        StringBuilder sb = new StringBuilder();
        // We'll generate a raw file URL; either form works for GitHub.
        sb.append("https://raw.githubusercontent.com/")
          .append(ref.owner).append("/").append(ref.repo).append("/")
          .append(ref.branch).append("/")
          .append(path);
        return sb.toString();
    }
}