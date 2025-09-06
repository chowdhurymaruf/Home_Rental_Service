package EntityList;
import Entity.Home;
public class HomeList{
	private Home homes[];
	public HomeList() {
		homes = new Home[5];
	}
	public HomeList (int size){
		homes = new Home[size];
	}
	
	public void insert(Home b){
		boolean flag = false;
		for(int i=0; i<homes.length;i++){
			if(homes[i]==null){
				homes[i] = b;
				flag = true;
				break;
			}
		}
		if(flag){
			System.out.println("Successfully inserted.");
		}
		else{
			System.out.println("Insertion Failed!");
		}
	}
	public Home getById(String id){
		boolean flag = false;
		Home h = null;
		for(int i=0;i<homes.length;i++){
			if (homes[i]!= null) {
                if (homes[i].getHomeId().equals(id)) {
                    h = homes[i];
                    flag = true;
                    break;
                }
            }
        }
        if (flag) {
            System.out.println("Home Found.");
        } else {
            System.out.println("No Home Found with this ID.");
        }
        return h;
    }

    public void removeById(String id) {
        boolean flag = false;
        for (int i = 0; i < homes.length; i++) {
            if (homes[i] != null) {
                if (homes[i].getHomeId().equals(id)) {
                    homes[i] = null;
                    flag = true;
                    break;
                }
            }
        }
        if (flag) {
            System.out.println("Home Removed.");
        } else {
            System.out.println("No Home Found with this ID.");
        }
    }

    public void showAll() {
        for (int i = 0; i < homes.length; i++) {
            if (homes[i] != null) {
                System.out.println("---------------");
                homes[i].showHomeInfo();
                System.out.println("---------------");
            }
        }
    }
	
	public String getAllHomeAsString(){
		String allHome = "";
		for(int i=0;i<homes.length;i++){
			if(homes[i]!=null){
				allHome += "------------"+"\n"+
				homes[i].getHomeAsString()+"\n"+
				"------------"+"\n";
			}
		}
		return allHome;
	}
}