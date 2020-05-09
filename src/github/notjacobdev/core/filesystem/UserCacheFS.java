package github.notjacobdev.core.filesystem;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import github.notjacobdev.core.Constants;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class UserCacheFS {
    private final File file = new File(Constants.BASE_DIR_PATH + "users.json");

    public void setup() {
        try {
            if (!file.exists()) {
                file.createNewFile();
                FileWriter w = new FileWriter(file);
                BufferedWriter bw = new BufferedWriter(w);
                bw.write("[]");
                bw.flush();
                bw.close();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    public void add(String username){
        try {
            InputStreamReader reader = new InputStreamReader(new FileInputStream(file));
            JsonElement el = new JsonParser().parse(reader);
            JsonArray arr = el.getAsJsonArray();
            arr.add(username);
            FileWriter w = new FileWriter(file);
            BufferedWriter bw = new BufferedWriter(w);
            bw.write(Constants.GSON.toJson(arr));
            bw.flush();
            bw.close();
            reader.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    public boolean contains(String username) {
        List<String> users = new ArrayList<>();
        try {
            InputStreamReader reader = new InputStreamReader(new FileInputStream(file));
            JsonElement el = new JsonParser().parse(reader);
            JsonArray arr = el.getAsJsonArray();
            for (JsonElement ee : arr) {
                users.add(ee.getAsString());
            }
            reader.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return users.contains(username);
    }
}
