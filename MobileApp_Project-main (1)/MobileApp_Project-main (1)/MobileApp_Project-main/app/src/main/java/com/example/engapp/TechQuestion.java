package com.example.engapp;

import java.util.Arrays;
import java.util.List;

public class TechQuestion {
    private String id;
    private String question;
    private String topic;
    private List<String> expectedKeywords;
    private String sampleAnswer;

    public TechQuestion(String id, String question, String topic, List<String> expectedKeywords, String sampleAnswer) {
        this.id = id;
        this.question = question;
        this.topic = topic;
        this.expectedKeywords = expectedKeywords;
        this.sampleAnswer = sampleAnswer;
    }

    // Getters
    public String getId() { return id; }
    public String getQuestion() { return question; }
    public String getTopic() { return topic; }
    public List<String> getExpectedKeywords() { return expectedKeywords; }
    public String getSampleAnswer() { return sampleAnswer; }

    // Static list of all tech questions
    public static List<TechQuestion> getAllQuestions() {
        return Arrays.asList(
            new TechQuestion(
                "1",
                "Explain what a REST API is.",
                "REST API",
                Arrays.asList("rest", "api", "http", "endpoint", "request", "response", "get", "post", "put", "delete", "resource", "stateless", "json", "xml", "client", "server"),
                "A REST API (Representational State Transfer Application Programming Interface) is an architectural style for building web services. It uses HTTP methods like GET, POST, PUT, and DELETE to perform operations on resources. REST APIs are stateless, meaning each request contains all the information needed to process it. Data is typically exchanged in JSON or XML format between client and server."
            ),
            new TechQuestion(
                "2",
                "Explain what cache is and how it helps performance.",
                "Cache",
                Arrays.asList("cache", "memory", "storage", "fast", "performance", "hit", "miss", "latency", "data", "temporary", "speed", "load", "redis", "memcached"),
                "Cache is a temporary storage layer that stores frequently accessed data for quick retrieval. It improves performance by reducing the need to fetch data from slower storage sources like databases. When data is found in cache (cache hit), it's returned quickly. When not found (cache miss), the system fetches from the original source and may store it in cache. Common caching solutions include Redis and Memcached."
            ),
            new TechQuestion(
                "3",
                "Explain the principles of OOP (Object-Oriented Programming).",
                "OOP",
                Arrays.asList("oop", "object", "class", "encapsulation", "inheritance", "polymorphism", "abstraction", "method", "attribute", "property", "instance", "constructor", "interface"),
                "OOP (Object-Oriented Programming) has four main principles: 1) Encapsulation - bundling data and methods that operate on that data within a class, hiding internal details. 2) Inheritance - allowing a class to inherit properties and methods from a parent class. 3) Polymorphism - ability of objects to take multiple forms, same method behaving differently. 4) Abstraction - hiding complex implementation details and showing only necessary features."
            ),
            new TechQuestion(
                "4",
                "Explain threading and concurrency.",
                "Threading",
                Arrays.asList("thread", "process", "concurrent", "parallel", "synchronization", "lock", "mutex", "deadlock", "race condition", "async", "await", "multithreading", "cpu", "core"),
                "Threading allows multiple sequences of instructions to run concurrently within a single process. Each thread shares the same memory space but has its own execution stack. Concurrency is about dealing with multiple tasks at once, while parallelism is about executing multiple tasks simultaneously. Key challenges include race conditions, deadlocks, and the need for synchronization using locks or mutexes."
            ),
            new TechQuestion(
                "5",
                "Explain what an index is in databases.",
                "Database Index",
                Arrays.asList("index", "database", "query", "performance", "search", "b-tree", "hash", "primary", "secondary", "unique", "composite", "table", "column", "speed"),
                "A database index is a data structure that improves the speed of data retrieval operations on a table. It works like a book's index, allowing the database to find data without scanning the entire table. Common index types include B-tree and hash indexes. While indexes speed up reads, they can slow down writes because the index must be updated. Types include primary, secondary, unique, and composite indexes."
            ),
            new TechQuestion(
                "6",
                "Explain what a load balancer does.",
                "Load Balancer",
                Arrays.asList("load balancer", "traffic", "server", "distribute", "request", "round robin", "health check", "availability", "scalability", "nginx", "haproxy", "horizontal", "backend"),
                "A load balancer distributes incoming network traffic across multiple servers to ensure no single server is overwhelmed. It improves application availability, reliability, and scalability. Common algorithms include Round Robin, Least Connections, and IP Hash. Load balancers also perform health checks to route traffic only to healthy servers. Popular solutions include NGINX, HAProxy, and cloud-based load balancers."
            ),
            new TechQuestion(
                "7",
                "Explain the microservices architecture.",
                "Microservices",
                Arrays.asList("microservice", "service", "api", "gateway", "container", "docker", "kubernetes", "scalable", "independent", "deploy", "decouple", "communication", "rest", "message queue"),
                "Microservices architecture breaks down an application into small, independent services that communicate via APIs. Each service handles a specific business function and can be developed, deployed, and scaled independently. Benefits include flexibility, scalability, and fault isolation. Common tools include Docker for containerization, Kubernetes for orchestration, and API gateways for routing. Services often communicate through REST APIs or message queues."
            ),
            new TechQuestion(
                "8",
                "Explain differences between SQL and NoSQL databases.",
                "SQL vs NoSQL",
                Arrays.asList("sql", "nosql", "relational", "database", "table", "document", "schema", "acid", "base", "scale", "mongodb", "mysql", "postgresql", "flexible", "structured"),
                "SQL databases are relational, using structured tables with predefined schemas and relationships. They follow ACID properties (Atomicity, Consistency, Isolation, Durability) and use SQL for queries. NoSQL databases are non-relational, offering flexible schemas and various data models (document, key-value, graph). They follow BASE principles and scale horizontally better. SQL is ideal for complex queries; NoSQL for large-scale, flexible data."
            )
        );
    }
}

