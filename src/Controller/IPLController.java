package Controller;

import service.IPLService;
import IPLEntity.Player;
import dao.IPLDao;

public class IPLController {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		IPLService iplservice = new IPLService();
		Player obj = iplservice.getOnePlayer(7, "MSD", 5500, 0, "CSK");
		System.out.println(obj.getjno());
		System.out.println(obj.getname());
		System.out.println(obj);
	}

}
