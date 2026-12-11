public class Libaray {
    private libararyitem[] items;
    private Member[] members;
    private int itemcount;
    private int memercount;
    public Libaray(){
        items=new libararyitem[10];
        members=new Member[10];
        itemcount=0;
        memercount=0;
    }
    public boolean additem(libararyitem item){
       if(item==null || itemcount==10)
           return false;
       for (int i=0;i<itemcount;i++){
           if(items[i].getCatalogueld()==item.getCatalogueld()){
               return false;
           }
       }
       items[itemcount]=item;
       itemcount++;
       return true;
    }
    public boolean registerMember(Member member) {
        if (member == null || memercount == 10)
            return false;
        for (int i = 0; i < memercount; i++) {
            if (members[i].getMembershipid() == member.getMembershipid())
                return false;}

            members[memercount] = member;
            memercount++;
            return true;
        }
    public libararyitem finditem(int id){
        for(int i=0;i<itemcount;i++){
            if(items[i].getCatalogueld()==id)
                return items[i];
        }
        return null;
    }
    public Member findmemer(int id){
        for (int i=0;i<memercount;i++){
            if(members[i].getMembershipid()==id)
                return members[i];
        }
        return null;
    }
    public boolean borrowItem(int catalogueId, int membershipId) {

        libararyitem item = finditem(catalogueId);
        Member member = findmemer(membershipId);

        if (item == null || member == null) {
            return false;
        }

        if (!item.isAvailable()) {
            return false;
        }

        if (!member.canborrow()) {
            return false;
        }

        item.borrowby(membershipId);
        member.addBorrow();

        return true;
    }

 public double returnItem(int catalogueId, int membershipId, int daysLate) {

        libararyitem item = finditem(catalogueId);
        Member member = findmemer(membershipId);

        if (item == null || member == null || daysLate < 0) {
            return -1;
        }

        if (!item.returnby(membershipId)) {
            return -1;
        }

        double fee = item.calculate(daysLate);

        member.removeBorrow();

        return fee;
    }
    public void displayItems(){
        for(int i=0;i<itemcount;i++){
            System.out.println(items[i].getSummary());
        }
    }
    public void displayMembers(){
        for(int i=0;i<memercount;i++){
            System.out.println(members[i].getSummery());
        }
    }

}
