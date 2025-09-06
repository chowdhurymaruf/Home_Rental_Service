package Files;
import java.io.*;
import java.util.Scanner;
import Entity.*;
import EntityList.*;

public class FileIO{
    public static boolean checkUser(String userName, String userPass) {
        boolean flag = false;
        try {
            Scanner fsc = new Scanner(new File("./Files/users.txt"));
            while (fsc.hasNextLine()) {
                String line = fsc.nextLine();
                String data[] = line.split(";");
                if (userName.equals(data[1]) && userPass.equals(data[2])) {
                    flag = true;
                    break;
                }
            }
            fsc.close();
        } catch (Exception ex) {
            System.out.println("Cannot Read File");
        }
        return flag;
    }

    public static void loadHomeFromFile(HomeList homeList) {
        try {
            Scanner fsc = new Scanner(new File("./Files/homes.txt")); // Renamed file
            while (fsc.hasNextLine()) {
                String line = fsc.nextLine();
                String data[] = line.split(";");
                Home temph = new Home(data[0],                // homeId (String)
                data[1],                // address (String)
                data[2],                // homeType (String)
                Integer.parseInt(data[3]),  // sqftArea (int)
                Integer.parseInt(data[4]),  // bedrooms (int)
                Integer.parseInt(data[5]),  // bathrooms (int)
                Double.parseDouble(data[6]), // rent (double)
                Integer.parseInt(data[7]),  // serviceCharge (int)
                data[8],                // contactNumber (String)
                Integer.parseInt(data[9])   // availableUnits (int)
            );
            homeList.insert(temph);
            }
            fsc.close();
        } catch (Exception ex) {
            System.out.println("Cannot Read File");
        }
    }

    public static void writeHomeInFile(Home h) {
        try {
            FileWriter fw = new FileWriter(new File("./Files/homes.txt"), true); // Renamed file
            String line = h.getHomeId() + ";" + h.getAddress() + ";" + h.getHomeType() + ";" + 
                          h.getBedrooms() + ";" + h.getBathrooms() + ";" + h.getSqftArea() + ";" + 
                          h.getRent() + ";" + h.getServiceCharge() + ";" + 
                          h.getContactNumber() + ";" + h.getAvailableUnits() + "\n";
            fw.write(line);
            fw.flush();
            fw.close();
        } catch (Exception ex) {
            System.out.println("File Not Found");
        }
    }
}
