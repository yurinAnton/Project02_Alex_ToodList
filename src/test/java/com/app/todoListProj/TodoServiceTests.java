package com.app.todoListProj;


import com.app.todoListProj.model.TodoItem;
import com.app.todoListProj.services.TodoService;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.springframework.beans.factory.annotation.Autowired;

import static org.junit.jupiter.api.Assertions.assertEquals;


public class TodoServiceTests {

    @Mock
    private TodoService todoService;

//    @Test
//    public void create_WithEmptyDescription() {
//    TodoItem todo = new TodoItem("Title", "");
//    TodoItem created = todoService.create(todo);
//
//    assertEquals("empty", created.getDescription());
//    }



}

