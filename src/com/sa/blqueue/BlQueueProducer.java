package com.sa.blqueue;

import java.util.concurrent.BlockingQueue;

public class BlQueueProducer implements Runnable,MyFaceVals {
	
	protected BlockingQueue<String> bQueue;
	
	public BlQueueProducer() {
	}

	public BlQueueProducer(BlockingQueue<String> b) {
		this.bQueue=b;
	}
	
	@Override
	public void run() {
		try {
//			Thread.sleep(5000);
//			bQueue.put("Physics");
//			Thread.sleep(3000);
//			bQueue.put("Nuclear Physics");
//			Thread.sleep(2000);
//			bQueue.put("Quantum Electrodynamics");
			for(String j:arrSubs) {
				Thread.sleep(times);
				bQueue.put(j);
			}
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
}
