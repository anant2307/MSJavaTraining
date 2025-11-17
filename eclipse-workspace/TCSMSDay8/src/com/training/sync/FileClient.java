package com.training.sync;

public class FileClient extends Thread{

	private String name;
	private SequenceId sid;
	
	public FileClient(String name,SequenceId sid) {
		this.name = name;
		this.sid = sid;
	}
	
	@Override
	public void run() {
		for(int i = 0; i <= 5; i++) {
			System.out.println(this.name+" is running ");
			try {
			sid.increment();
			//System.out.println(sid.getSerialId());
			
				sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
}
