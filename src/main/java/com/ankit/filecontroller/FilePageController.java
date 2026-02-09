package com.ankit.filecontroller;

import java.io.File;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.ankit.dto.FileInfo;

@Controller
public class FilePageController {

    private static final String STORAGE_DIRECTORY = "C:\\projeuploadfile";

    @GetMapping("/upload")
    public String showUploadPage() {
        return "upload";
    }

    @GetMapping("/files")
    public String listFiles(Model model) {

        File folder = new File(STORAGE_DIRECTORY);

        List<FileInfo> files = Arrays.stream(folder.listFiles(File::isFile))
                .map(f -> new FileInfo(f.getName(), f.length()))
                .collect(Collectors.toList());

        model.addAttribute("files", files);

        return "file-list";
    }
}
