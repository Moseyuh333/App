package com.example.engapp;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Scenario {
    private String id;
    private String title;
    private String description;
    private List<Dialogue> dialogues;
    private String quizQuestion;
    private List<String> quizOptions;
    private int correctAnswerIndex;
    private String quizExplanation;

    public Scenario(String id, String title, String description, List<Dialogue> dialogues,
                    String quizQuestion, List<String> quizOptions, int correctAnswerIndex, String quizExplanation) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.dialogues = dialogues;
        this.quizQuestion = quizQuestion;
        this.quizOptions = quizOptions;
        this.correctAnswerIndex = correctAnswerIndex;
        this.quizExplanation = quizExplanation;
    }

    // Getters
    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public List<Dialogue> getDialogues() { return dialogues; }
    public String getQuizQuestion() { return quizQuestion; }
    public List<String> getQuizOptions() { return quizOptions; }
    public int getCorrectAnswerIndex() { return correctAnswerIndex; }
    public String getQuizExplanation() { return quizExplanation; }

    public static class Dialogue {
        private String role;
        private String speech;

        public Dialogue(String role, String speech) {
            this.role = role;
            this.speech = speech;
        }

        public String getRole() { return role; }
        public String getSpeech() { return speech; }
    }

    public static List<Scenario> getAllScenarios() {
        List<Scenario> scenarios = new ArrayList<>();

        // 1. Daily Standup Conversation
        List<Dialogue> standup = Arrays.asList(
            new Dialogue("Scrum Master", "Good morning team! Let's start our daily standup. John, what did you work on yesterday?"),
            new Dialogue("Developer", "I'm currently working on the login feature. Yesterday, I completed the UI implementation and started integrating with the authentication API."),
            new Dialogue("Scrum Master", "Great! Any blockers?"),
            new Dialogue("Developer", "Yes, I'm blocked on getting the API endpoint from the backend team. I need the documentation to proceed."),
            new Dialogue("Backend Engineer", "I'll send you the API documentation right after this meeting. It should be ready by noon."),
            new Dialogue("Developer", "Perfect! Once I get that, I can finish the integration today.")
        );
        scenarios.add(new Scenario(
            "1",
            "Daily Standup Conversation",
            "A typical morning standup meeting where team members share their progress and blockers.",
            standup,
            "What does 'blocked' mean in this context?",
            Arrays.asList(
                "Unable to continue work due to a dependency or issue",
                "The code has been blocked by antivirus",
                "The developer is blocked from accessing the office",
                "The task has been cancelled"
            ),
            0,
            "'Blocked' in agile development means unable to proceed with work due to a dependency, waiting for someone/something, or facing a technical issue that prevents progress."
        ));

        // 2. Code Review Discussion
        List<Dialogue> codeReview = Arrays.asList(
            new Dialogue("Reviewer", "I reviewed your pull request for the payment module. Overall it looks good, but I have a few comments."),
            new Dialogue("Developer", "Thanks for reviewing! What are your concerns?"),
            new Dialogue("Reviewer", "The error handling in the payment processing function could be more robust. What happens if the API times out?"),
            new Dialogue("Developer", "Good point. I'll add a try-catch block with proper timeout handling and retry logic."),
            new Dialogue("Reviewer", "Also, I noticed you're not validating the card number format before sending it to the API."),
            new Dialogue("Developer", "You're right. I'll add client-side validation using regex to check the card format before making the API call."),
            new Dialogue("Reviewer", "Perfect! Once you address these, I'll approve the PR.")
        );
        scenarios.add(new Scenario(
            "2",
            "Code Review Discussion",
            "A discussion between a developer and reviewer about improving code quality.",
            codeReview,
            "What is a 'PR' in this conversation?",
            Arrays.asList(
                "Public Relations",
                "Pull Request - a request to merge code changes",
                "Performance Report",
                "Project Requirements"
            ),
            1,
            "PR stands for Pull Request, which is a method of submitting code changes for review before merging into the main codebase. It's a core part of collaborative software development."
        ));

        // 3. Debugging Talk
        List<Dialogue> debugging = Arrays.asList(
            new Dialogue("QA", "I found a critical bug in the checkout flow. Can you reproduce the bug consistently?"),
            new Dialogue("Developer", "Let me check. What are the steps to reproduce?"),
            new Dialogue("QA", "Go to cart, add three items, apply a discount code, then proceed to checkout. The app crashes at the payment screen."),
            new Dialogue("Developer", "Got it. Let me debug this. I'll check the logs first."),
            new Dialogue("Developer", "I found the issue! There's a null pointer exception when calculating the discounted total. The discount validation is failing."),
            new Dialogue("QA", "Can you fix it in this sprint?"),
            new Dialogue("Developer", "Yes, it's a quick fix. I'll push the patch in an hour and you can retest.")
        );
        scenarios.add(new Scenario(
            "3",
            "Debugging Talk",
            "A conversation between QA and developer about identifying and fixing a bug.",
            debugging,
            "What does 'reproduce the bug consistently' mean?",
            Arrays.asList(
                "Make multiple copies of the bug report",
                "Make the bug happen again following the same steps reliably",
                "Write documentation about the bug",
                "Share the bug with other team members"
            ),
            1,
            "To 'reproduce a bug consistently' means to make the bug occur again by following specific steps, and it happens every time you follow those steps. This is crucial for debugging because if you can't reproduce it, it's hard to fix."
        ));

        // 4. Talking with PM
        List<Dialogue> pmTalk = Arrays.asList(
            new Dialogue("PM", "We need to prioritize the notification feature for the next sprint. The client is requesting it urgently."),
            new Dialogue("Developer", "I understand it's important, but we're already committed to the search functionality. Can we push it to the following sprint?"),
            new Dialogue("PM", "The client needs it by end of month. What if we reduce the scope? Maybe start with email notifications only, skip push notifications?"),
            new Dialogue("Developer", "That's more feasible. Email notifications will take about 3 days. But we'll need the email templates from the design team."),
            new Dialogue("PM", "I'll coordinate with design today. Can you give me a technical estimate by tomorrow?"),
            new Dialogue("Developer", "Sure, I'll break down the tasks and send you a detailed estimate with dependencies.")
        );
        scenarios.add(new Scenario(
            "4",
            "Talking with PM (Product Manager)",
            "A negotiation between developer and PM about feature priorities and timelines.",
            pmTalk,
            "What does 'reduce the scope' mean?",
            Arrays.asList(
                "Make the feature smaller by removing some functionality",
                "Reduce the number of developers working on it",
                "Decrease the testing time",
                "Lower the quality standards"
            ),
            0,
            "'Reducing scope' means decreasing the amount of functionality or features to be delivered, usually to save time or resources while still providing core value."
        ));

        // 5. Design Meeting
        List<Dialogue> designMeeting = Arrays.asList(
            new Dialogue("Tech Lead", "Let's discuss the architecture for the new analytics dashboard. I'm thinking we should use a microservices approach."),
            new Dialogue("Backend Engineer", "Microservices make sense for scalability, but they add complexity. What's our expected load?"),
            new Dialogue("Tech Lead", "We're expecting 10,000 concurrent users initially, scaling to 100,000 within a year."),
            new Dialogue("Frontend Engineer", "For the frontend, I suggest using React with Redux for state management. We'll need real-time updates."),
            new Dialogue("Backend Engineer", "For real-time, we could use WebSockets or Server-Sent Events. WebSockets are bidirectional if we need that."),
            new Dialogue("Tech Lead", "Good point. Let's prototype both approaches and compare performance. We'll decide next week.")
        );
        scenarios.add(new Scenario(
            "5",
            "Design Meeting",
            "A technical design discussion about system architecture and technology choices.",
            designMeeting,
            "What are 'concurrent users'?",
            Arrays.asList(
                "Users who agree with each other",
                "Users who are online and active at the same time",
                "Users from the same country",
                "Users with similar preferences"
            ),
            1,
            "'Concurrent users' refers to the number of users actively using the system at the same time. This is important for capacity planning and performance optimization."
        ));

        return scenarios;
    }
}

