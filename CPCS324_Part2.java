package cpcs324_part2;

import java.io.*;
import java.util.*;
//=====================================================================
class Node {

    Character ch;
    int freq;
    Node left, right;

    Node(Character ch, int freq, Node left, Node right) {
        this.ch = ch;
        this.freq = freq;
        this.left = left;
        this.right = right;
    }

    boolean isLeaf() {
        return left == null && right == null;
    }
}
//=====================================================================
//Class to save performance data for eatch test
class PerformanceRecord { 
    String fileName;
    String method;
    long originalSize; //bytes
    long compressedSize; //bytes
    double compressionRatio;
    long encodeTime; //nano second
    long decodeTime; //nano second

    public PerformanceRecord(String fileName, String method, long originalSize, long compressedSize, double compressionRatio, long encodeTime, long decodeTime) {
        this.fileName = fileName;
        this.method = method;
        this.originalSize = originalSize;
        this.compressedSize = compressedSize;
        this.compressionRatio = compressionRatio;
        this.encodeTime = encodeTime;
        this.decodeTime = decodeTime;
    }
}
//=====================================================================

public class CPCS324_Part2 {
static List<PerformanceRecord> allResults = new ArrayList<>();// list for all performance mesurmants
// For comparing the nodes
    static class ImplementComparator implements Comparator<Node> {

        @Override
        public int compare(Node x, Node y) {
            return x.freq - y.freq;
        }
    }

    //=====================================================================
    public static String generateRandomText(int length) {
        String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        Random random = new Random();
        StringBuilder sb = new StringBuilder(length);

        for (int i = 0; i < length; i++) {
            int index = random.nextInt(characters.length());
            sb.append(characters.charAt(index));
        }
        return sb.toString();
    }
    //=====================================================================

