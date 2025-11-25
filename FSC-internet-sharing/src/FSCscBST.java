/*
Honor Code: I will practice academic and personal integrity and excellence of character and expect the same from others
Name: Braeden Audlin | Email: baudlin@mocs.flsouthern.edu | Course: CSC 3280 | Program 5
*/
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class FSCscBST {
  private FSCstudent root;

  public FSCscBST() {
    this.root = null;
  }

  public boolean isEmpty() { return root == null; }

  public boolean search(int mac) { return findNode(mac) != null; }

  public FSCstudent findNode(int mac) {
    FSCstudent p = root;
    while (p != null) {
      if (mac == p.getMACnumber()) return p;
      if (mac < p.getMACnumber()) p = p.getLeft(); else p = p.getRight();
    }
    return null;
  }

  public boolean insert(FSCstudent s) {
    if (root == null) {
      root = s;
      return true;
    }
    FSCstudent p = root;
    FSCstudent parent = null;
    while (p != null) {
      parent = p;
      if (s.getMACnumber() == p.getMACnumber()) return false; // duplicate
      if (s.getMACnumber() < p.getMACnumber()) p = p.getLeft(); else p = p.getRight();
    }
    if (s.getMACnumber() < parent.getMACnumber()) parent.setLeft(s); else parent.setRight(s);
    return true;
  }

  public boolean removeWithUnlinks(int mac) {
    FSCstudent target = findNode(mac);
    if (target == null) return false;

    // Remove links from others first
    List<Integer> linked = target.getAllowedMACs().toList();
    for (int otherMac : linked) {
      unlink(mac, otherMac);
    }
    // Now delete from BST
    root = deleteRec(root, mac);
    return true;
  }

  private FSCstudent deleteRec(FSCstudent node, int mac) {
    if (node == null) return null;
    if (mac < node.getMACnumber()) {
      node.setLeft(deleteRec(node.getLeft(), mac));
      return node;
    } else if (mac > node.getMACnumber()) {
      node.setRight(deleteRec(node.getRight(), mac));
      return node;
    } else {
      // node to delete
      if (node.getLeft() == null && node.getRight() == null) {
        return null;
      } else if (node.getLeft() == null) {
        return node.getRight();
      } else if (node.getRight() == null) {
        return node.getLeft();
      } else {
        // two children: transplant with min of right subtree (successor) object
        FSCstudent succParent = node;
        FSCstudent succ = node.getRight();
        while (succ.getLeft() != null) {
          succParent = succ;
          succ = succ.getLeft();
        }
        // Remove succ from its current position
        if (succParent != node) {
          succParent.setLeft(succ.getRight());
          succ.setRight(node.getRight());
        }
        succ.setLeft(node.getLeft());
        return succ;
      }
    }
  }

  public boolean link(int macA, int macB) {
    if (macA == macB) return false; // indicate self link not allowed
    FSCstudent A = findNode(macA);
    FSCstudent B = findNode(macB);
    if (A == null || B == null) return false; // caller will handle errors
    // if already linked
    if (A.getAllowedMACs().contains(macB)) return false; // caller distinguishes already linked
    boolean insA = A.getAllowedMACs().insertSorted(macB);
    boolean insB = B.getAllowedMACs().insertSorted(macA);
    if (insA) A.incrementLinks();
    if (insB) B.incrementLinks();
    return insA && insB;
  }

  public boolean areLinked(int a, int b) {
    FSCstudent A = findNode(a);
    if (A == null) return false;
    return A.getAllowedMACs().contains(b);
  }

  public boolean unlink(int macA, int macB) {
    FSCstudent A = findNode(macA);
    FSCstudent B = findNode(macB);
    if (A == null || B == null) return false;
    boolean delA = A.getAllowedMACs().delete(macB);
    boolean delB = B.getAllowedMACs().delete(macA);
    if (delA) A.decrementLinks();
    if (delB) B.decrementLinks();
    return delA && delB;
  }

  public void printMembers() {
    System.out.println("Members of FSC Sharing is Caring System:");
    inorderPrint(root);
  }

  private void inorderPrint(FSCstudent p) {
    if (p == null) return;
    inorderPrint(p.getLeft());
    String linkWord = (p.getNumLinks() == 1 ? "Link" : "Links");
    System.out.println("\tMAC " + p.getMACnumber() + ", " + p.getFirstName() + " " + p.getLastName() + ", currently at position (" + p.getX() + ", " + p.getY() + "), " + p.getNumLinks() + " " + linkWord);
    inorderPrint(p.getRight());
  }

  public boolean moveDevices(Random rng, int sizeX, int sizeY) {
    if (root == null) return false;
    List<FSCstudent> list = new ArrayList<>();
    inorderCollect(root, list);
    for (FSCstudent s : list) {
      s.setX(rng.nextInt(sizeX));
      s.setY(rng.nextInt(sizeY));
    }
    return true;
  }

  private void inorderCollect(FSCstudent p, List<FSCstudent> list) {
    if (p == null) return;
    inorderCollect(p.getLeft(), list);
    list.add(p);
    inorderCollect(p.getRight(), list);
  }
}
