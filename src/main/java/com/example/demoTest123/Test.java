package com.example.demoTest123;

//rootfolder --
//a -> a1& a2
//b -> b1 & b2 (abc.txt)
//
//File f = new File("/main");
//File [] childfiles = f.listFiles();
//f.isFile() - > true / false
//        f.delete()


import java.io.File;

public class Test {

    public static void main(String[] args) {
        File file = new File("/Users/ravikumarsingh/Downloads/demoTest123/src/main/java/com/example/demoTest123/Aop");
        deleteEmptyFolder(file);

    }


    public static boolean deleteEmptyFolder(File file){
       // System.out.println("file name is "+ file.getName());

        if(file==null)
            return false;

        if(file.isFile())
            return true;

        boolean isFolder= true;
        boolean doeshaveFiles=false;
        boolean isnested = false;
        for( File childFiles : file.listFiles()){
            isnested=true;
            isFolder= !childFiles.isFile();
            System.out.println("checking for file "+childFiles.getName());
            if(childFiles.isFile()){
                isFolder=false;
            }else{
                doeshaveFiles=deleteEmptyFolder(childFiles);
            }
            System.out.println(childFiles.getName()+"  have files  "+ doeshaveFiles);
            if(isFolder==true && doeshaveFiles==false){
                System.out.println("deleteing file "+ childFiles.getName());
                childFiles.delete();
            }
        }
        if(isnested==false)
            return false;
        return isFolder && doeshaveFiles;

    }

}
