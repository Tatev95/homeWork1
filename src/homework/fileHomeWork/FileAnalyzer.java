package homework.fileHomeWork;

import java.io.*;

public class FileAnalyzer {

    // Կարդալ ֆայլը և վերադարձնել դրա
    // ամբողջ պարունակությունը որպես String։
    public String readFile(String path) throws IOException {
        String currentFolder = "C:/Users/User/IdeaProjects/Java OOP/untitled1/src/homework/fileHomeWork/";

        File myObj = new File(currentFolder, path);
        if (myObj.createNewFile()) {
            System.out.println("File created");
        } else {
            System.out.println("File already exists");
        }
// I Տարբերակ
//        try (DataInputStream inputStream = new DataInputStream(new FileInputStream(currentFolder + "myFile.txt"))) {
//
//            int data;
//            while ((data = inputStream.read()) != -1) {
//                System.out.print((char) data);
//            }
//
//        } catch (IOException e) {
//            e.printStackTrace();
//        }
// II Տարբերակ
        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(currentFolder + path))) {
            int c;
            while ((c = bufferedReader.read()) != -1) {
                System.out.print((char) c);
            }
        }
        return null;
    }

    // Հաշվել ֆայլում բոլոր բառերի քանակը։
    public int countWords(String path) throws IOException {
        String currentFolder = "C:/Users/User/IdeaProjects/Java OOP/untitled1/src/homework/fileHomeWork/";

        int wordCount = 0;

        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(currentFolder + path))) {
            int c;
            StringBuilder text = new StringBuilder();

            while ((c = bufferedReader.read()) != -1) {
                text.append((char) c);
            }

            String[] words = text.toString().split("\\s+");
            wordCount = words.length;

            System.out.println("WordCount is " + wordCount);
        }

        return wordCount;
    }

    // Հաշվել ֆայլում բոլոր սիմվոլների քանակը՝
    // ներառյալ բացատները և տողադարձերը։
    public int countCharacters(String path) throws IOException {
        String currentFolder = "C:/Users/User/IdeaProjects/Java OOP/untitled1/src/homework/fileHomeWork/";

        int charCount = 0;

        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(currentFolder + path))) {
            int c;

            while ((c = bufferedReader.read()) != -1) {
                charCount++;
            }

            System.out.println("character count is " + charCount);
        }

        return charCount;
    }
    // Հաշվել ֆայլում տողերի քանակը։
    public int countLines(String path) throws IOException {
        String currentFolder = "C:/Users/User/IdeaProjects/Java OOP/untitled1/src/homework/fileHomeWork/";

        BufferedReader reader = new BufferedReader(new FileReader(currentFolder + path));
        int lines = 0;
        while (reader.readLine() != null) lines++;
        reader.close();
        System.out.println("lines" + lines);
        return lines;
    }

    // Հաշվել տրված բառի հանդիպումների քանակը։
    // Մեծատառերն ու փոքրատառերը տարբերություն չպետք է ունենան։
    public int countWordOccurrences(String path, String word)
            throws IOException {
        String currentFolder = "C:/Users/User/IdeaProjects/Java OOP/untitled1/src/homework/fileHomeWork/";

        BufferedReader reader = new BufferedReader(new FileReader(currentFolder + path));
        int countWordOccurrences = 0;
        String line;
        while ((line = reader.readLine()) != null) {
            String[] words = line.split("[\\s,.!?]+");
            for (int i = 0; i < words.length; i++) {
                if (words[i].toUpperCase().replaceAll("[,.!?]", "").equals(word.toUpperCase().replaceAll("[,.!?]", ""))) {
                    countWordOccurrences++;
                }
            }
            ;
        }
        reader.close();
        System.out.println("count of " + word + " is " + countWordOccurrences);
        return countWordOccurrences;
    }

    // Գտնել և վերադարձնել ֆայլի ամենաերկար բառը։
    // Եթե ֆայլը դատարկ է, վերադարձնել դատարկ String։
    public String findLongestWord(String path) throws IOException {
        String currentFolder = "C:/Users/User/IdeaProjects/Java OOP/untitled1/src/homework/fileHomeWork/";

        BufferedReader reader = new BufferedReader(new FileReader(currentFolder + path));
        String line;
        String longestWord = "";

        while ((line = reader.readLine()) != null) {
            String[] words = line.split("[\\s,.!?]+");
            for (int i = 0; i < words.length; i++) {
                if (words[i].length() > longestWord.length()) {
                    longestWord = words[i];
                }
            }
            ;
        }
        reader.close();
        System.out.println(longestWord + " is the longest word in the text");

        return longestWord.isEmpty() ? " " : longestWord;
    }

    // Հաշվել ֆայլում տրված սիմվոլի հանդիպումների քանակը։
    public int countCharacter(String path, char c) throws IOException {
        String currentFolder = "C:/Users/User/IdeaProjects/Java OOP/untitled1/src/homework/fileHomeWork/";

        BufferedReader reader = new BufferedReader(new FileReader(currentFolder + path));
        String line;
        int countChar = 0;

        while ((line = reader.readLine()) != null) {
            char[] words = line.toCharArray();
            for (int i = 0; i < words.length; i++) {
                if (words[i] == c) {
                    countChar++;
                }
            }
            ;
        }
        reader.close();

        System.out.println("character count is " + countChar);
        return countChar;
    }

    // Գտնել ֆայլում ամենաերկար տողը և վերադարձնել այն։
    public String findLongestLine(String path) throws IOException {
        String currentFolder = "C:/Users/User/IdeaProjects/Java OOP/untitled1/src/homework/fileHomeWork/";

        BufferedReader reader = new BufferedReader(new FileReader(currentFolder + path));
        String line;
        String longestLine = "";

        while ((line = reader.readLine()) != null) {
            if (line.length() > longestLine.length()) {
                longestLine = line;
            }
        }
        System.out.println("longest line is " + longestLine);
        reader.close();
        return longestLine;
    }

    //    Bonus 1 — countSentences(String path)
    public int countSentences(String path) throws IOException {
        String currentFolder = "C:/Users/User/IdeaProjects/Java OOP/untitled1/src/homework/fileHomeWork/";

        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(currentFolder + path))) {
            int c;
            StringBuilder text = new StringBuilder();

            while ((c = bufferedReader.read()) != -1) {
                text.append((char) c);
            }
            String[] words = text.toString().split("[.?!]");
            int sentenceCount = words.length;
            System.out.println();
            System.out.println("Sentence Count  is " + sentenceCount);
        }
        return 0;
    }
