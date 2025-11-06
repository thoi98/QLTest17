package com.test;

import java.util.ArrayList;
import java.util.List;
import org.apache.lucene.analysis.standard.StandardAnalyzer;
import org.apache.lucene.document.Document;
import org.apache.lucene.document.Field;
import org.apache.lucene.document.TextField;
import org.apache.lucene.index.DirectoryReader;
import org.apache.lucene.index.IndexWriter;
import org.apache.lucene.index.IndexWriterConfig;
import org.apache.lucene.index.StoredFields;
import org.apache.lucene.queryparser.classic.QueryParser;
import org.apache.lucene.search.IndexSearcher;
import org.apache.lucene.search.Query;
import org.apache.lucene.search.TopDocs;
import org.apache.lucene.store.ByteBuffersDirectory;
import org.apache.lucene.store.Directory;

public class LuceneInMemory {
    private final Directory directory = new ByteBuffersDirectory();

    private final StandardAnalyzer analyzer = new StandardAnalyzer();

    // Build the in-memory index
    public void buildIndex(List<String> texts) throws Exception {
        IndexWriterConfig config = new IndexWriterConfig(analyzer);
        try (IndexWriter writer = new IndexWriter(directory, config)) {
            for (String text : texts) {
                Document doc = new Document();
                doc.add(new TextField("content", text, Field.Store.YES));
                writer.addDocument(doc);
            }
        }
    }

    // Search the index
    public List<String> search(String q) throws Exception {
        QueryParser parser = new QueryParser("content", analyzer);
        Query query = parser.parse(q);

        try (DirectoryReader reader = DirectoryReader.open(directory)) {
            IndexSearcher searcher = new IndexSearcher(reader);
            TopDocs hits = searcher.search(query, 10);
            StoredFields storedFields = reader.storedFields();

            List<String> results = new ArrayList<>();
            for (var sd : hits.scoreDocs) {
                Document d = storedFields.document(sd.doc);
                results.add(d.get("content"));
            }
            return results;
        }
    }

    public static void main(String[] args) throws Exception {
        List<String> data = List.of("The quick brown fox", "Jumps over the lazy dog", "Full‑text search with Lucene", "Another example entry");

        LuceneInMemory im = new LuceneInMemory();
        im.buildIndex(data);

        var hits = im.search("fox OR lazy");
        hits.forEach(System.out::println);
    }
}