    public static void main(String[] args) throws FileNotFoundException {
        // Requirement 1
        // --------------------- 50KB ---------------------
        int size1 = 50000; // number of characters 
        String randomText1 = generateRandomText(size1);
        System.out.println("Generated text length: " + randomText1.length());
        // Optionally, save to a file 
        File Random1 = new File("Random_50KB_txt1");
        try (PrintWriter writer = new PrintWriter(Random1)) {
            writer.print(randomText1);
            writer.flush();
            writer.close();
        }
        // --------------------- 200KB ---------------------
        int size2 = 200000; // number of characters 
        String randomText2 = generateRandomText(size2);
        System.out.println("Generated text length: " + randomText2.length());
        // Optionally, save to a file 
        File Random2 = new File("Random_200KB_txt2");
        try (PrintWriter writer = new PrintWriter(Random2)) {
            writer.print(randomText2);
            writer.flush();
            writer.close();
        }
        // ---------------- 1MB == 1024KB -----------------
        int size3 = 1024000; // number of characters 
        String randomText3 = generateRandomText(size3);
        System.out.println("Generated text length: " + randomText3.length());
        // Optionally, save to a file 
        File Random3 = new File("Random_1MB_txt3");
        try (PrintWriter writer = new PrintWriter(Random3)) {
            writer.print(randomText3);
            writer.flush();
            writer.close();
        }        
        System.out.println("\n--- Starting Huffman and Fixed-Length Encoding/Decoding ---\n");
        
        //Requirement 2 : Implement Huffman coding 
        //a.Calculate the frequency of each character in the file.
        long startTimeFreq1 = System.nanoTime();
        Map<Character, Integer> charFreq1 = new HashMap<>();
        for (char c : randomText1.toCharArray()) {
            charFreq1.put(c, charFreq1.getOrDefault(c, 0) + 1);
        }
        long endTimeFreq1 = System.nanoTime();
        long TimeFreq1 = endTimeFreq1 - startTimeFreq1;
        
        long startTimeFreq2 = System.nanoTime();
        Map<Character, Integer> charFreq2 = new HashMap<>();
        for (char c : randomText2.toCharArray()) {
            charFreq2.put(c, charFreq2.getOrDefault(c, 0) + 1);
        }
        long endTimeFreq2 = System.nanoTime();
        long TimeFreq2 = endTimeFreq2 - startTimeFreq2;
        
        long startTimeFreq3 = System.nanoTime();
        Map<Character, Integer> charFreq3 = new HashMap<>();
        for (char c : randomText3.toCharArray()) {
            charFreq3.put(c, charFreq3.getOrDefault(c, 0) + 1);
        }
        long endTimeFreq3 = System.nanoTime();
        long TimeFreq3 = endTimeFreq3 - startTimeFreq3;
        
        //b. Store all characters and their frequencies in a priority queue sorted in 
        // ascending order. This is to allow quick access to the smallest frequencies 
        // when building the Huffman tree. //CHATFREQ instead of COUNTER
        PriorityQueue<Node> q1 = new PriorityQueue<>(charFreq1.size(), new ImplementComparator());
        for (Map.Entry<Character, Integer> n : charFreq1.entrySet()) {
            Node node = new Node(n.getKey(), n.getValue(), null, null);
            q1.add(node);
        }
        PriorityQueue<Node> q2 = new PriorityQueue<>(charFreq2.size(), new ImplementComparator());
        for (Map.Entry<Character, Integer> n : charFreq2.entrySet()) {
            Node node = new Node(n.getKey(), n.getValue(), null, null);
            q2.add(node);
        }
        PriorityQueue<Node> q3 = new PriorityQueue<>(charFreq3.size(), new ImplementComparator());
        for (Map.Entry<Character, Integer> n : charFreq3.entrySet()) {
            Node node = new Node(n.getKey(), n.getValue(), null, null);
            q3.add(node);
        }
        //c. Build the Huffman tree. You are allowed to use Java’s PriorityQueue to 
        // build the Huffman tree. 
        long startTimeTree1 = System.nanoTime();
        while (q1.size() > 1) {
            Node Left = q1.poll();
            Node Right = q1.poll();
            int sumFreq = Left.freq + Right.freq;
            Node sumNode = new Node(null, sumFreq, Left, Right);
            q1.add(sumNode);
        }
        long endTimeTree1 = System.nanoTime();
        long treeTime1 = endTimeTree1 - startTimeTree1;
        Node root1 = q1.poll();
        System.out.println("Char | Huffman codeword (File 1)");
        System.out.println("----------------------");
        displayTable(root1, " ");

        long startTimeTree2 = System.nanoTime();
        while (q2.size() > 1) {
            Node Left = q2.poll();
            Node Right = q2.poll();
            int sumFreq = Left.freq + Right.freq;
            Node sumNode = new Node(null, sumFreq, Left, Right);
            q2.add(sumNode);
        }
        long endTimeTree2 = System.nanoTime();
        long treeTime2 = endTimeTree2 - startTimeTree2;
        Node root2 = q2.poll();
        System.out.println("Char | Huffman codeword (File 2)");
        System.out.println("----------------------");
        displayTable(root2, " ");

        long startTimeTree3 = System.nanoTime();
        while (q3.size() > 1) {
            Node Left = q3.poll();
            Node Right = q3.poll();
            int sumFreq = Left.freq + Right.freq;
            Node sumNode = new Node(null, sumFreq, Left, Right);
            q3.add(sumNode);
        }
        long endTimeTree3 = System.nanoTime();
        long treeTime3 = endTimeTree3 - startTimeTree3;
        Node root3 = q3.poll();
        System.out.println("Char | Huffman codeword (File 3)");
        System.out.println("----------------------");
        displayTable(root3, " ");
        // ------------------------------------------------------------------------
        // HUFFMAN ENCODING + DECODING TEST
        // ------------------------------------------------------------------------
        Map<Character, String> huffMap = new HashMap<>();

        // For randomText1
        generateCodes(root1, "", huffMap);
        long startTimeHuffEncode1 = System.nanoTime();
        String huffEncoded1 = encode(randomText1, huffMap);
        long endTimeHuffEncode1 = System.nanoTime();
        long encodeTimeHuff1 = (endTimeHuffEncode1 - startTimeHuffEncode1) + treeTime1 + TimeFreq1;
        
        long startTimeHuffDecode1 = System.nanoTime();
        String huffDecoded1 = huffmanDecode(huffEncoded1, root1);
        long endTimeHuffDecode1 = System.nanoTime();
        long decodeTimeHuff1 = endTimeHuffDecode1 - startTimeHuffDecode1;

        System.out.println("\nOriginal Text 1 length (chars): " + randomText1.length());
        System.out.println("\nHuffman Encoded Text 1 length (bits): " + huffEncoded1.length());
        System.out.println("\nHuffman Decoded Text 1 length (chars): " + huffDecoded1.length());
        System.out.println("\nText before encoding equals text after decoding? " + randomText1.equals(huffDecoded1));

        
        // For randomText2
        huffMap.clear();
        generateCodes(root2, "", huffMap);
        long startTimeHuffEncode2 = System.nanoTime();
        String huffEncoded2 = encode(randomText2, huffMap);
        long endTimeHuffEncode2 = System.nanoTime();
        long encodeTimeHuff2 = (endTimeHuffEncode2 - startTimeHuffEncode2) + treeTime2 + TimeFreq2;
        
        long startTimeHuffDecode2 = System.nanoTime();
        String huffDecoded2 = huffmanDecode(huffEncoded2, root2);
        long endTimeHuffDecode2 = System.nanoTime();
        long decodeTimeHuff2 = endTimeHuffDecode2 - startTimeHuffDecode2;

        System.out.println("\nOriginal Text 2 length (chars): " + randomText2.length());
        System.out.println("\nHuffman Encoded Text 2 length (bits): " + huffEncoded2.length());
        System.out.println("\nHuffman Decoded Text 2 length (chars): " + huffDecoded2.length());
        System.out.println("\nText before encoding equals text after decoding? " + randomText2.equals(huffDecoded2));

        // For randomText3
        huffMap.clear();
        generateCodes(root3, "", huffMap);
        long startTimeHuffEncode3 = System.nanoTime();
        String huffEncoded3 = encode(randomText3, huffMap);
        long endTimeHuffEncode3 = System.nanoTime();
        long encodeTimeHuff3 = (endTimeHuffEncode3 - startTimeHuffEncode3) + treeTime3 + TimeFreq3;
        
        long startTimeHuffDecode3 = System.nanoTime();
        String huffDecoded3 = huffmanDecode(huffEncoded3, root3);
        long endTimeHuffDecode3 = System.nanoTime();
        long decodeTimeHuff3 = endTimeHuffDecode3 - startTimeHuffDecode3;
        

        System.out.println("\nOriginal Text 3 length (chars): " + randomText3.length());
        System.out.println("\nHuffman Encoded Text 3 length (bits): " + huffEncoded3.length());
        System.out.println("\nHuffman Decoded Text 3 length (chars): " + huffDecoded3.length());
        System.out.println("\nText before encoding equals text after decoding? " + randomText3.equals(huffDecoded3));

        // ------------------------------------------------------------------------
        // FIXED-LENGTH ENCODING + DECODING TEST
        // ------------------------------------------------------------------------
        Map<Character, String> fixedMap1 = new HashMap<>();
        for (Character c : charFreq1.keySet()) {
            String bin = String.format("%8s", Integer.toBinaryString(c)).replace(' ', '0');
            fixedMap1.put(c, bin);
        }
        System.out.println("\nChar | Fixed-length codeword 1");
        System.out.println("----------------------------");
        fixedMap1.entrySet().stream().sorted(Map.Entry.comparingByKey()).forEach(e -> System.out.println(e.getKey() + "   |   " + e.getValue()));

        Map<Character, String> fixedMap2 = new HashMap<>();
        for (Character c : charFreq2.keySet()) {
            String bin = String.format("%8s", Integer.toBinaryString(c)).replace(' ', '0');
            fixedMap2.put(c, bin);
        }
        System.out.println("\nChar | Fixed-length codeword 2");
        System.out.println("----------------------------");
        fixedMap2.entrySet().stream().sorted(Map.Entry.comparingByKey()).forEach(e -> System.out.println(e.getKey() + "   |   " + e.getValue()));

        Map<Character, String> fixedMap3 = new HashMap<>();
        for (Character c : charFreq3.keySet()) {
            String bin = String.format("%8s", Integer.toBinaryString(c)).replace(' ', '0');
            fixedMap3.put(c, bin);
        }
        System.out.println("\nChar | Fixed-length codeword 3");
        System.out.println("----------------------------");
        fixedMap3.entrySet().stream().sorted(Map.Entry.comparingByKey()).forEach(e -> System.out.println(e.getKey() + "   |   " + e.getValue()));

        // File 1 Fixed
        long startTimeFixedEncode1 = System.nanoTime();
        String fixedEncoded1 = fixedEncode(randomText1, fixedMap1);
        long endTimeFixedEncode1 = System.nanoTime();
        long encodeTimeFixed1 = endTimeFixedEncode1 - startTimeFixedEncode1;
        
        long startTimeFixedDecode1 = System.nanoTime();
        String fixedDecoded1 = fixedDecode(fixedEncoded1);
        long endTimeFixedDecode1 = System.nanoTime();
        long decodeTimeFixed1 = endTimeFixedDecode1 - startTimeFixedDecode1;
        
        System.out.println("\nFixed-Length Encoded Text 1 length (bits): " + fixedEncoded1.length());
        System.out.println("\nText before encoding equals text after decoding? " + randomText1.equals(fixedDecoded1));

        // File 2 Fixed
        long startTimeFixedEncode2 = System.nanoTime();
        String fixedEncoded2 = fixedEncode(randomText2, fixedMap2);
        long endTimeFixedEncode2 = System.nanoTime();
        long encodeTimeFixed2 = endTimeFixedEncode2 - startTimeFixedEncode2;
        
        long startTimeFixedDecode2 = System.nanoTime();
        String fixedDecoded2 = fixedDecode(fixedEncoded2);
        long endTimeFixedDecode2 = System.nanoTime();
        long decodeTimeFixed2 = endTimeFixedDecode2 - startTimeFixedDecode2;
    
        System.out.println("\nFixed-Length Encoded Text 2 length (bits): " + fixedEncoded2.length());
        System.out.println("\nText before encoding equals text after decoding? " + randomText2.equals(fixedDecoded2));

        // File 3 Fixed
        long startTimeFixedEncode3 = System.nanoTime();
        String fixedEncoded3 = fixedEncode(randomText3, fixedMap3);
        long endTimeFixedEncode3 = System.nanoTime();
        long encodeTimeFixed3 = endTimeFixedEncode3 - startTimeFixedEncode3;
        
        long startTimeFixedDecode3 = System.nanoTime();
        String fixedDecoded3 = fixedDecode(fixedEncoded3);
        long endTimeFixedDecode3 = System.nanoTime();
        long decodeTimeFixed3 = endTimeFixedDecode3 - startTimeFixedDecode3;
        
        System.out.println("\nFixed-Length Encoded Text 3 length (bits): " + fixedEncoded3.length());
        System.out.println("\nText before encoding equals text after decoding? " + randomText3.equals(fixedDecoded3));

        //=====================================================================
        // CALL REQUIREMENT 3 PERFORMANCE MEASUREMENT
        //=====================================================================
      
        measurePerformance("Random_50KB_txt1", randomText1.length(), huffEncoded1.length(), fixedEncoded1.length(), encodeTimeHuff1, decodeTimeHuff1, encodeTimeFixed1, decodeTimeFixed1);
        measurePerformance("Random_200KB_txt2", randomText2.length(), huffEncoded2.length(), fixedEncoded2.length(), encodeTimeHuff2, decodeTimeHuff2, encodeTimeFixed2, decodeTimeFixed2);
        measurePerformance("Random_1MB_txt3", randomText3.length(), huffEncoded3.length(), fixedEncoded3.length(), encodeTimeHuff3, decodeTimeHuff3, encodeTimeFixed3, decodeTimeFixed3); 
        printFinalPerformanceTable();
    }

