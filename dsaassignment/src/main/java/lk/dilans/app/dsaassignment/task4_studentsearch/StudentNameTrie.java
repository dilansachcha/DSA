package lk.dilans.app.dsaassignment.task4_studentsearch;

public class StudentNameTrie {
    private final TrieNode root;

    public StudentNameTrie() {
        root = new TrieNode();
    }

    private String normalizeName(String name) {
        if (name == null) {
            return "";
        }
        return name.trim().toLowerCase();
    }

    public void trieInsert(Student student) {
        String key = normalizeName(student.name);
        TrieNode current = root;

        for (int i = 0; i < key.length(); i++) {
            char character = key.charAt(i);
            int index;

            if (character < 0 || character >= 256) {
                index = 0;
            } else {
                index = (int) character;
            }

            if (current.children[index] == null) {
                current.children[index] = new TrieNode();
            }

            current = current.children[index];
        }

        current.isEnd = true;
        current.studentRef = student;
    }

    public void trieSearchPrefixAndPrint(String prefix) {
        String key = normalizeName(prefix);
        TrieNode current = root;

        for (int i = 0; i < key.length(); i++) {
            char character = key.charAt(i);
            int index;

            if (character < 0 || character >= 256) {
                index = 0;
            } else {
                index = (int) character;
            }

            if (current.children[index] == null) {
                System.out.println("No students found");
                return;
            }

            current = current.children[index];
        }

        boolean foundAny = collectAndPrint(current);
        if (!foundAny) {
            System.out.println("No students found");
        }
    }

    public void removeByName(String name) {
        String key = normalizeName(name);
        TrieNode current = root;

        for (int i = 0; i < key.length(); i++) {
            char character = key.charAt(i);
            int index;

            if (character < 0 || character >= 256) {
                index = 0;
            } else {
                index = (int) character;
            }

            if (current.children[index] == null) {
                return;
            }

            current = current.children[index];
        }

        current.isEnd = false;
        current.studentRef = null;
    }

    private boolean collectAndPrint(TrieNode node) {
        if (node == null) {
            return false;
        }

        boolean found = false;

        if (node.isEnd && node.studentRef != null) {
            System.out.println(node.studentRef);
            found = true;
        }

        for (int i = 0; i < node.children.length; i++) {
            if (node.children[i] != null) {
                if (collectAndPrint(node.children[i])) {
                    found = true;
                }
            }
        }

        return found;
    }

    private static class TrieNode {
        TrieNode[] children;
        boolean isEnd;
        Student studentRef;

        TrieNode() {
            children = new TrieNode[256]; //indexed by char code
            isEnd = false;
            studentRef = null;
        }
    }
}
