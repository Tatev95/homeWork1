package homework.fileHomeWork;

import java.io.IOException;

public class FileAnalyzerMain {
    public static void main(String[] args) {
        FileAnalyzer analyzer = new FileAnalyzer();
        try {
            analyzer.readFile("myFile.txt");
        } catch (IOException e) {
            e.printStackTrace();
        }

        try {
            analyzer.countWords("myFile.txt");
        } catch (IOException e) {
            e.printStackTrace();
        }

        try {
            analyzer.countCharacters("myFile.txt");
        } catch (IOException e) {
            e.printStackTrace();
        }

        try {
            analyzer.countLines("myFile.txt");
        } catch (IOException e) {
            e.printStackTrace();
        }


        try {
            analyzer.countWordOccurrences("myFile.txt", "java");
        } catch (IOException e) {
            e.printStackTrace();
        }

        try {
            analyzer.findLongestWord("myFile.txt");
        } catch (IOException e) {
            e.printStackTrace();
        }

        try {
            analyzer.countCharacter("myFile.txt", ';');
        } catch (IOException e) {
            e.printStackTrace();
        }

        try {
            analyzer.findLongestLine("myFile.txt");
        } catch (IOException e) {
            e.printStackTrace();
        }
        try {
            analyzer.countSentences("myFile.txt");
        } catch (IOException e) {
            e.printStackTrace();
        }

        try {
            analyzer.replaceWord("myFile.txt", "java", "JS");
        } catch (IOException e) {
            e.printStackTrace();
        }

        try {
            analyzer.writeAnalysisToFile("myFile.txt","analysis.txt");
        } catch (IOException e) {
            e.printStackTrace();
        }


    }
}

