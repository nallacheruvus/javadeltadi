package com.sa.blqueue;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class BQueueTester {
	public static void main(String[] args) {
		BlockingQueue<String> bqueimpl=new ArrayBlockingQueue<String>(5);
		BlQueueProducer prod=new BlQueueProducer(bqueimpl);
		BLQueueConsumer con=new BLQueueConsumer(bqueimpl);
		new Thread(prod).start();
		new Thread(con).start();
	}
}