    // d. Generate the prefix-free codewords (left branch:0 and right branch:1) 
    // e. Display a table that showing each character alongside its corresponding 
    // Huffman codeword as follows.
    public static void displayTable(Node root, String s) {
        if (root.isLeaf()) {
            System.out.println(root.ch + "   |  " + s);
            return;
        }
        displayTable(root.left, s + "0");
        displayTable(root.right, s + "1");
    }

    public static void generateCodes(Node root, String s, Map<Character, String> map) {
        if (root.isLeaf()) {
            map.put(root.ch, s);
            return;
        }
        generateCodes(root.left, s + "0", map);
        generateCodes(root.right, s + "1", map);
    }

    public static String fixedEncode(String text, Map<Character, String> map) {
        StringBuilder sb = new StringBuilder();
        for (char c : text.toCharArray()) {
            sb.append(map.get(c));
        }
        return sb.toString();
    }

    public static String fixedDecode(String bits) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i <= bits.length()- 8; i += 8) {
            String byteStr = bits.substring(i, i + 8);
            int ascii = Integer.parseInt(byteStr, 2);
            sb.append((char) ascii);
        }
        return sb.toString();
    }

    public static String encode(String text, Map<Character, String> map) {
        StringBuilder sb = new StringBuilder();
        for (char c : text.toCharArray()) {
            sb.append(map.get(c));
        }
        return sb.toString();
    }

    public static String huffmanDecode(String bits, Node root) {
        StringBuilder sb = new StringBuilder();
        Node current = root;
        for (char b : bits.toCharArray()) {
            if (b == '0') {
                current = current.left;
            } else {
                current = current.right;
            }

            if (current.isLeaf()) {
                sb.append(current.ch);
                current = root;
            }
        }
        return sb.toString();
    }
    

    //=====================================================================
    //=====================================================================
    // REQUIREMENT 3 – PERFORMANCE MEASUREMENT
    //=====================================================================
    /*
    Requirement 3:
    Measure performance of BOTH encoding methods (Huffman + Fixed-length)
    For each of the 3 files:
       - Calculate original size in bits
       - Calculate encoded size in bits
       - Calculate compression ratio
    Print results in a clear table-like format
    */
    public static void measurePerformance(String fileName, int originalCharCount, int huffmanBits, int fixedBits, long encodeTimeHuff, long decodeTimeHuff, long encodeTimeFixed, long decodeTimeFixed) { 
        // Original size (each char = 8 bits)
        long originalSizeByte = originalCharCount;

        // Huffman encoded size
        long huffmanSizeByte = (long) Math.ceil(huffmanBits / 8.0);

        // Fixed-length encoded size
        long fixedSizeByte = (long) Math.ceil(fixedBits / 8.0);

        double huffmanRatio = (double) huffmanSizeByte / originalSizeByte;
        double fixedRatio = (double) fixedSizeByte / originalSizeByte;

        allResults.add(new PerformanceRecord(fileName, "Huffman", originalSizeByte, huffmanSizeByte, huffmanRatio, encodeTimeHuff, decodeTimeHuff));
        allResults.add(new PerformanceRecord(fileName, "Baseline", originalSizeByte, fixedSizeByte, fixedRatio, encodeTimeFixed, decodeTimeFixed));
    }

    public static void printFinalPerformanceTable() {
        System.out.println("\n\n=========================================================================================================================================");
        System.out.println("| " + String.format("%-17s", "File Name") + " | " + String.format("%-10s", "Method") + " | " 
                + String.format("%-15s", "Original Size (B)") + " | " + String.format("%-17s", "Comp. Size (B)") + " | " 
                + String.format("%-15s", "Compression Ratio") + " | " + String.format("%-15s", "Encode Time (ms)") + " | " 
                + String.format("%-18s", "Decode Time (ms)") + " |");
        System.out.println("=========================================================================================================================================");

        for (PerformanceRecord record : allResults) {
            double encodeTimeMs = record.encodeTime / 1_000_000.0;
            double decodeTimeMs = record.decodeTime / 1_000_000.0;
            
            System.out.println("| " + String.format("%-17s", record.fileName) + " | " + String.format("%-10s", record.method) + " | "
                    + String.format("%-17d", record.originalSize) + " | " + String.format("%-17d", record.compressedSize) + " | "
                    + String.format("%-17.4f", record.compressionRatio) + " | "
                    + String.format("%-17.3f", encodeTimeMs) + " | " + String.format("%-17.3f", decodeTimeMs) + " |");
        }
        System.out.println("=========================================================================================================================================");
    }
}
