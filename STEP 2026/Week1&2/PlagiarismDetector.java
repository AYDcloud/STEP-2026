import java.util.*;

public class PlagiarismDetector {
    private final Map<String, Set<String>> ngramIndex = new HashMap<>();
    private final int N = 5;

    public void indexDocument(String docId, String content) {
        String[] words = content.split("\\s+");
        for (int i = 0; i <= words.length - N; i++) {
            String ngram = String.join(" ", Arrays.copyOfRange(words, i, i + N));
            ngramIndex.computeIfAbsent(ngram, k -> new HashSet<>()).add(docId);
        }
    }

    public Map<String, Integer> analyzeDocument(String docId, String content) {
        Map<String, Integer> similarityCount = new HashMap<>();
        String[] words = content.split("\\s+");

        for (int i = 0; i <= words.length - N; i++) {
            String ngram = String.join(" ", Arrays.copyOfRange(words, i, i + N));
            Set<String> docs = ngramIndex.getOrDefault(ngram, Collections.emptySet());
            for (String otherDoc : docs) {
                if (!otherDoc.equals(docId)) {
                    similarityCount.merge(otherDoc, 1, Integer::sum);
                }
            }
        }
        return similarityCount;
    }
}
