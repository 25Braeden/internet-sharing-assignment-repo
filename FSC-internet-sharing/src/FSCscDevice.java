/*
Honor Code: I will practice academic and personal integrity and excellence of character and expect the same from others
Name: Braeden Audlin | Email: baudlin@mocs.flsouthern.edu | Course: CSC 3280 | Program 5
*/
public class FSCscDevice {
  private int MACnumber;
  private FSCscDevice next;

  public FSCscDevice(int MACnumber) {
    this.MACnumber = MACnumber;
    this.next = null;
  }

  public int getMACnumber() { return MACnumber; }
  public FSCscDevice getNext() { return next; }
  public void setMACnumber(int MACnumber) { this.MACnumber = MACnumber; }
  public void setNext(FSCscDevice next) { this.next = next; }
}
