class conf{
    String appname;
    static double version;
    int users;
    conf()
    {
        this.appname="youtube";
        this.version=2.0;
        this.users=5;
    }

    static double get()
    {
        return conf.version;
    }

}
class Main{
    public static void main(String[]args)
    {
        conf c1=new conf();
        if(conf.get()==2.0)
        {
            System.out.println("version is 2.0");
        }
    }
}