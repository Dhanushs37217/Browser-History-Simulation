package com.dhanush.linkedlist;

import java.util.Scanner;


public class BrowserHistorySimulation {
    public class Node {
        String url;
        Node prev;
        Node next;
        Node(String url){
            this.url=url;
            this.next=null;
            this.prev=null;
        }
    }


    Node head;
    String CurrentPage;
    Node temp=head;

    int position=0;

     public void  visitNewPage(String url){
         Node newNode=new Node(url);
         if(head==null){
             head=newNode;
             CurrentPage= head.url;
             System.out.println("Visited :"+url);
             position++;
             System.out.println("Position:"+position);

         }else {
             Node temp=head;
             int Currpos=1;
             while(temp!=null){
                 if(Currpos==position){
                     break;
                 }
                 temp=temp.next;
                 Currpos++;
             }
             newNode.prev = temp;
             temp.next = newNode;
             temp = newNode;
             CurrentPage = temp.url;
             System.out.println("Visited ...:" + CurrentPage);
             position++;
             System.out.println("Position "+position);
         }
     }

     public void goForward(){
         Node temp=head;
         Node nextNode=temp.next;
         int CurrPos=1;
         while(temp!=null){

             if(CurrPos==position){
                 break;
             }
             temp=temp.next;
             nextNode=temp.next;
             CurrPos++;
         }

         if(nextNode!=null){
             temp=temp.next;
             nextNode=temp.next;
             CurrentPage= temp.url;
             System.out.println("Go Forward to :"+CurrentPage);
             position++;

         }
         else{
             System.out.println("No forward Pages");
         }

     }

    public void goBackward(){
         Node temp=head;
         Node PrevNode=null;
         int CurrPos=1;
         while(temp!=null){
             if(CurrPos==position){
                 break;
             }
             PrevNode=temp;
             temp=temp.next;
             CurrPos++;
         }
         if(PrevNode!=null){
             temp=temp.prev;
             PrevNode=temp.prev;
             CurrentPage= temp.url;
             System.out.println("Go back to:"+CurrentPage);
             position--;
             System.out.println("Position :"+position);

         }
         else{
             System.out.println("No Previous Pages");
         }
    }

    public void viewCurrentpage(){
         Node temp=head;
         if(head==null){
             System.out.println("Yet Not Visited to any Pages.");
         }else {
             while(temp.next!=null){
                 temp=temp.next;
             }
             System.out.println("Current Page :" + temp.url);
         }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BrowserHistorySimulation browser = new BrowserHistorySimulation();

        System.out.println("__--Mini Browser History Simulation");
        System.out.println();
        while (true) {
            System.out.println("===Browser Menu===");
            System.out.println("1.Visit New Page");
            System.out.println("2.Move To Forward Page");
            System.out.println("3.Move To Backward Page");
            System.out.println("4.To view Current Page");
            System.out.println("5.Exit");
            System.out.println("Enter your Choice ::");
            int choice=sc.nextInt();
            sc.nextLine();
            switch(choice){
                case 1:
                    System.out.println("Enter the URL :");
                    String url=sc.nextLine();
                    browser.visitNewPage(url);
                    break;
                case 2:
                    browser.goForward();
                    break;
                case 3:
                    browser.goBackward();
                    break;
                case 4:
                    browser.viewCurrentpage();
                    break;
                case 5:
                    System.out.println("Exiting Browser...");
                    return;
                default:
                    System.out.println("Invaild choice.");
            }
        }
    }
    }


