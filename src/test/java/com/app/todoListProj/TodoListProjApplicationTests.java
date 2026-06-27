package com.app.todoListProj;

import com.app.todoListProj.model.TodoItem;
import com.app.todoListProj.services.TodoService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.io.File;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
class TodoListProjApplicationTests {


    @Autowired
    private TodoService service;
	private File tempFile;

	@BeforeEach
	void setUp() throws Exception {
		tempFile = File.createTempFile("testTodos", ".csv");
//		tempFile.deleteOnExit();
		TodoService service = new TodoService();
		service.setPath(tempFile.getAbsolutePath());
		service.deleteAll();
	}

	@Test
	public void test_createWithEmptyDescription() {
		TodoItem todo = new TodoItem(null,"Test_empty", "");
		TodoItem created = service.create(todo);

		assertEquals("empty", created.getDescription());
		service.deleteAll();
	}

	@Test
	public void test_CreateAndGetAll() {

		service.create(new TodoItem(null, "Test_create1", "Test_Description"));
		service.create(new TodoItem(null, "Test_create2", "Test_Description"));
		List<TodoItem> todos = service.getAllTodos();
		assertEquals(2, todos.size());
		assertEquals("Test_create1", todos.get(0).getTitle());
		assertEquals("Test_create2", todos.get(1).getTitle());
		service.deleteAll();
	}

	@Test
	public void delete_TodoTask() {
		TodoItem todo = new TodoItem(null,"Test_delete", "Test_Description");
		TodoItem deleted = service.create(todo);
		service.delete(deleted.getId());
		List<TodoItem> allTodos = service.getAllTodos();

		for (TodoItem item : allTodos) {
			if (item.getId().equals(deleted.getId())) {
				deleted = null;
			}
		}

		assertEquals(todo, deleted);
	}


}

//getAllTodos() - получение всех задач
//create() - создание задачи
//delete() - удаление задачи
//deleteAll() - удаление всех задач
//findItem() - поиск задачи
//update() - обновление задачи



//@Test
//void testUpdate() {
//	Todo created = service.create(new Todo(null, "Old", false));
//	service.update(created.getId(), new Todo(null, "New", true));
//	List<Todo> todos = service.getAll();
//	assertEquals(1, todos.size());
//	assertEquals("New", todos.get(0).getTitle());
//	assertTrue(todos.get(0).isCompleted());
//}
//@Test
//void testDelete() {
//	Todo t1 = service.create(new Todo(null, "Task 1", false));
//	service.create(new Todo(null, "Task 2", false));
//	service.delete(t1.getId());
//	List<Todo> todos = service.getAll();
//	assertEquals(1, todos.size());
//	assertEquals("Task 2", todos.get(0).getTitle());
//}
//@Test
//void testDeleteAll() {
//	service.create(new Todo(null, "Task 1", false));
//	service.create(new Todo(null, "Task 2", false));
//	service.deleteAll();
//	List<Todo> todos = service.getAll();
//	assertTrue(todos.isEmpty());
//}