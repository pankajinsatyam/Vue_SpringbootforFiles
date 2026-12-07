package com.pankaj.fileapp;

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
}
