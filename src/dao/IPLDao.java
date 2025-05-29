package dao;

import IPLEntity.Player;

public class IPLDao {
public Player getOnePlayer(int i,String string,int j,int k,String string2) {
	System.out.println("In dao method");
	Player p_obj = new Player();
	p_obj.setjno(i);
	p_obj.setname(string);
	p_obj.setruns(j);
	p_obj.setwickets(k);
	p_obj.settname(string2);
	
	return p_obj;
	
	
}
}
