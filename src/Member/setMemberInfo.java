package Member;

import java.util.ArrayList;
import java.util.Scanner;

public class setMemberInfo {
    private final ArrayList<memberInfo> memberList = new ArrayList<>();
    private final Scanner in = new Scanner(System.in);
    private final ArrayList<String> memberListCopy = new ArrayList<>();

    public void addMemberInfo(int numMembers){
        System.out.println("\n====Please enter member information====");
        memberInfo member = new memberInfo("", "", "");

        for (int i = 0; i < numMembers; i++) {
            System.out.print("Enter member name: ");
            String name = in.nextLine();
            String memberType = memberInfo.membershipType();
            String memberId = member.getMemberID();
            System.out.println("\nMember Type: " + memberType);
            System.out.println("Member ID assigned: " + memberId +"\n");
            memberList.add(new memberInfo(name, memberType, memberId));
            memberListCopy.add(memberId);
        }
    }

    public ArrayList<memberInfo> getMemberList() { return memberList; }
}
