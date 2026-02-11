package com.example.taskzen;

import android.content.Context;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

public class filehelper {


//    this is the file name which i want to add on the device memory
    public  static  final String FILENAME = "listinfo.dat";

//    creating a method to write data to this file

    public static void Writedata(ArrayList<String> item, Context context) {

//        writing code to save list items in the file

//        i will use file output stream to store data

//fos is the name of object


//        openFileOutput() is used to open file in the device memory

        try {
//            this will take two parameters file name and Context mode private means that no other application can access this file

            FileOutputStream fos  = context.openFileOutput(FILENAME,Context.MODE_PRIVATE);

//            now i will add the new class to this this two class together opens the file

            ObjectOutputStream oas = new ObjectOutputStream(fos);

//            and with this line arraylist will be written in the file
            oas.writeObject(item);

//            so now i have to close this file because if this file will remain open it will cause some error

            oas.close();

        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

//    now data WRITEDATA method is ready now i want a method to read this file

    public static  ArrayList<String> readData(Context context){
//        first i will create the arraylist and assign it a null value at begining
        ArrayList<String> itemlist  = null;

//        now i will call file input stream class and create the object from this class
        try {
            FileInputStream fis = context.openFileInput(FILENAME);
            ObjectInputStream ois = new ObjectInputStream(fis);
//            so now i will write this read data to array list
//            my arraylist is of string data type but this only take the object to i have to convert into string
            itemlist = (ArrayList<String>) ois.readObject();
        } catch (FileNotFoundException e) {

//            this is nessacry for the very first opening of the application
            itemlist = new ArrayList<>();

        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
// here a array list to be returned
        return  itemlist;
    }

//    so now i can write and read from this method and use this in the main activity
}
