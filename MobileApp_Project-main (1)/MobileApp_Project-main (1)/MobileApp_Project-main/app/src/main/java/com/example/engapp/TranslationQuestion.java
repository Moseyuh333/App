package com.example.engapp;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class TranslationQuestion {
    private String id;
    private String sourceText;
    private String correctTranslation;
    private List<String> requiredKeywords;
    private List<String> optionalKeywords;
    private boolean isVietnameseToEnglish;
    private String hint;

    public TranslationQuestion(String id, String sourceText, String correctTranslation,
                               List<String> requiredKeywords, List<String> optionalKeywords,
                               boolean isVietnameseToEnglish, String hint) {
        this.id = id;
        this.sourceText = sourceText;
        this.correctTranslation = correctTranslation;
        this.requiredKeywords = requiredKeywords;
        this.optionalKeywords = optionalKeywords;
        this.isVietnameseToEnglish = isVietnameseToEnglish;
        this.hint = hint;
    }

    // Getters
    public String getId() { return id; }
    public String getSourceText() { return sourceText; }
    public String getCorrectTranslation() { return correctTranslation; }
    public List<String> getRequiredKeywords() { return requiredKeywords; }
    public List<String> getOptionalKeywords() { return optionalKeywords; }
    public boolean isVietnameseToEnglish() { return isVietnameseToEnglish; }
    public String getHint() { return hint; }

    public static List<TranslationQuestion> getAllQuestions() {
        List<TranslationQuestion> questions = new ArrayList<>();

        // Vietnamese to English
        questions.add(new TranslationQuestion(
            "1",
            "Triển khai hệ thống microservices trên Kubernetes",
            "Deploy microservices system on Kubernetes",
            Arrays.asList("deploy", "microservices", "kubernetes"),
            Arrays.asList("system", "implement", "deployment"),
            true,
            "Focus on technical terms: deploy/implement, microservices, Kubernetes"
        ));

        questions.add(new TranslationQuestion(
            "2",
            "Tối ưu hóa hiệu suất cơ sở dữ liệu bằng cách thêm index",
            "Optimize database performance by adding indexes",
            Arrays.asList("optimize", "database", "performance", "index"),
            Arrays.asList("indices", "improve"),
            true,
            "Key terms: optimize (tối ưu hóa), database (cơ sở dữ liệu), performance (hiệu suất), index (chỉ mục)"
        ));

        questions.add(new TranslationQuestion(
            "3",
            "Xử lý lỗi và ghi log trong ứng dụng backend",
            "Handle errors and log in backend application",
            Arrays.asList("handle", "error", "log", "backend"),
            Arrays.asList("logging", "application"),
            true,
            "Important: handle errors (xử lý lỗi), log (ghi log), backend"
        ));

        questions.add(new TranslationQuestion(
            "4",
            "Tích hợp API thanh toán của bên thứ ba",
            "Integrate third-party payment API",
            Arrays.asList("integrate", "third-party", "payment", "api"),
            Arrays.asList("integration", "gateway"),
            true,
            "Key phrases: integrate (tích hợp), third-party (bên thứ ba), payment API"
        ));

        questions.add(new TranslationQuestion(
            "5",
            "Viết unit test và integration test cho module người dùng",
            "Write unit tests and integration tests for user module",
            Arrays.asList("unit test", "integration test", "user", "module"),
            Arrays.asList("write", "testing"),
            true,
            "Keep technical terms in English: unit test, integration test, module"
        ));

        questions.add(new TranslationQuestion(
            "6",
            "Cấu hình CI/CD pipeline với Jenkins và Docker",
            "Configure CI/CD pipeline with Jenkins and Docker",
            Arrays.asList("configure", "ci/cd", "pipeline", "jenkins", "docker"),
            Arrays.asList("setup", "continuous integration", "continuous deployment"),
            true,
            "CI/CD, Jenkins, Docker are proper nouns - keep them as is"
        ));

        questions.add(new TranslationQuestion(
            "7",
            "Refactor code để cải thiện khả năng bảo trì",
            "Refactor code to improve maintainability",
            Arrays.asList("refactor", "code", "improve", "maintainability"),
            Arrays.asList("maintenance", "enhance"),
            true,
            "Refactor is a technical term, maintainability = khả năng bảo trì"
        ));

        questions.add(new TranslationQuestion(
            "8",
            "Thiết kế schema cho cơ sở dữ liệu quan hệ",
            "Design schema for relational database",
            Arrays.asList("design", "schema", "relational", "database"),
            Arrays.asList("create", "structure"),
            true,
            "Schema and relational are key database terms"
        ));

        // English to Vietnamese
        questions.add(new TranslationQuestion(
            "9",
            "Implement authentication using JWT tokens",
            "Triển khai xác thực sử dụng JWT token",
            Arrays.asList("triển khai", "xác thực", "jwt", "token"),
            Arrays.asList("implement", "authentication"),
            false,
            "JWT is a technical term - can keep in English. Authentication = xác thực"
        ));

        questions.add(new TranslationQuestion(
            "10",
            "Debug the memory leak issue in production",
            "Debug vấn đề rò rỉ bộ nhớ ở môi trường production",
            Arrays.asList("debug", "rò rỉ", "bộ nhớ", "production"),
            Arrays.asList("vấn đề", "memory leak"),
            false,
            "Memory leak = rò rỉ bộ nhớ, production environment = môi trường production"
        ));

        questions.add(new TranslationQuestion(
            "11",
            "Scale the application horizontally using load balancer",
            "Mở rộng ứng dụng theo chiều ngang sử dụng load balancer",
            Arrays.asList("mở rộng", "ứng dụng", "chiều ngang", "load balancer"),
            Arrays.asList("scale", "horizontally"),
            false,
            "Scale horizontally = mở rộng theo chiều ngang, load balancer is a technical term"
        ));

        questions.add(new TranslationQuestion(
            "12",
            "Review pull request and provide feedback",
            "Review pull request và cung cấp phản hồi",
            Arrays.asList("review", "pull request", "phản hồi"),
            Arrays.asList("feedback", "cung cấp"),
            false,
            "Pull request is a Git term - often kept in English. Feedback = phản hồi"
        ));

        questions.add(new TranslationQuestion(
            "13",
            "Monitor system performance using APM tools",
            "Giám sát hiệu suất hệ thống sử dụng công cụ APM",
            Arrays.asList("giám sát", "hiệu suất", "hệ thống", "apm"),
            Arrays.asList("monitor", "performance", "tool"),
            false,
            "Monitor = giám sát, performance = hiệu suất, APM = Application Performance Monitoring"
        ));

        questions.add(new TranslationQuestion(
            "14",
            "Migrate data from MongoDB to PostgreSQL",
            "Di chuyển dữ liệu từ MongoDB sang PostgreSQL",
            Arrays.asList("di chuyển", "dữ liệu", "mongodb", "postgresql"),
            Arrays.asList("migrate", "migration"),
            false,
            "Migrate = di chuyển, MongoDB and PostgreSQL are database names"
        ));

        questions.add(new TranslationQuestion(
            "15",
            "Implement caching strategy with Redis",
            "Triển khai chiến lược caching với Redis",
            Arrays.asList("triển khai", "chiến lược", "caching", "redis"),
            Arrays.asList("implement", "cache", "strategy"),
            false,
            "Caching is often kept in English, strategy = chiến lược, Redis is a product name"
        ));

        questions.add(new TranslationQuestion(
            "16",
            "Conduct code review and ensure best practices",
            "Tiến hành code review và đảm bảo best practices",
            Arrays.asList("tiến hành", "code review", "đảm bảo", "best practices"),
            Arrays.asList("conduct", "ensure"),
            false,
            "Code review and best practices are commonly used English terms in Vietnamese IT"
        ));

        return questions;
    }
}

