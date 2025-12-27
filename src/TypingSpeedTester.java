import java.util.*;

class TypingSpeedTester {

    // Predefined texts for typing practice
    private static final String[] TEXTS = {
        "Java is one of the most popular programming languages in the world, widely used for building enterprise applications, mobile apps, and web-based systems. Its platform independence makes it versatile and reliable.",
        "Consistency in practice and a strong foundation in programming concepts are the keys to becoming a successful software developer in the long run. Dedication and patience play a major role in this journey.",
        "Full stack development means working on both frontend and backend technologies, allowing developers to build complete and scalable applications from scratch. It requires knowledge of databases, APIs, and user interface design.",
        "Data structures and algorithms are not just academic topics, but they are the backbone of solving real-world programming challenges efficiently and effectively. Mastery of these concepts builds problem solving confidence.",
        "Typing speed is a combination of accuracy, focus, and practice. With daily effort, anyone can significantly improve their speed and confidence in typing, making them more productive in both study and work.",
        "Artificial Intelligence and Machine Learning are revolutionizing industries by automating processes, predicting outcomes, and creating intelligent applications. They are shaping the future of technology and transforming the way humans interact with machines.",
        "Cloud computing allows businesses to scale quickly, reduce infrastructure costs, and provide services globally with minimal effort. It has become a backbone of modern IT solutions.",
        "Cybersecurity is essential in today’s digital world, protecting sensitive information and ensuring trust in online systems. Strong security practices safeguard both individuals and organizations.",
        "Open source software encourages collaboration, innovation, and transparency. Developers worldwide contribute to projects that shape the future of technology.",
        "Time management is a critical skill for students and professionals alike. Balancing priorities effectively leads to productivity and success.",
        "Teamwork and communication are vital in software development, ensuring that projects are completed efficiently and meet user expectations.",
        "Continuous learning keeps developers relevant in a fast-changing industry. Exploring new frameworks, languages, and tools builds adaptability and confidence."
    };

    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        Random rand = new Random();
        String textToType = TEXTS[rand.nextInt(TEXTS.length)];

        System.out.println("\n------------------ Welcome to Typing Speed Tester ----------------------\n");
        System.out.println("Type the following text as fast as you can:\n");
        System.out.println("\"" + textToType + "\"\n");
        System.out.println("Press Enter to start...");
        
        sc.nextLine(); // Wait for user to press Enter

        System.out.println("Start typing below:\n");

        long startTime = System.currentTimeMillis();
        String userTyped = sc.nextLine();
        long endTime = System.currentTimeMillis();

        long elapsedTime = endTime - startTime;
        double seconds = elapsedTime / 1000.0;

        // Count words typed (ignores extra spaces)
        int typedWordsCount = userTyped.trim().isEmpty() ? 0 
                              : userTyped.trim().split("\\s+").length;

        // Words Per Minute calculation
        double wpm = ((double) typedWordsCount / seconds) * 60;

        // Accuracy calculation
        double accuracy = calculateAccuracy(textToType, userTyped);

        System.out.printf("\nTime taken: %.2f seconds\n", seconds);
        System.out.printf("Typing Speed: %.2f WPM\n", wpm);
        System.out.printf("Accuracy: %.2f%%\n", accuracy);

        System.out.println("\n--- Test Completed ---");
    }

    // Compare typed words with original words to calculate accuracy
    private static double calculateAccuracy(String original, String typed) {

        String[] originalWords = original.trim().split("\\s+");
        String[] typedWords = typed.trim().split("\\s+");

        int correct = 0;
        
        for (int i = 0; i < Math.min(originalWords.length, typedWords.length); i++) {
            if (originalWords[i].equals(typedWords[i])) { // Case-insensitive check
                correct++;
            } else {
                System.out.println("\nMistake at word " + (i + 1) +
                                   ": expected '" + originalWords[i] +
                                   "', got '" + typedWords[i] + "'");
            }
        }

        return ((double) correct / originalWords.length) * 100;
    }
}