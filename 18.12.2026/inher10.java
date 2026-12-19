class ins{
    String name;
    String loc;
    ins(String name,String loc)
    {
        this.name=name;
        this.loc=loc;
        System.out.println("ins is created");
    }
    void display()
    {
        System.out.println(name+":"+loc);
    }
    void cleanup()
    {
        System.out.println(name+":"+loc);
    }
}
class col extends ins{
    boolean affi;
    int nodep;
    col(String name,String loc,boolean affi,int nodep)
    {
        super(name,loc);
        this.affi=affi;
        this.nodep=nodep;
        System.out.println("col is created");
    }
    void display()
    {
        super.display();
        System.out.println(affi+":"+nodep);

    }
    void cleanup()
    {
        System.out.println(affi+":"+nodep);
        super.cleanup();
    }
}
class dep extends col{
    String dep;
    String hod;
    dep(String name,String loc,boolean affi,int nodep,String dep,String hod)
    {
        super(name,loc,affi,nodep);
        this.dep=dep;
        this.hod=hod;
    }
    void display()
    {
        super.display();
        System.out.println(dep+":"+hod);
    }
    void cleanup()
    {
        System.out.println(dep+":"+hod);
        super.cleanup();
    }
}

class Main{
    public static void main(String[]agrs)
    {
         dep d1=new dep("hicet","coimbatore",true,5,"cse","shankar");
         d1=null;
         d1.cleanup();
    }
}