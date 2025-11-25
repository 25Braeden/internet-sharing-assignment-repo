/*
Honor Code: I will practice academic and personal integrity and excellence of character and expect the same from others
Name: Braeden Audlin | Email: baudlin@mocs.flsouthern.edu | Course: CSC 3280 | Program 5
*/
public class FSCstudent {
  // Data Members (per UML)
  private String firstName;
  private String lastName;
  private int MACnumber;
  private int broadcastRange;
  private int x;
  private int y;
  private int numLinks;
  private FSCscLinkedDevices allowedMACs;
  private FSCstudent right;
  private FSCstudent left;

  // Constructors
  public FSCstudent(String firstName, String lastName, int MACnumber, int broadcastRange, int x, int y) {
    this.firstName = firstName;
    this.lastName = lastName;
    this.MACnumber = MACnumber;
    this.broadcastRange = broadcastRange;
    this.x = x;
    this.y = y;
    this.numLinks = 0;
    this.allowedMACs = new FSCscLinkedDevices();
    this.right = null;
    this.left = null;
  }

  // Accessors
  public String getFirstName() { return firstName; }
  public String getLastName() { return lastName; }
  public int getMACnumber() { return MACnumber; }
  public int getBroadcastRange() { return broadcastRange; }
  public int getX() { return x; }
  public int getY() { return y; }
  public int getNumLinks() { return numLinks; }
  public FSCscLinkedDevices getAllowedMACs() { return allowedMACs; }
  public FSCstudent getRight() { return right; }
  public FSCstudent getLeft() { return left; }

  // Mutators
  public void setFirstName(String firstName) { this.firstName = firstName; }
  public void setLastName(String lastName) { this.lastName = lastName; }
  public void setMACnumber(int MACnumber) { this.MACnumber = MACnumber; }
  public void setBroadcastRange(int broadcastRange) { this.broadcastRange = broadcastRange; }
  public void setX(int x) { this.x = x; }
  public void setY(int y) { this.y = y; }
  public void setAllowedMACs(FSCscLinkedDevices allowedMACs) { this.allowedMACs = allowedMACs; }
  public void setRight(FSCstudent right) { this.right = right; }
  public void setLeft(FSCstudent left) { this.left = left; }

  // Link counters helpers
  public void incrementLinks() { this.numLinks++; }
  public void decrementLinks() { if (this.numLinks > 0) this.numLinks--; }
}
