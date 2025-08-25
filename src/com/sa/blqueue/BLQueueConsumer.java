package com.sa.blqueue;

import java.util.concurrent.BlockingQueue;

public class BLQueueConsumer implements Runnable,MyFaceVals {
	
	protected BlockingQueue<String> blockingQueue;
	
	public BLQueueConsumer() {
		// TODO Auto-generated constructor stub
	}
	
	public BLQueueConsumer(BlockingQueue<String> b) {
		this.blockingQueue=b;
	}

	@Override
	public void run() {
		try {
//			System.out.println(blockingQueue.take());
//			System.out.println(blockingQueue.take());
//			System.out.println(blockingQueue.take());
			for (int i = 0; i < arrSubs.length; i++) {
				var aa=blockingQueue.take();
				System.out.println(aa.toString());
			}
			
		}catch(InterruptedException e) {
			e.printStackTrace();
		}
		
	}

}
