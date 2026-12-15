/*
 * Career Personality Quiz
 * Created by James Gehle
 * Copyright (c) 2026 James Gehle. All rights reserved.
 */

import java.util.Arrays;
import java.util.Locale;
import java.util.Scanner;

/**
 * A weighted personality quiz that recommends careers, career categories,
 * and college majors.
 */
public final class CareerQuiz {

  private static final Scanner SCANNER = new Scanner(System.in);
  private static final int QUESTION_COUNT = 20;
  private static final int CATEGORY_COUNT = CareerCategory.values().length;

  private CareerQuiz() {}

  private enum CareerCategory {
    SCIENCE_RESEARCH(
        "Science and Research",
        "Research Scientist, Physicist, Biochemist, Astronomer",
        "Biology, Chemistry, Physics, Biochemistry, Astronomy"),
    HEALTHCARE(
        "Healthcare and Medicine",
        "Physician, Nurse, Surgeon, Pharmacist, Dentist",
        "Biology, Neuroscience, Nursing, Public Health, Chemistry"),
    ENGINEERING(
        "Engineering and Design",
        "Mechanical Engineer, Civil Engineer, Aerospace Engineer",
        "Mechanical Engineering, Civil Engineering, Aerospace Engineering"),
    COMPUTING_DATA(
        "Computer Science and Data",
        "Software Engineer, Data Scientist, AI Engineer, Cybersecurity Analyst",
        "Computer Science, Data Science, Statistics, Applied Mathematics"),
    BUSINESS(
        "Business and Entrepreneurship",
        "Entrepreneur, Business Executive, Financial Analyst, Consultant",
        "Business Administration, Economics, Finance, Accounting"),
    LAW_PUBLIC_SERVICE(
        "Law and Public Service",
        "Attorney, Judge, Policy Analyst, Diplomat, Public Administrator",
        "Political Science, Legal Studies, Public Policy, History"),
    EDUCATION_SOCIAL_SCIENCES(
        "Education and Social Sciences",
        "Teacher, Professor, Psychologist, Sociologist, Counselor",
        "Psychology, Sociology, Education, Anthropology, Human Development"),
    ARTS_DESIGN(
        "Arts and Creative Design",
        "Architect, Graphic Designer, Animator, Industrial Designer",
        "Architecture, Fine Arts, Graphic Design, Industrial Design"),
    COMMUNICATION_MEDIA(
        "Communication and Media",
        "Journalist, Author, Producer, Marketing Specialist, Editor",
        "Journalism, Communications, English, Media Studies, Marketing"),
    SKILLED_TRADES(
        "Skilled Trades and Applied Technology",
        "Electrician, Machinist, Aircraft Mechanic, Construction Manager",
        "Industrial Technology, Construction Management, Welding Technology");

    private final String name;
    private final String careers;
    private final String majors;

    CareerCategory(String name, String careers, String majors) {
      this.name = name;
      this.careers = careers;
      this.majors = majors;
    }
  }

  private static final class Option {
    private final String text;
    private final int[] weights;

    private Option(String text, CareerCategory primary,
        int primaryWeight, CareerCategory secondary, int secondaryWeight) {
      this.text = text;
      this.weights = new int[CATEGORY_COUNT];
      weights[primary.ordinal()] = primaryWeight;
      weights[secondary.ordinal()] = secondaryWeight;
    }
  }

  private static final class Question {
    private final String prompt;
    private final Option[] options;

    private Question(String prompt, Option... options) {
      this.prompt = prompt;
      this.options = options;
    }
  }

  private static Option option(String text, CareerCategory primary,
      CareerCategory secondary) {
    return new Option(text, primary, 5, secondary, 2);
  }

