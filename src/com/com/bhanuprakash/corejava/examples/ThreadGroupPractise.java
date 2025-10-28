/**
 * 
 */
package com.bhanuprakash.corejava.examples;

import java.util.Arrays;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/**
 * 
 */
public class ThreadGroupPractise {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ExecutorService es = null;
		final int THREAD_COUNT = 1;
		// Above line's null can be replaced with a line as shown below:
		// es = Executors.newCachedThreadPool();
		 es = Executors.newFixedThreadPool(THREAD_COUNT);
		// es = Executors.newWorkStealingPool();
		// es = Executors.newScheduledThreadPool(THREAD_COUNT);
		// es = Executors.newVirtualThreadPerTaskExecutor();
		
		
		// Futures can be created as below in a simple / easy way.
		Future f = null;
		Callable c;
		c = () -> { return "123"; };
		String result = "";

		try {
			f = es.submit(c);
			String returnFutureResult = (String) (f.get());
			result = returnFutureResult;
			printStr("returnFutureResult: " + returnFutureResult);
			Thread.sleep(10);
		} catch (InterruptedException | ExecutionException e) {
		printStr("Exception occured -Future fetching: " + e.getMessage());
			e.printStackTrace();
		}
		printStr("future done? " + f.isDone());
		es.shutdownNow();
		printStr("result: " + result);
		
		// Schedulers using ExecutorsService:
		// <V> ScheduledFuture<V> schedule(Callable<V> callable, long delay, TimeUnit unit)
		ScheduledExecutorService executorSES = Executors.newScheduledThreadPool(2);
		java.util.List<Callable<String>> schFList = Arrays.asList(() -> "task1", () -> "task2", () -> "task3");
		schFList.stream().map(eachInputTask -> {
			String futureResponse = "";
			try {
				executorSES.schedule(eachInputTask, THREAD_COUNT, TimeUnit.SECONDS);
				futureResponse = eachInputTask.call();
				printStr("Scheduler call response: " + futureResponse);
				Thread.sleep(4);
				
			}catch(InterruptedException ex) {
				ex.getMessage();
				ex.printStackTrace();
			} catch (Exception e) {
				e.printStackTrace();
			}
			return futureResponse;
		});
		
	}
	
	public static void printStr(String str) {
		System.out.println(str);
	}

}
