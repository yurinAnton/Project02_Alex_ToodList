package com.app.todoListProj.services;

import com.app.todoListProj.model.TodoItem;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class TodoService {
//        @Value("${todo.file.path}")
//        private String filePath;

    public String FILE_PATH = "todos.csv";
    private final AtomicLong counter = new AtomicLong(1);

    public TodoService() {}
    public TodoService(String filePath) {
        this.FILE_PATH = filePath;
    }

    public void setPath(String FILE_PATH) {
        this.FILE_PATH = FILE_PATH;
    }

    public List<TodoItem> getAllTodos() {
        List<TodoItem> list = new ArrayList<>();

        try(BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            while((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                Long id = Long.parseLong(parts[0]);
                String title = parts[1];
                String description = parts[2];
                list.add(new TodoItem(id, title, description));
                counter.set(Math.max(counter.get(), id + 1));
            }
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return list;
    }

    public TodoItem create(TodoItem todo) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_PATH, true))) {
            todo.setId(counter.getAndIncrement());
            if (todo.getDescription().isEmpty()) {
                todo.setDescription("empty");
            }
            bw.write(todo.getId() + "," + todo.getTitle() + "," + todo.getDescription());
            bw.newLine();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return todo;
    }

    public void delete(Long id) {
        List<TodoItem> todos = getAllTodos();
        todos.removeIf(t -> t.getId().equals(id));
        rewriteFile(todos);
    }

    public void deleteAll() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_PATH))) {
            List<TodoItem> emptyList = new ArrayList<>();
            rewriteFile(emptyList);
            counter.set(1);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public TodoItem searchAllItems(String searchTitle) {
        List<TodoItem> todos = getAllTodos();
        TodoItem finded = null;
        for (TodoItem t : todos) {
            if (t.getTitle().contains(searchTitle)) {
                finded = t;
            }
        }
        return finded;
    }

    public TodoItem update(Long id, TodoItem updated) {
        List<TodoItem> todos = getAllTodos();
        for (TodoItem t : todos) {
            if (t.getId().equals(id)) {
                t.setDescription(updated.getDescription());
            }
        }
        rewriteFile(todos);
        return updated;
    }


    private void rewriteFile(List<TodoItem> todos) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_PATH))) {
            for (TodoItem t : todos) {
                bw.write(t.getId() + "," + t.getTitle() + "," + t.getDescription());
                bw.newLine();
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }


}
