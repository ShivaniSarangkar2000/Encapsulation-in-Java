package IPLEntity;
// Create a POJO class of Player  with 4 attributes - jno, name, runs wickets and team
public class Player {
 private int jno;
 private String name;
 private int runs;
 private int wickets;
 private String tname;
 
 public Player(int no, String n, int r,int w, String t) {
	 jno=no;
	 name=n;
	 runs=r;
	 wickets=w;
	 tname=t;
	 
 }
 public Player() {
	// TODO Auto-generated constructor stub
}
public int getjno(){
		return jno;
		}
	public void setjno(int njno) {
		jno=njno;
	}
	
	public String getname(){
		return name;
		}
	public void setname(String nn) {
		name=nn;
	}
	
	public int getruns(){
		return runs;
		}
	public void setruns(int nr) {
		runs=nr;
	}
	
	public int getwickets(){
		return wickets;
		}
	public void setwickets(int nw) {
		wickets=nw;
	}
	
	public String gettname(){
		return tname;
		}
	public void settname(String ntn) {
		tname=ntn;
	}
	@Override
	public String toString() {
		return "Player [jno=" + jno + ", name=" + name + "]";
	}
}
