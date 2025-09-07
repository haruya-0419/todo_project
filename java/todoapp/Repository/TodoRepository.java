package todoapp.Repository;

import java.util.List;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import todoapp.Entity.TodoEntity;

@Repository
public class TodoRepository {

    private final JdbcTemplate jdbcTemplate;

	public TodoRepository(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}

	// 全件取得
	public List<TodoEntity> findAll() {
		String sql = "SELECT id, content, done FROM mst_todo";
		return jdbcTemplate.query(sql, (rs, rowNum) -> {
			TodoEntity todo = new TodoEntity();
			todo.setId(rs.getInt("id"));
			todo.setContent(rs.getString("content"));
			todo.setDone(rs.getBoolean("done"));
			return todo;
			});
	    }

	    // 追加
	    public void save(String content) {
	        String sql = "INSERT INTO mst_todo (content, done) VALUES (?, false)";
	        jdbcTemplate.update(sql, content);
	    }

	    // 完了に更新
	    public void markDone(Long id) {
	        String sql = "UPDATE mst_todo SET done = true WHERE id = ?";
	        jdbcTemplate.update(sql, id);
	    }
}