  private static Question[] createQuestions() {
    return new Question[] {
        new Question(
            "1. Which challenge sounds most interesting?",
            option("Investigating an unexplained scientific discovery",
                CareerCategory.SCIENCE_RESEARCH, CareerCategory.COMPUTING_DATA),
            option("Helping someone overcome a serious problem",
                CareerCategory.HEALTHCARE, CareerCategory.EDUCATION_SOCIAL_SCIENCES),
            option("Designing and building a complex machine",
                CareerCategory.ENGINEERING, CareerCategory.SKILLED_TRADES),
            option("Creating a company around a new idea",
                CareerCategory.BUSINESS, CareerCategory.COMMUNICATION_MEDIA)),
        new Question(
            "2. Which project would you choose?",
            option("Developing a new medical treatment",
                CareerCategory.HEALTHCARE, CareerCategory.SCIENCE_RESEARCH),
            option("Programming an intelligent computer system",
                CareerCategory.COMPUTING_DATA, CareerCategory.ENGINEERING),
            option("Producing a documentary or television series",
                CareerCategory.COMMUNICATION_MEDIA, CareerCategory.ARTS_DESIGN),
            option("Designing and constructing a building",
                CareerCategory.ENGINEERING, CareerCategory.SKILLED_TRADES)),
        new Question(
            "3. Which academic subject interests you most?",
            option("Biology, chemistry, and physics",
                CareerCategory.SCIENCE_RESEARCH, CareerCategory.HEALTHCARE),
            option("Mathematics and computer science",
                CareerCategory.COMPUTING_DATA, CareerCategory.ENGINEERING),
            option("Economics and business",
                CareerCategory.BUSINESS, CareerCategory.LAW_PUBLIC_SERVICE),
            option("Literature, history, and the arts",
                CareerCategory.COMMUNICATION_MEDIA, CareerCategory.ARTS_DESIGN)),
        new Question(
            "4. What role would you prefer in a group?",
            option("The person researching and analyzing information",
                CareerCategory.SCIENCE_RESEARCH, CareerCategory.COMPUTING_DATA),
            option("The person supporting and advising others",
                CareerCategory.EDUCATION_SOCIAL_SCIENCES, CareerCategory.HEALTHCARE),
            option("The person organizing everyone and making decisions",
                CareerCategory.BUSINESS, CareerCategory.LAW_PUBLIC_SERVICE),
            option("The person building or creating the final product",
                CareerCategory.ENGINEERING, CareerCategory.ARTS_DESIGN)),
        new Question(
            "5. Which achievement would be most rewarding?",
            option("Discovering something previously unknown",
                CareerCategory.SCIENCE_RESEARCH, CareerCategory.COMPUTING_DATA),
            option("Improving someone's health or quality of life",
                CareerCategory.HEALTHCARE, CareerCategory.EDUCATION_SOCIAL_SCIENCES),
            option("Building a successful organization",
                CareerCategory.BUSINESS, CareerCategory.LAW_PUBLIC_SERVICE),
            option("Creating something original and memorable",
                CareerCategory.ARTS_DESIGN, CareerCategory.COMMUNICATION_MEDIA)),
        new Question(
            "6. Which environment sounds most appealing?",
            option("A research laboratory",
                CareerCategory.SCIENCE_RESEARCH, CareerCategory.HEALTHCARE),
            option("A technology company",
                CareerCategory.COMPUTING_DATA, CareerCategory.ENGINEERING),
            option("A courtroom or public institution",
                CareerCategory.LAW_PUBLIC_SERVICE, CareerCategory.COMMUNICATION_MEDIA),
            option("A workshop or construction site",
                CareerCategory.SKILLED_TRADES, CareerCategory.ENGINEERING)),
        new Question(
            "7. What would you most enjoy learning?",
            option("How the human body and natural world work",
                CareerCategory.HEALTHCARE, CareerCategory.SCIENCE_RESEARCH),
            option("How software and artificial intelligence work",
                CareerCategory.COMPUTING_DATA, CareerCategory.ENGINEERING),
            option("How societies, laws, and institutions function",
                CareerCategory.LAW_PUBLIC_SERVICE, CareerCategory.EDUCATION_SOCIAL_SCIENCES),
            option("How visual art and design influence people",
                CareerCategory.ARTS_DESIGN, CareerCategory.COMMUNICATION_MEDIA)),
        new Question(
            "8. Which task would you rather complete?",
            option("Analyze experimental results",
                CareerCategory.SCIENCE_RESEARCH, CareerCategory.COMPUTING_DATA),
            option("Explain a difficult concept to someone",
                CareerCategory.EDUCATION_SOCIAL_SCIENCES, CareerCategory.COMMUNICATION_MEDIA),
            option("Negotiate an important business agreement",
                CareerCategory.BUSINESS, CareerCategory.LAW_PUBLIC_SERVICE),
            option("Repair complicated electrical equipment",
                CareerCategory.SKILLED_TRADES, CareerCategory.ENGINEERING)),
        new Question(
            "9. Which type of reading interests you most?",
            option("Scientific papers and discoveries",
                CareerCategory.SCIENCE_RESEARCH, CareerCategory.HEALTHCARE),
            option("Technology and programming articles",
                CareerCategory.COMPUTING_DATA, CareerCategory.ENGINEERING),
            option("Legal cases and historical documents",
                CareerCategory.LAW_PUBLIC_SERVICE, CareerCategory.EDUCATION_SOCIAL_SCIENCES),
            option("Novels, journalism, and creative writing",
                CareerCategory.COMMUNICATION_MEDIA, CareerCategory.ARTS_DESIGN)),
        new Question(
            "10. What would you like to create?",
            option("A new scientific theory or discovery",
                CareerCategory.SCIENCE_RESEARCH, CareerCategory.EDUCATION_SOCIAL_SCIENCES),
            option("A new medical device",
                CareerCategory.HEALTHCARE, CareerCategory.ENGINEERING),
            option("A profitable business",
                CareerCategory.BUSINESS, CareerCategory.COMMUNICATION_MEDIA),
            option("A functional piece of machinery",
                CareerCategory.SKILLED_TRADES, CareerCategory.ENGINEERING)),
        new Question(
            "11. Which responsibility appeals to you?",
            option("Conducting research and interpreting evidence",
                CareerCategory.SCIENCE_RESEARCH, CareerCategory.COMPUTING_DATA),
            option("Diagnosing and treating patients",
                CareerCategory.HEALTHCARE, CareerCategory.SCIENCE_RESEARCH),
            option("Defending people and interpreting laws",
                CareerCategory.LAW_PUBLIC_SERVICE, CareerCategory.COMMUNICATION_MEDIA),
            option("Teaching and mentoring students",
                CareerCategory.EDUCATION_SOCIAL_SCIENCES, CareerCategory.COMMUNICATION_MEDIA)),
        new Question(
            "12. Which activity would you choose?",
            option("Developing a complex computer application",
                CareerCategory.COMPUTING_DATA, CareerCategory.ENGINEERING),
            option("Designing a new product's appearance",
                CareerCategory.ARTS_DESIGN, CareerCategory.ENGINEERING),
            option("Managing a financial investment",
                CareerCategory.BUSINESS, CareerCategory.COMPUTING_DATA),
            option("Installing and maintaining technical equipment",
                CareerCategory.SKILLED_TRADES, CareerCategory.ENGINEERING)),
        new Question(
            "13. What kind of problem do you enjoy solving?",
            option("Understanding why a scientific phenomenon occurs",
                CareerCategory.SCIENCE_RESEARCH, CareerCategory.EDUCATION_SOCIAL_SCIENCES),
            option("Finding solutions to medical conditions",
                CareerCategory.HEALTHCARE, CareerCategory.SCIENCE_RESEARCH),
            option("Improving an organization's efficiency",
                CareerCategory.BUSINESS, CareerCategory.COMPUTING_DATA),
            option("Finding a better way to communicate information",
                CareerCategory.COMMUNICATION_MEDIA, CareerCategory.ARTS_DESIGN)),
        new Question(
            "14. Which long-term goal sounds appealing?",
            option("Becoming an expert in a scientific field",
                CareerCategory.SCIENCE_RESEARCH, CareerCategory.EDUCATION_SOCIAL_SCIENCES),
            option("Becoming a medical specialist",
                CareerCategory.HEALTHCARE, CareerCategory.SCIENCE_RESEARCH),
            option("Leading a major organization",
                CareerCategory.BUSINESS, CareerCategory.LAW_PUBLIC_SERVICE),
            option("Designing important infrastructure",
                CareerCategory.ENGINEERING, CareerCategory.SKILLED_TRADES)),
        new Question(
            "15. Which community contribution matters most to you?",
            option("Advancing scientific knowledge",
                CareerCategory.SCIENCE_RESEARCH, CareerCategory.HEALTHCARE),
            option("Providing education and mentorship",
                CareerCategory.EDUCATION_SOCIAL_SCIENCES, CareerCategory.COMMUNICATION_MEDIA),
            option("Protecting rights and improving public institutions",
                CareerCategory.LAW_PUBLIC_SERVICE, CareerCategory.EDUCATION_SOCIAL_SCIENCES),
            option("Creating accessible art and cultural experiences",
                CareerCategory.ARTS_DESIGN, CareerCategory.COMMUNICATION_MEDIA)),
        new Question(
            "16. Which creative process sounds most enjoyable?",
            option("Developing a new scientific experiment",
                CareerCategory.SCIENCE_RESEARCH, CareerCategory.ENGINEERING),
            option("Designing a building or visual product",
                CareerCategory.ARTS_DESIGN, CareerCategory.ENGINEERING),
            option("Writing an article or producing a podcast",
                CareerCategory.COMMUNICATION_MEDIA, CareerCategory.EDUCATION_SOCIAL_SCIENCES),
            option("Developing a new business strategy",
                CareerCategory.BUSINESS, CareerCategory.COMPUTING_DATA)),
        new Question(
            "17. Which type of information would you rather analyze?",
            option("Scientific measurements and experimental data",
                CareerCategory.SCIENCE_RESEARCH, CareerCategory.HEALTHCARE),
            option("Large datasets and computer algorithms",
                CareerCategory.COMPUTING_DATA, CareerCategory.BUSINESS),
            option("Legal evidence and case histories",
                CareerCategory.LAW_PUBLIC_SERVICE, CareerCategory.EDUCATION_SOCIAL_SCIENCES),
            option("Financial records and market trends",
                CareerCategory.BUSINESS, CareerCategory.COMPUTING_DATA)),
        new Question(
            "18. Which hands-on activity appeals to you?",
            option("Working with medical equipment",
                CareerCategory.HEALTHCARE, CareerCategory.ENGINEERING),
            option("Building electronic devices and prototypes",
                CareerCategory.ENGINEERING, CareerCategory.SKILLED_TRADES),
            option("Creating visual artwork or animations",
                CareerCategory.ARTS_DESIGN, CareerCategory.COMMUNICATION_MEDIA),
            option("Repairing mechanical systems",
                CareerCategory.SKILLED_TRADES, CareerCategory.ENGINEERING)),
        new Question(
            "19. What would you most like to be known for?",
            option("Making an important scientific discovery",
                CareerCategory.SCIENCE_RESEARCH, CareerCategory.COMPUTING_DATA),
            option("Helping people live healthier lives",
                CareerCategory.HEALTHCARE, CareerCategory.EDUCATION_SOCIAL_SCIENCES),
            option("Building an influential organization",
                CareerCategory.BUSINESS, CareerCategory.LAW_PUBLIC_SERVICE),
            option("Creating work that inspires people",
                CareerCategory.ARTS_DESIGN, CareerCategory.COMMUNICATION_MEDIA)),
        new Question(
            "20. If you could choose any final project, what would it be?",
            option("Researching a new scientific breakthrough",
                CareerCategory.SCIENCE_RESEARCH, CareerCategory.HEALTHCARE),
            option("Developing advanced software or robotics",
                CareerCategory.COMPUTING_DATA, CareerCategory.ENGINEERING),
            option("Starting an organization that solves a problem",
                CareerCategory.BUSINESS, CareerCategory.LAW_PUBLIC_SERVICE),
            option("Designing, building, and testing a physical invention",
                CareerCategory.ENGINEERING, CareerCategory.SKILLED_TRADES))
    };
  }

