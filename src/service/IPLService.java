package service;

import IPLEntity.Player;
import dao.IPLDao;

public class IPLService {

	IPLDao dao = null;

public Player getOnePlayer(int i,String string,int j,int k,String string2) {

	System.out.println("In service method");
dao = new IPLDao();
Player obj = dao.getOnePlayer(i, string, j, k, string2);
return obj;

}
}
