package tinyUrl;

import java.io.File;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingDeque;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MultiThreadingQue {

   // You are given a folder containing 1 million (10 Lakh) images. Your task is to write a multithreaded Java program to rotate each image by a fixed angle (e.g., 90 degrees clockwise) and save the rotated images back to disk.

   // Requirements:
//  1.	Design the solution to efficiently handle the large dataset using multithreading.
//	2.	Optimize the workload distribution among threads for better performance.

  //  Constraints:
   //         •	You cannot load all images into memory simultaneously due to memory constraints.
  //          •	You should design the solution to scale with the available CPU cores.

//    int threadCnt = Runtime.getRuntime().availableProcessors();
//    ArrayBlockingQueue<File> q = new ArrayBlockingQueue<>(100);
//    ExecutorService execService = Executors.newFixedThreadPool(threadCnt, q);
//
////    File fileList = getFiles();
//
//    Thread t1 = new Thread(() ->{
//        try {
//            for(File file : files){
//                q.put
//                (file);
//            }
//        } catch (InterruptedException e) {
//                throw new RuntimeException(e);
//        }
//    });
//
//    t1.start();
//    for(int i=0;i<threadCnt;i++){
//        execService.submit(() -> {
//
//            try{
//
//            }
//
//
//        })
//    }




}
