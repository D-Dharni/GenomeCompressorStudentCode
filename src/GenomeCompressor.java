/******************************************************************************
 *  Compilation:  javac GenomeCompressor.java
 *  Execution:    java GenomeCompressor - < input.txt   (compress)
 *  Execution:    java GenomeCompressor + < input.txt   (expand)
 *  Dependencies: BinaryIn.java BinaryOut.java
 *  Data files:   genomeTest.txt
 *                virus.txt
 *
 *  Compress or expand a genomic sequence using a 2-bit code.
 ******************************************************************************/

/**
 *  The {@code GenomeCompressor} class provides static methods for compressing
 *  and expanding a genomic sequence using a 2-bit code.
 *
 *  @author Robert Sedgewick
 *  @author Kevin Wayne
 *  @author Zach Blick
 */
public class GenomeCompressor {

    /**
     * Reads a sequence of 8-bit extended ASCII characters over the alphabet
     * { A, C, T, G } from standard input; compresses and writes the results to standard output.
     */
    public static void compress() {
        // Read in the string
        String str = BinaryStdIn.readString();
        int length = str.length();

        // Let code know how many bits it needs to decode
        BinaryStdOut.write(length);

        for (int i = 0; i < length; i++) {
            char nucleotide = str.charAt(i);

            // Use A = 00, C = 10, G = 01, T = 11
            if (nucleotide == 'A') {
                BinaryStdOut.write(false);
                BinaryStdOut.write(false);
            }
            else if (nucleotide == 'C') {
                BinaryStdOut.write(true);
                BinaryStdOut.write(false);
            }
            else if (nucleotide == 'G') {
                BinaryStdOut.write(false);
                BinaryStdOut.write(true);
            }
            else {
                BinaryStdOut.write(true);
                BinaryStdOut.write(true);
            }
        }
        BinaryStdOut.close();
    }

    /**
     * Reads a binary sequence from standard input; expands and writes the results to standard output.
     */
    public static void expand() {
        // Int for when to stop
        int stop = BinaryStdIn.readInt();

        for (int i = 0; i < stop; i++) {
            // Get the two bits
            boolean firstBit = BinaryStdIn.readBoolean();
            boolean secondBit = BinaryStdIn.readBoolean();

            // Check cases
            if (!firstBit && !secondBit) {
                BinaryStdOut.write('A');
            }
            else if (firstBit && !secondBit) {
                BinaryStdOut.write('C');
            }
            // Don't need to include the second bit because it has to be true
            else if (!firstBit) {
                BinaryStdOut.write('G');
            }
            else {
                BinaryStdOut.write('T');
            }
        }
        BinaryStdOut.close();
    }


    /**
     * Main, when invoked at the command line, calls {@code compress()} if the command-line
     * argument is "-" an {@code expand()} if it is "+".
     *
     * @param args the command-line arguments
     */
    public static void main(String[] args) {

        if      (args[0].equals("-")) compress();
        else if (args[0].equals("+")) expand();
        else throw new IllegalArgumentException("Illegal command line argument");
    }
}