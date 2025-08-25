package com.sa.copwrt;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

import com.sa.blqueue.MyFaceVals;

public class DemoConcurr extends Thread implements MyFaceVals {
	static CopyOnWriteArrayList<String> coList=new CopyOnWriteArrayList<String>();
	public static void main(String[] args) throws InterruptedException {
		for (int i = 0; i < arrSubs.length; i++) {
			coList.add(arrSubs[i]);
		}
		DemoConcurr dem=new DemoConcurr();
		dem.start();
		Thread.sleep(5000);
		Iterator<String> itr=coList.iterator();
		while(itr.hasNext()) {
			String s=(String)itr.next();
			System.out.println(s);
			Thread.sleep(5000);
		}
		System.out.println(coList);
	}
	
	@Override
	public void run() {
		coList.add("Remote Sensing");
	}
}
