package springPractice.springPractice.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import springPractice.springPractice.Service.TaskService;
import springPractice.springPractice.beans.Task;

@RestController
@RequestMapping("/api")
public class TaskController {

	@Autowired
	public TaskService service;

	@PostMapping
	public ResponseEntity<?> add(@RequestBody Task task) {

		service.add(task);

		return ResponseEntity.ok(task);
	}

	@PutMapping("/{id}")
	public ResponseEntity<?> update(@PathVariable("id") Long id, @RequestBody Task task) {

		service.update(id, task);

		return ResponseEntity.ok(task);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<?> delet(@PathVariable("id") Long id) {
		service.del(id);

		return ResponseEntity.ok("Deleted");
	}

	@GetMapping("/{id}")
	public ResponseEntity<?> g(@PathVariable("id") Long id) {

		Task task = service.gid(id);

		return ResponseEntity.ok(task);
	}

	@GetMapping
	public ResponseEntity<?> gall() {

		List<Task> task = service.gall();

		return ResponseEntity.ok(task);
	}

	@PostMapping("/jpa")
	public ResponseEntity<?> addJpa(@RequestBody Task task) {
		service.add(task);
		return ResponseEntity.ok(task);
	}
	
	
	@PutMapping("/jpa/{id}")
	public ResponseEntity<?> updateJpa(@PathVariable("id") Long id, @RequestBody Task task){
		
		service.updateJpa(id, task);
		
		return ResponseEntity.ok(task);
	}
	
	
	@DeleteMapping("/jpa/{id}")
	public ResponseEntity<?> deleteJpa(@PathVariable("id") Long id){
		
		service.delJpa(id);
		
		return ResponseEntity.ok("Deleted");
	}
	
	
	@GetMapping("/jpa/{id}")
	public ResponseEntity<?> gaal(@PathVariable("id") Long id, @RequestBody Task task){ 
		service.gallJpa(id, task);	
		return ResponseEntity.ok(task);
	}

}