  private static int[] calculateMaximumScores(Question[] questions) {
    int[] maximumScores = new int[CATEGORY_COUNT];

    for (Question question : questions) {
      for (int category = 0; category < CATEGORY_COUNT; category++) {
        int highestWeight = 0;

        for (Option option : question.options) {
          highestWeight = Math.max(highestWeight, option.weights[category]);
        }

        maximumScores[category] += highestWeight;
      }
    }

    return maximumScores;
  }

  private static int readAnswer(int optionCount) {
    while (true) {
      System.out.print("Your answer: ");
      String input = SCANNER.nextLine().trim();

      try {
        int answer = Integer.parseInt(input);

        if (answer >= 1 && answer <= optionCount) {
          return answer - 1;
        }

        System.out.println("Enter a number between 1 and " + optionCount + ".");
      } catch (NumberFormatException exception) {
        System.out.println("Invalid input. Please enter a number.");
      }
    }
  }

  private static void runQuiz(Question[] questions, int[] scores) {
    for (Question question : questions) {
      System.out.println();
      System.out.println(question.prompt);

      for (int i = 0; i < question.options.length; i++) {
        System.out.println((i + 1) + ". " + question.options[i].text);
      }

      int answer = readAnswer(question.options.length);
      Option selectedOption = question.options[answer];

      for (int i = 0; i < CATEGORY_COUNT; i++) {
        scores[i] += selectedOption.weights[i];
      }
    }
  }

