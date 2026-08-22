package com.ai.rag.integration;

import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.document.Document;
import org.springframework.ai.reader.tika.TikaDocumentReader;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import java.io.File;
import java.util.List;

@Service
public class DocumentLoaderService {

    private static final Logger logger = LoggerFactory.getLogger(DocumentLoaderService.class);

    private final VectorStore vectorStore;
    private final TokenTextSplitter textSplitter;

    @Value("classpath:pdf/spring-boot-reference.pdf")
    private Resource documentResource;

    @Value("/tmp/rag-vectorstore.json")
    private String vectorStorePath;

    public DocumentLoaderService(VectorStore vectorStore) {
        this.vectorStore = vectorStore;
        this.textSplitter = new TokenTextSplitter(500, 100,5,1000,true);
    }

    @PostConstruct
    public void loadDocuments(){
        File vectorStoreFile = new File(vectorStorePath);

        if(vectorStoreFile.exists()){
            logger.info("Vector store already exists at {}. Skipping document loading.", vectorStorePath);
            return;
        }

        try{
            logger.info("Loading documents from: {}", documentResource.getURI());

            //Read documents using Tika
            TikaDocumentReader documentReader = new TikaDocumentReader(documentResource);
            List<Document> documents = documentReader.get();

            logger.info("Loaded {} documents", documents.size());

            //Split documents into smaller chunks
            List<Document> splitDocuments = textSplitter.apply(documents);

            logger.info("Split into {} chunks", splitDocuments.size());

            //Add documents to vector store
            vectorStore.add(splitDocuments);

            logger.info("Successfully loaded documents into vector store");



        }
        catch(Exception e){
            logger.error("Failed to load documents: {}", e.getMessage());
            throw new RuntimeException("Failed to load documents", e);
        }
    }
}
