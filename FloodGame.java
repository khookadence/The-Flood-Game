package code;

public class FloodGame {

	private Node root;
	
	//using the constructor to set up the grid dimensions
	public FloodGame(int length, int width) {
		//width is horizontal dimension
		//length is vertical dimension

		int count = 1;
		root = new Node((int)(Math.random()*6+1)); 
		Node temp;
		Node cm = root; //cm = column marker
		Node rm = root; //rm = row marker

		for(int x = 0; x < width - 1; x ++) {
			temp = new Node((int)(Math.random()*6+1));
			temp.setLeft(cm);
			cm.setRight(temp);
			cm = temp;
		}
		
		for(int q = 0; q < length - 1; q ++) {

			temp = new Node((int)(Math.random()*6+1));
			rm.setDown(temp);
			temp.setUp(rm);
			rm = temp; //moving rm down
			cm = temp;
		
			for(int x = 0; x < width - 1; x ++) {
				temp = new Node((int)(Math.random()*6+1));
				temp.setLeft(cm);
				cm.setRight(temp);
				temp.setUp(cm.getUp().getRight());
				temp.getUp().setDown(temp);		
				cm = temp;
			}	
		}		
				
	}
	
	public void display() {
		Node temp = root;
		Node rm = root;
		
		while(temp != null) {
			while(temp != null){
				if(temp.getData() < 10)
					System.out.print(temp.getData() + "   ");
				else if(temp.getData() < 100)
					System.out.print(temp.getData() + "  ");
				else
					System.out.print(temp.getData() + " ");
				temp = temp.getRight();
			}
			System.out.println();
			temp = rm.getDown();
			rm = temp;
		}
	}
	
	public boolean checkWin(int oldColour){
		Node temp = root;
		Node rm = root;
		
		while(temp != null) {
			while(temp != null){
				if(temp.getData() == oldColour)
					temp = temp.getRight();
				else if(temp.getData() != oldColour)
					return false;
			}
			temp = rm.getDown();
			rm = temp;
		}
		return true;
	}
	
	public void flood(int newColour) {
		flood(root, newColour);
	}
	
	public void flood(Node n, int newColour) { 
		
		int oldColour = n.getData();
		n.setData(newColour);
		
		if(n.getUp() != null && n.getUp().getData() == oldColour) //&& vs &: with &, if the first is false, it won't check second condition. 
			flood(n.getUp(), newColour);						//with &&, if the first is false, it will still check the second condition
		if(n.getRight() != null && n.getRight().getData() == oldColour)	
			flood(n.getRight(), newColour); //using recursion			
		if(n.getDown() != null && n.getDown().getData() == oldColour)
			flood(n.getDown(), newColour);
		if(n.getLeft() != null && n.getLeft().getData() == oldColour)
			flood(n.getLeft(), newColour);		
		
	}

}
