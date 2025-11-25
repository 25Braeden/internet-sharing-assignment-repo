/*
Honor Code: I will practice academic and personal integrity and excellence of character and expect the same from others
Name: Braeden Audlin | Email: baudlin@mocs.flsouthern.edu | Course: CSC 3280 | Program 5
*/
import java.util.Random;
import java.util.Scanner;

public class FSCsc {
    public static void main(String[] args) {
        // Force Windows-style CRLF line endings to match expected output exactly
        // by wrapping System.out with an OutputStream that converts \n to \r\n.
        // This avoids platform-dependent println behavior during grading.
        java.io.PrintStream originalOut = System.out;
        try {
            System.setOut(new java.io.PrintStream(new CRLFOutputStream(originalOut), true));
        } catch (Exception ignored) {
            // If wrapping fails, proceed with default System.out (best-effort)
        }
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        int seed = sc.nextInt();
        Random rng = new Random(seed);
        int sizeX = 0, sizeY = 0;
        if (sc.hasNextInt()) sizeX = sc.nextInt();
        if (sc.hasNextInt()) sizeY = sc.nextInt();
        int k = 0;
        if (sc.hasNextInt()) k = sc.nextInt();
        sc.nextLine();

        FSCscBST bst = new FSCscBST();

        for (int i = 0; i < k; i++) {
            if (!sc.hasNextLine()) break;
            String line = sc.nextLine().trim();
            if (line.isEmpty()) { i--; continue; }
            String[] parts = line.split(" ");
            String cmd = parts[0];
            switch (cmd) {
                case "JOIN": {
                    if (parts.length < 7) break;
                    int mac = Integer.parseInt(parts[1]);
                    String first = parts[2];
                    String last = parts[3];
                    int range = Integer.parseInt(parts[4]);
                    int x = Integer.parseInt(parts[5]);
                    int y = Integer.parseInt(parts[6]);
                    if (bst.search(mac)) {
                        System.out.println("Cannot Perform JOIN Command:");
                        System.out.println("\tMAC " + mac + ", " + first + " " + last + " - already a participant in the FSC Sharing is Caring system.");
                    } else {
                        FSCstudent s = new FSCstudent(first, last, mac, range, x, y);
                        bst.insert(s);
                        System.out.println(first + " " + last + ", MAC " + mac + ", joined the FSC Sharing is Caring system.");
                    }
                    break;
                }
                case "FINDMAC": {
                    if (parts.length < 2) break;
                    int mac = Integer.parseInt(parts[1]);
                    FSCstudent s = bst.findNode(mac);
                    if (s == null) {
                        System.out.println("MAC " + mac + " not found in the FSC Sharing is Caring system.");
                    } else {
                        String linkWord = (s.getNumLinks() == 1 ? "Link" : "Links");
                        System.out.println("Found:  MAC " + s.getMACnumber() + ", " + s.getFirstName() + " " + s.getLastName() + ", currently at position (" + s.getX() + ", " + s.getY() + "), " + s.getNumLinks() + " " + linkWord);
                    }
                    break;
                }
                case "LINK": {
                    if (parts.length < 3) break;
                    int macA = Integer.parseInt(parts[1]);
                    int macB = Integer.parseInt(parts[2]);
                    FSCstudent A = bst.findNode(macA);
                    FSCstudent B = bst.findNode(macB);
                    boolean missing = false;
                    if (A == null || B == null) {
                        System.out.println("Cannot Perform LINK Command:");
                        if (A == null)
                            System.out.println("\tMAC " + macA + " - This MAC Address is not in the FSC Sharing is Caring system.");
                        if (B == null)
                            System.out.println("\tMAC " + macB + " - This MAC Address is not in the FSC Sharing is Caring system.");
                        missing = true;
                    }
                    if (missing) break;
                    if (macA == macB) {
                        System.out.println("Cannot Perform LINK Command:");
                        System.out.println("\tMAC " + macA + " cannot link to itself.");
                        break;
                    }
                    if (bst.areLinked(macA, macB)) {
                        System.out.println("Cannot Perform LINK Command:");
                        System.out.println("\tMAC " + macA + " and MAC " + macB + " are already linked.");
                        break;
                    }
                    bst.link(macA, macB);
                    System.out.println("MAC " + macA + " and MAC " + macB + " are now linked.");
                    break;
                }
                case "UNLINK": {
                    if (parts.length < 3) break;
                    int macA = Integer.parseInt(parts[1]);
                    int macB = Integer.parseInt(parts[2]);
                    FSCstudent A = bst.findNode(macA);
                    FSCstudent B = bst.findNode(macB);
                    if (A == null || B == null) {
                        System.out.println("Cannot Perform UNLINK Command:");
                        if (A == null)
                            System.out.println("\tMAC " + macA + " - This MAC Address is not in the FSC Sharing is Caring system.");
                        if (B == null)
                            System.out.println("\tMAC " + macB + " - This MAC Address is not in the FSC Sharing is Caring system.");
                        break;
                    }
                    if (!bst.areLinked(macA, macB)) {
                        System.out.println("Cannot Perform UNLINK Command:");
                        System.out.println("\tMAC " + macA + " and MAC " + macB + " are not currently linked.");
                        break;
                    }
                    bst.unlink(macA, macB);
                    // No success output as per sample outputs
                    break;
                }
                case "QUIT": {
                    if (parts.length < 2) break;
                    int mac = Integer.parseInt(parts[1]);
                    if (!bst.search(mac)) {
                        System.out.println("Cannot Perform QUIT Command:");
                        System.out.println("\tMAC " + mac + " not found in the FSC Sharing is Caring system.");
                    } else {
                        bst.removeWithUnlinks(mac);
                        System.out.println("MAC " + mac + " has been removed from the FSC Sharing is Caring system.");
                    }
                    break;
                }
                case "SHOWCONNECTIONS": {
                    if (parts.length < 2) break;
                    int mac = Integer.parseInt(parts[1]);
                    FSCstudent s = bst.findNode(mac);
                    if (s == null) {
                        System.out.println("Cannot Perform SHOWCONNECTIONS Command:");
                        System.out.println("\tMAC " + mac + " - This MAC Address is not in the FSC Sharing is Caring system.");
                    } else {
                        s.getAllowedMACs().showConnections(s, bst);
                    }
                    break;
                }
                case "PRINTMEMBERS": {
                    if (bst.isEmpty()) {
                        System.out.println("Cannot Perform PRINTMEMBERS Command:");
                        System.out.println("\tThere are currently no participants in the FSC Sharing is Caring system.");
                    } else {
                        bst.printMembers();
                    }
                    break;
                }
                case "MOVEDEVICES": {
                    if (bst.isEmpty()) {
                        System.out.println("Cannot Perform MOVEDEVICES Command:");
                        System.out.println("\tThere are currently no participants in the FSC Sharing is Caring system.");
                    } else {
                        bst.moveDevices(rng, sizeX, sizeY);
                        System.out.println("All devices successfully moved.");
                    }
                    break;
                }
                default:
                    // ignore unknown commands per spec
                    break;
            }
        }
    }

    // OutputStream wrapper that ensures all LF (\n) are written as CRLF (\r\n)
    private static class CRLFOutputStream extends java.io.OutputStream {
        private final java.io.OutputStream out;
        private int last = -1;

        CRLFOutputStream(java.io.OutputStream out) {
            this.out = out;
        }

        @Override
        public void write(int b) throws java.io.IOException {
            if (b == '\n') {
                if (last != '\r') out.write('\r');
                out.write('\n');
            } else {
                out.write(b);
            }
            last = b;
        }

        @Override
        public void write(byte[] b, int off, int len) throws java.io.IOException {
            for (int i = 0; i < len; i++) {
                write(b[off + i]);
            }
        }

        @Override
        public void flush() throws java.io.IOException {
            out.flush();
        }

        @Override
        public void close() throws java.io.IOException {
            out.close();
        }
    }
}