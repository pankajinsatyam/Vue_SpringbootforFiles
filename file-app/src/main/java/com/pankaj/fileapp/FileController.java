package com.pankaj.fileapp;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
public class FileController {

    private final FileService fileService;

    public FileController(FileService fileService) {
        this.fileService = fileService;
    }

    public record NewFile(String name) {}

    @GetMapping("/files")
    public List<FileItem> getFiles() {
        return fileService.getAllFiles();
    }

    @PostMapping("/files")
    public FileItem addFile(@RequestBody NewFile request) {
        return fileService.addFile(request.name());
    }

    @PutMapping("/files/{id}/done")
    public FileItem markDone(@PathVariable int id) {
        return fileService.markDone(id);
    }

    @DeleteMapping("/files/{id}")
    public void deleteFile(@PathVariable int id) {
        fileService.getAllFiles().removeIf(f -> f.id() == id);
    }

    @GetMapping("/files/download")
    public byte[] download(@RequestParam String name) throws IOException {
        Path path = Paths.get("uploads", name);
        return Files.readAllBytes(path);
    }
}
