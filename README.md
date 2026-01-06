# Huffman & Fixed-Length Encoding Project (CPCS324 - Part 2)

## Project Overview
This Java project demonstrates text compression and decompression using two encoding methods: Huffman coding and Fixed-Length (baseline) encoding.  
It generates random text files of different sizes, compresses them, and measures performance metrics such as compression ratio, encoding time, and decoding time.

## Features
- Generate random text files of sizes:
  - 50 KB
  - 200 KB
  - 1 MB
- Implement Huffman coding:
  - Calculate character frequencies
  - Build Huffman tree
  - Generate prefix-free Huffman codes
  - Encode and decode text
- Implement Fixed-Length (baseline) encoding:
  - Assign 8-bit codes for all characters
  - Encode and decode text
- Measure performance:
  - Original size (bytes)
  - Compressed size (bytes)
  - Compression ratio
  - Encoding and decoding time (nanoseconds → milliseconds)
- Display character-to-code mappings in tables
- Compare Huffman and Fixed-Length encoding results

## Files
- `CPCS324_Part2.java` – Main program implementing random text generation, Huffman and Fixed-Length encoding, decoding, and performance measurement  
- Helper classes:
  - `Node` – Represents a node in the Huffman tree  
  - `PerformanceRecord` – Stores encoding/decoding performance metrics

## Topics Covered
- Random text generation
- Huffman coding algorithm
- Fixed-Length encoding
- PriorityQueue and Comparator usage
- Tree traversal for generating codes
- String manipulation
- File I/O (`PrintWriter`)
- Measuring performance with `System.nanoTime()`
- Data structures: Map, List, Queue
- Object-Oriented Programming (OOP)
