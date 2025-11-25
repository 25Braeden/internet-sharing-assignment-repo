/*
Honor Code: I will practice academic and personal integrity and excellence of character and expect the same from others
Name: Braeden Audlin | Email: baudlin@mocs.flsouthern.edu | Course: CSC 3280 | Program 5
*/
import java.util.ArrayList;
import java.util.List;

public class FSCscLinkedDevices {
  private FSCscDevice head;

  public FSCscLinkedDevices() {
    this.head = null;
  }

  public boolean isEmpty() { return head == null; }

  public boolean contains(int mac) {
    FSCscDevice cur = head;
    while (cur != null) {
      if (cur.getMACnumber() == mac) return true;
      if (cur.getMACnumber() > mac) return false; // sorted shortcut
      cur = cur.getNext();
    }
    return false;
  }

  // Insert MAC in sorted ascending order. Return true if inserted, false if already present.
  public boolean insertSorted(int mac) {
    if (head == null) {
      head = new FSCscDevice(mac);
      return true;
    }
    if (mac < head.getMACnumber()) {
      FSCscDevice n = new FSCscDevice(mac);
      n.setNext(head);
      head = n;
      return true;
    } else if (mac == head.getMACnumber()) {
      return false; // duplicate
    } else {
      FSCscDevice prev = head;
      FSCscDevice cur = head.getNext();
      while (cur != null && cur.getMACnumber() < mac) {
        prev = cur;
        cur = cur.getNext();
      }
      if (cur != null && cur.getMACnumber() == mac) {
        return false; // duplicate
      }
      FSCscDevice n = new FSCscDevice(mac);
      n.setNext(cur);
      prev.setNext(n);
      return true;
    }
  }

  // Delete MAC if present; return true if removed
  public boolean delete(int mac) {
    if (head == null) return false;
    if (head.getMACnumber() == mac) {
      head = head.getNext();
      return true;
    }
    FSCscDevice prev = head;
    FSCscDevice cur = head.getNext();
    while (cur != null && cur.getMACnumber() < mac) {
      prev = cur;
      cur = cur.getNext();
    }
    if (cur != null && cur.getMACnumber() == mac) {
      prev.setNext(cur.getNext());
      return true;
    }
    return false;
  }

  // Collect MACs into a list (useful for QUIT)
  public List<Integer> toList() {
    List<Integer> res = new ArrayList<>();
    FSCscDevice cur = head;
    while (cur != null) {
      res.add(cur.getMACnumber());
      cur = cur.getNext();
    }
    return res;
  }

  // SHOWCONNECTIONS support
  public void showConnections(FSCstudent subject, FSCscBST bst) {
    int subjectMac = subject.getMACnumber();
    if (subject.getNumLinks() == 0) {
      System.out.println("MAC " + subjectMac + " has no links.");
      return;
    }

    System.out.println("Connections for MAC " + subjectMac + ", " + subject.getFirstName() + " " + subject.getLastName() + ", currently at position (" + subject.getX() + ", " + subject.getY() + "):");
    System.out.println("\tThere are a total of " + subject.getNumLinks() + " link(s).");

    // Count active
    int active = 0;
    FSCscDevice cur = head;
    while (cur != null) {
      FSCstudent other = bst.findNode(cur.getMACnumber());
      if (other != null && withinRange(subject, other)) {
        active++;
      }
      cur = cur.getNext();
    }

    if (active == 0) {
      System.out.println("\tThere are NO active links within the broadcast range of " + subject.getBroadcastRange() + ".");
      return;
    }

    System.out.println("\tThere are " + active + " active link(s) within the broadcast range of " + subject.getBroadcastRange() + ":");
    cur = head;
    while (cur != null) {
      FSCstudent other = bst.findNode(cur.getMACnumber());
      if (other != null && withinRange(subject, other)) {
        System.out.println("\t\tMAC " + other.getMACnumber() + ", " + other.getFirstName() + " " + other.getLastName() + ", currently at position (" + other.getX() + ", " + other.getY() + ")");
      }
      cur = cur.getNext();
    }
  }

  private boolean withinRange(FSCstudent a, FSCstudent b) {
    long dx = (long)a.getX() - (long)b.getX();
    long dy = (long)a.getY() - (long)b.getY();
    double dist = Math.sqrt((double)(dx*dx + dy*dy));
    return dist <= a.getBroadcastRange();
  }
}
