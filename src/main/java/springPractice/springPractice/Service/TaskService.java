package springPractice.springPractice.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import springPractice.springPractice.beans.Task;
import springPractice.springPractice.repo.TaskRepository;

@Service
public class TaskService {
	
	@Autowired
	public TaskRepository repo;
	
	public Task add(Task task) {
		
		return repo.save(task);
	}
	
	
	
	public Task update(Long id, Task task) {
		
		Optional<Task> o = repo.findById(id);
		
		Task tsk = o.get();
		tsk.setTitle(task.getTitle());
		repo.save(tsk);
		
		return task;
	}



	public Optional<Task> del(Long id) {
		
		Optional<Task> task = repo.findById(id);
		repo.deleteById(id);
		
		return task;
		
	}



	public Task gid(Long id) {

		Optional<Task> o = repo.findById(id);
		Task task = o.get();
		task.getTitle();
		
		return task;
	}



	public List<Task> gall() {
		
		return repo.findAll();
	}



	public void addJpa(Task task) {
		
		task.setTitle(task.getTitle());
		repo.save(task);
		
	}



	public void updateJpa(Long id, Task task) {

		
	repo.updateJpa(id, task.getTitle());
	}



	public void delJpa(Long id) {

		repo.delJpa(id);
	}



	public void gallJpa(Long id, Task task) {

		repo.gall(id);
		
	}







}