  private static double[] calculatePercentages(
      int[] scores, int[] maximumScores) {
    double[] percentages = new double[CATEGORY_COUNT];

    for (int i = 0; i < CATEGORY_COUNT; i++) {
      if (maximumScores[i] > 0) {
        percentages[i] = (double) scores[i] / maximumScores[i] * 100;
      }
    }

    return percentages;
  }

  private static void displayResults(int[] scores, int[] maximumScores) {
    CareerCategory[] categories = CareerCategory.values();
    double[] percentages = calculatePercentages(scores, maximumScores);
    Integer[] ranking = new Integer[CATEGORY_COUNT];

    for (int i = 0; i < CATEGORY_COUNT; i++) {
      ranking[i] = i;
    }

    Arrays.sort(ranking, (first, second) ->
        Double.compare(percentages[second], percentages[first]));

    System.out.println();
    System.out.println("========================================");
    System.out.println("             YOUR RESULTS");
    System.out.println("========================================");
    System.out.println("Your strongest career matches:");
    System.out.println();

    int highestScore = ranking[0];

    System.out.printf(
        Locale.US,
        "Top match: %s (%.1f%%)%n",
        categories[highestScore].name,
        percentages[highestScore]);

    System.out.println();
    System.out.println("CAREER CATEGORY RANKINGS");
    System.out.println("----------------------------------------");

    for (int position = 0; position < CATEGORY_COUNT; position++) {
      int index = ranking[position];
      CareerCategory category = categories[index];

      System.out.printf(
          Locale.US,
          "%d. %s: %.1f%%%n",
          position + 1,
          category.name,
          percentages[index]);

      System.out.println("   Example careers: " + category.careers);
      System.out.println("   College majors: " + category.majors);
      System.out.println();
    }

    System.out.println("----------------------------------------");
    System.out.println("HOW TO INTERPRET YOUR RESULTS");
    System.out.println("These percentages represent normalized");
    System.out.println("scores based on your answers.");
    System.out.println("They are not probabilities of career success.");
    System.out.println("Use them as a starting point for exploring");
    System.out.println("your interests and potential career paths.");
    System.out.println("========================================");
  }

