package github.notjacobdev.core.filesystem;

import com.google.gson.*;
import github.notjacobdev.core.Constants;
import net.dv8tion.jda.api.entities.MessageChannel;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class LinkedChannels {
    private final File file = new File(Constants.BASE_DIR_PATH + "discord/linked_channels_uid.json");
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
        reader.close();
    }
    public void remove(MessageChannel ch) throws IOException {
        try {
            InputStreamReader reader = new InputStreamReader(new FileInputStream(file));
            JsonElement json = new JsonParser().parse(reader);
            JsonArray arr = json.getAsJsonArray();
            JsonArray arr2 = duplicate(arr);
            for (JsonElement el : arr) {
                if (el.getAsString().split("&")[0].split(":")[1].equals(ch.getId())) {
                    arr2.remove(el);
                }
            }
            FileWriter w = new FileWriter(file);
            BufferedWriter bw = new BufferedWriter(w);
            bw.write(Constants.GSON.toJson(arr2));
            bw.flush();
            bw.close();
            reader.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    public void remove(String id) {
        try {
            InputStreamReader reader = new InputStreamReader(new FileInputStream(file));
            JsonElement json = new JsonParser().parse(reader);
            JsonArray arr = json.getAsJsonArray();
            JsonArray arr2 = duplicate(arr);
            for (JsonElement el : arr) {
                if (el.getAsString().split("&")[0].split(":")[1].equals(id)) {
                    arr2.remove(el);
                }
            }
                FileWriter w = new FileWriter(file);
                BufferedWriter bw = new BufferedWriter(w);
                bw.write(Constants.GSON.toJson(arr2));
                bw.flush();
                bw.close();
                reader.close();
            } catch (IOException e) {
                e.printStackTrace();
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
            reader.close();
            return temp;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
    private JsonArray duplicate(JsonArray toDupe) {
        JsonArray arr = new JsonArray();
        for (JsonElement el : toDupe) {
            arr.add(el);
        }
        return arr;
    }
    public boolean isValidUid(String uid) {
        for (String s : getChannelUids()) {
            String stripped = s.split("&")[0].split(":")[1];
            if (stripped.equals(uid)) {
                return true;
            }
        }
        return false;
    }
    public boolean isValidName(String name) {
        for (String s : getChannelUids()) {
            String stripped = s.split("&")[1].split(":")[1];
            if (stripped.equals(name)) {
                return true;
            }
        }
        return false;
    }
    public String idFromName(String name) {
        for (String s : getChannelUids()) {
            String stripped = s.split("&")[1].split(":")[1];
            if (stripped.equals(name)) {
                return s.split("&")[0].split(":")[1];
            }
        }
        return null;
    }

}
