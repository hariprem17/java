abstract class file{
     abstract void upload(String file);
     abstract void dowload(String file);
     abstract void delete(String file);
}
class local extends file
{
     String []local=new String[200];
     int storage=0;
     void upload(String file)
     {
        local[storage]=file;
        System.out.println(file+" upload success");
        storage++;
     }
     void dowload(String file)
     {
        int founddo=0;
        for(int i=0;i<storage;i++)
        {
            if(local[i].equals(file))
            {
                founddo=1;
                System.out.println(file+" dowloading");
            }
        }
        if(founddo==0)
        {
            System.out.println(file+" not found");
        }
     }
     
     void delete(String file)
     {
          int foundd=0;
          for(int i=0;i<storage;i++)
          {
             if(local[i].equals(file))
             {
                foundd=1;
                for(int j=i;j<storage;j++)
                {
                    local[j]=local[j+1];
                }
                storage--;
                System.out.println(file+" deleted success");
             }
          }
          if(foundd==0)
          {
            System.out.println(file+" not found");
          }
     }
}
/*class google extends file
{
    void upload(String file)
     {

     }
     void dowload(String file)
     {

     }
     void delete(String file)
     {
        
     }
}
class cloud extends file
{
     void upload(String file)
     {

     }
     void dowload(String file)
     {

     }
     void delete(String file)
     {
        
     }
}*/
class Main{
    public static void main(String[]args)
    {
        file f=new local();
        f.upload("hari.txt");
        f.upload("haree.txt");
        f.upload("dharani.txt");
        f.upload("harish.txt");
        f.upload("abinesh.txt");
        f.dowload("dharani.txt");
        f.delete("harish.txt");
        f.dowload("harish.txt");
        f.dowload("ben.txt");
    }
}