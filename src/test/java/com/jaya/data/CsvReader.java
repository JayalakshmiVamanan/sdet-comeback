package com.jaya.data;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import com.jaya.data.*;

public final class CsvReader {
    private CsvReader(){}

    public static List<LoginCase> readLoginCases(Path path){
        List<String> lines;

        try{
            lines = Files.readAllLines(path);
        } catch (IOException e) {
            throw new TestDataException("Could not read test data file : "+ path, e);
        }

        List<LoginCase> cases = new ArrayList<>();
        for (int i =1; i<lines.size(); i++){
            String line = lines.get(i);
            if(line.isBlank())
                continue;
            String[] cols = line.split(",", -1);
            if(cols.length != 3)
                throw new TestDataException("%s line %d: expected 3 columns but found %d -> '%s'".formatted(path.getFileName(), i+1, cols.length, line));
            try{
                cases.add(new LoginCase(cols[0].trim(), cols[1].trim(), Expected.valueOf(cols[2].trim())));
            }catch (IllegalArgumentException e){
                throw new TestDataException("%s line %d: unknown expected value '%s'".formatted(path.getFileName(), i+1, cols[2].trim()),e);
            }
        }
    return List.copyOf(cases);
    }
}