  private static void displayStartMenu() {
    System.out.println("========================================");
    System.out.println("         CAREER PERSONALITY QUIZ");
    System.out.println("========================================");
    System.out.println("1. Start Quiz");
    System.out.println("2. Credits");
    System.out.println("3. Quit");
    System.out.println("----------------------------------------");
  }

  private static int readMenuChoice() {
    while (true) {
      System.out.print("Select an option (1-3): ");
      String input = SCANNER.nextLine().trim();

      try {
        int choice = Integer.parseInt(input);
        if (choice >= 1 && choice <= 3) {
          return choice;
        }
      } catch (NumberFormatException exception) {
        // Continue prompting until the user enters a valid menu choice.
      }

      System.out.println("Please enter 1, 2, or 3.");
    }
  }

  private static void displayCredits() {
    System.out.println();
    System.out.println("========================================");
    System.out.println("                 CREDITS");
    System.out.println("========================================");
    System.out.println("Created by: James Gehle");
    System.out.println("All quiz content, questions, scoring, and");
    System.out.println("programming are credited to James Gehle.");
    System.out.println();
    System.out.println("Copyright (c) 2026 James Gehle.");
    System.out.println("All rights reserved.");
    System.out.println("========================================");
    System.out.println();
    System.out.println("Press Enter to return to the start menu...");
    SCANNER.nextLine();
  }

  public static void main(String[] args) {
    Question[] questions = createQuestions();

    if (questions.length != QUESTION_COUNT) {
      throw new IllegalStateException(
          "The quiz must contain exactly " + QUESTION_COUNT + " questions.");
    }

    int[] maximumScores = calculateMaximumScores(questions);
    boolean running = true;

    while (running) {
      displayStartMenu();
      int choice = readMenuChoice();

      switch (choice) {
        case 1:
          int[] scores = new int[CATEGORY_COUNT];
          System.out.println();
          System.out.println("Choose the answer that best describes you.");
          System.out.println("There are no right or wrong answers.");
          System.out.println();

          runQuiz(questions, scores);
          displayResults(scores, maximumScores);

          System.out.println();
          System.out.println("Press Enter to return to the start menu...");
          SCANNER.nextLine();
          break;
        case 2:
          displayCredits();
          break;
        case 3:
          System.out.println();
          System.out.println("Thanks for playing. Goodbye!");
          running = false;
          break;
        default:
          // readMenuChoice() prevents this case.
          break;
      }
    }

    SCANNER.close();
  }
}
