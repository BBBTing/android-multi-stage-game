package com.example.assianment;

import android.util.Log;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class MyThread {
    private String url;
    String[] list;
    String data = "";
    volatile boolean parsingComplete = true;
    public  MyThread(String url){
        this.url = url;
    }

    public String [] getList(){
        return  list;
    }

    public  void fetchJSON(){
        Thread thread = new Thread(new Runnable() {
            @Override
            public void run() {
                try{
                    URL url1Link = new URL(url);
                    HttpURLConnection connection = (HttpURLConnection) url1Link.openConnection();
                    connection.setConnectTimeout(5000);
                    connection.setRequestMethod("GET");
                    connection.setDoInput(true);
                    connection.connect();

                    InputStream inputStream = connection.getInputStream();
                    InputStreamReader inputStreamReader = new InputStreamReader(inputStream);
                    int inputStreamData = inputStreamReader.read();
                    while (inputStreamData != -1){
                        char current = (char) inputStreamData;
                        inputStreamData = inputStreamReader.read();
                        data += current;
                    }
                    Log.d("data",""+data);
                    readAndParseJSON(data);
                    inputStream.close();;


                }catch (Exception e){
                    Log.d("error123",String.valueOf(e));
                }
            }
        });
        thread.start();// 記得呢個
    }
    public  void  readAndParseJSON(String data){
        try{
            JSONArray jsonArray = new JSONArray(data);
            list = new String[jsonArray.length()];
            for (int i = 0; i<jsonArray.length(); i++){
                list[i] = "Rank "+(i+1)+","+jsonArray.getJSONObject(i).getString("Name")
                        +","+jsonArray.getJSONObject(i).getInt("Correct")
                        +","+jsonArray.getJSONObject(i).getInt("Time");
            }

            parsingComplete = false;

        }catch (Exception e){
            Log.d("error456", String.valueOf(e));
        }
    }
}
