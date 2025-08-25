package com.sat.conlisat;

import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import com.sa.blqueue.MyFaceVals;

public class ConTester implements MyFaceVals {

	public static void main(String[] args) {
		ConcurrentHashMap<Integer, String> conHmap=new ConcurrentHashMap<Integer, String>();
		for (int i = 0; i < arrSubs.length; i++) {
			conHmap.put(kVals[i], arrSubs[i]);
		}
		for (Map.Entry<Integer, String> entry : conHmap.entrySet()) {
			conHmap.put(107, "Archaeology");
			Integer key = entry.getKey();
			String val = entry.getValue();
			System.out.printf("Key:%d\tValue:%s\n",key,val);
		}
	}

}
