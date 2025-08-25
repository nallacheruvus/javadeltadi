package com.sa.skpls;

import java.util.Iterator;
import java.util.NavigableSet;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;

import com.sa.blqueue.MyFaceVals;

public class SkpLsClsMain implements MyFaceVals {
	public static void main(String[] args) {
		ConcurrentNavigableMap<Integer, String> cskp=new ConcurrentSkipListMap<Integer, String>();
		for (int i = 0; i < arrSubs.length; i++) {
			cskp.put(kVals[i], arrSubs[i]);
		}
		System.out.println(cskp.ceilingEntry(3));
		NavigableSet ns=cskp.descendingKeySet();
		Iterator itr=ns.iterator();
		while(itr.hasNext()) {
			cskp.put(2222, "Tensor Calculus");
			var aa=itr.next();
			System.out.println(aa+" "+cskp.get(aa));
		}
		System.out.println(cskp.firstEntry());
		System.out.println(cskp.lastEntry());
		System.out.println(cskp.pollFirstEntry());
		System.out.println(cskp.pollLastEntry());
		System.out.println(cskp.firstEntry());
		System.out.println(cskp.lastEntry());
		System.out.println(cskp);
		
		
	}
}
