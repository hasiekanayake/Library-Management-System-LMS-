package Model;

import java.time.LocalDate;

public class Member {

    MembershipCard msc = new MembershipCard();
    private String memberName;
    private String contactNo;
    private String type;
    
    public Member( String memberName, String contactNo ,String type) {
        this.memberName = memberName;
        this.contactNo = contactNo;
        this.type=type;
        msc.getCardNumber();
        msc.getExpirationDate();
    }

    public String getMemberName() {
        return memberName;
    }

    public String getContactNo() {
        return contactNo;
    }
    public String getType() {
        return type;
    }

    public int getCardNumber() {
        return msc.getCardNumber();
    }
    
    public int getExpirationDate() {
        return msc.getExpirationDate();
    }

}
