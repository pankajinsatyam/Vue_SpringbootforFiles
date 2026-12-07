package com.pankaj.fileapp;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class FileService {

    private final List<FileItem> files = new ArrayList<>();
    private int nextId = 1;

    public List<FileItem> getAllFiles() {
        return files;
    }

    public FileItem addFile(String name) {
        FileItem file = new FileItem(nextId, name, "PENDING");
        nextId = nextId + 1;
        files.add(file);
        return file;
    }

    public FileItem markDone(int id) {
        for (int i = 0; i < files.size(); i++) {
            FileItem f = files.get(i);
            if (f.id() == id) {
                FileItem done = new FileItem(f.id(), f.name(), "DONE");
                files.set(i, done);
                return done;
            }
        }
        return null;
    }
}
