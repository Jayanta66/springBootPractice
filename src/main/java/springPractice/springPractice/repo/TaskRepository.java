package springPractice.springPractice.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import jakarta.transaction.Transactional;
import springPractice.springPractice.beans.Task;


public interface TaskRepository extends JpaRepository<Task, Long>  {

	
	@Transactional
	@Modifying
	@Query(value="insert into task (title) value(:title)", nativeQuery=true)
	void addJpa(@Param("title") String title);

	
	@Transactional
	@Modifying
	@Query(value="update task t set t.title=:title where t.id=:id", nativeQuery=true)
	void updateJpa(@Param("id") Long id, @Param("title") String title);


	@Transactional
	@Modifying
	@Query(value="delete t from task t where t.id=:id", nativeQuery=true)
	void delJpa(@Param("id") Long id);

	
	@Transactional
//	@Query("select t from task t where t.id=:id")
	@Query("SELECT t FROM Task t WHERE t.id = :id")
	Task gall(@Param("id") Long id);

}
