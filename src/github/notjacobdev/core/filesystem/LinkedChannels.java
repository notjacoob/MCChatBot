package github.notjacobdev.core.filesystem;

import com.google.gson.*;
import github.notjacobdev.core.Constants;
import net.dv8tion.jda.api.entities.MessageChannel;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class LinkedChannels {
    private static LinkedChannels instance;
    private File file = new File(Constants.BASE_DIR_PATH + "discord/linked_channels_uid.json");
    public static LinkedChannels getInstance() {
        if (instance == null) {
            instance = new LinkedChannels();
        }
        return instance;
    }
    public void setup() {
        try {
            if (!file.exists()) {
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
    public void add(MessageChannel ch) throws IOException {
        InputStreamReader reader = new InputStreamReader(new FileInputStream(file));
        JsonElement json = new JsonParser().parse(reader);
        JsonArray arr = json.getAsJsonArray();
        arr.add(ChannelSerializer.serialize(ch));
        FileWriter w = new FileWriter(file);
        BufferedWriter bw = new BufferedWriter(w);
        bw.write(new GsonBuilder().setPrettyPrinting().create().toJson(arr));
        bw.flush();
        bw.close();
    }
    public void remove(MessageChannel ch) throws IOException {
        InputStreamReader reader = new InputStreamReader(new FileInputStream(file));
        JsonElement json = new JsonParser().parse(reader);
        JsonArray arr = json.getAsJsonArray();
        for (JsonElement el : arr) {
            if (el.getAsString().split("&")[0].split(":")[1].equals(ch.getId())) {
                arr.remove(el);
            }
        }
    }
    public List<String> getChannelUids() {
        List<String> temp = new ArrayList<>();
        try {
            InputStreamReader reader = new InputStreamReader(new FileInputStream(file));
            JsonElement json = new JsonParser().parse(reader);
            JsonArray arr = json.getAsJsonArray();
            for (JsonElement el : arr) {
                temp.add(el.getAsString());
            }
            return temp;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

}