//    Bonus 2 — replaceWord(String path, String oldWord, String newWord)

    public String replaceWord(String path, String word, String newWord)
            throws IOException {
        String currentFolder = "C:/Users/User/IdeaProjects/Java OOP/untitled1/src/homework/fileHomeWork/";

        BufferedReader reader = new BufferedReader(new FileReader(currentFolder + path));
        String line;
        StringBuilder text = new StringBuilder();

        while ((line = reader.readLine()) != null) {
            String[] words = line.split("[\\s,.!?]+");
            for (int i = 0; i < words.length; i++) {

                if (words[i].equalsIgnoreCase(word)) {
                    words[i] = newWord;
                    line = String.join(" ", words);
                }
            }
            ;
            text.append(line).append("\n");
        }

        reader.close();
        System.out.println( text.append(line).append("\n") +  "new text");
        return text.toString();
    }

//    Bonus 3 — writeAnalysisToFile(String path, String outputPath)
public void writeAnalysisToFile(String path, String outputPath)throws  IOException{
    String currentFolder = "C:/Users/User/IdeaProjects/Java OOP/untitled1/src/homework/fileHomeWork/";

    File myObj = new File(currentFolder, outputPath);
    if (myObj.createNewFile()) {
        System.out.println("File created");
    } else {
        System.out.println("File already exists");
    }
    try (BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(myObj))) {
        bufferedWriter.write("File Analysis Report");

        int words = countWords(path);
        int characters = countCharacters(path);
        int lines = countLines(path);

        String longestWord = findLongestWord(path);
        String longestLine = findLongestLine(path);
        bufferedWriter.newLine();
        bufferedWriter.newLine();

        bufferedWriter.write("Total words: " + words);
        bufferedWriter.newLine();
        bufferedWriter.write("Total characters: " + characters);
        bufferedWriter.newLine();

        bufferedWriter.write("Total lines: " + lines);
        bufferedWriter.newLine();

        bufferedWriter.write("Longest word: " + longestWord);
        bufferedWriter.newLine();

        bufferedWriter.write("Longest line: " + longestLine);
    }
};}


