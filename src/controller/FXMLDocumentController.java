/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ProgressBar;

public class FXMLDocumentController {

    @FXML private ProgressBar bar1, bar2, bar3;

    @FXML
    public void startDownload(ActionEvent event) {
      
        new Thread(new DownloadTask(bar1)).start();
        new Thread(new DownloadTask(bar2)).start();
        new Thread(new DownloadTask(bar3)).start();
    }
}


class DownloadTask implements Runnable {
    private ProgressBar progressBar;

    public DownloadTask(ProgressBar progressBar) {
        this.progressBar = progressBar;
    }

    @Override
    public void run() {
        for (double i = 0; i <= 100; i += 10) {
            final double progress = i / 100.0;
          
            Platform.runLater(() -> progressBar.setProgress(progress));
            try {
                Thread.sleep(300); 
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}