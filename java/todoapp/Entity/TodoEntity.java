package todoapp.Entity;

import org.springframework.boot.autoconfigure.domain.EntityScan;

@EntityScan
public class TodoEntity {
	
	/** マスタID */
	private int id;
	/** TODO内容 */
	private String content;
	/** 完了フラグ */
	private boolean doneFlg;

	/**
	 * @return id
	 */
	public int getId() {
		return id;
	}

	/**
	 * @param id セットする id
	 */
	public void setId(int id) {
		this.id = id;
	}

	/**
	 * @return todoContent
	 */
	public String getContent() {
		return content;
	}

	/**
	 * @param todoContent セットする todoContent
	 */
	public void setContent(String content) {
		this.content = content;
	}

	/**
	 * @return done
	 */
	public boolean isDone() {
		return doneFlg;
	}

	/**
	 * @param done セットする done
	 */
	public void setDone(boolean doneFlg) {
		this.doneFlg = doneFlg;
	}
}
