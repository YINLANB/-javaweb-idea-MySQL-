package cn.uu710.dao;


import cn.uu710.domain.StudentAnswer;
import cn.uu710.domain.StudentInfo;
import cn.uu710.util.ConnUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


public class StudentAnswerDao {
	private static final String TABLE_NAME = "student_answer";
	/**
	 * 根据学号判断该学生是否答过题 如果返回true 答过 返回false 没有答过
	 *
	 * @param studentNum
	 * @return
	 * @throws SQLException
	 */
	public boolean existByStudentNum(int studentNum)
			throws  SQLException {
		Connection conn = ConnUtil.getConn();
		String sql = "SELECT COUNT(*) AS recordCount FROM student_answer WHERE student_num_id=? ";
		PreparedStatement stmt = null;
		ResultSet rs = null;
		try {
			stmt = conn.prepareStatement(sql);
			stmt.setInt(1, studentNum);
			rs = stmt.executeQuery();
			rs.next();
			return rs.getInt("recordCount") > 0;
		} finally {
			if (rs != null) {
				try { rs.close(); } catch (SQLException e) { e.printStackTrace(); }
			}
			if (stmt != null) {
				try { stmt.close(); } catch (SQLException e) { e.printStackTrace(); }
			}
		}
	}

	public boolean add(StudentAnswer studentAnswer) throws SQLException{
		String sql = "INSERT INTO student_answer(student_num_id,question_num_id,answer_type,student_score,start_time,submit_time,create_time) VALUES(?,?,?,?,?,?,now())";
		Connection conn = ConnUtil.getConn();
		PreparedStatement pstat = null;
		try {
			pstat = conn.prepareStatement(sql);
			pstat.setInt(1, studentAnswer.getStudentNumId());
			pstat.setInt(2, studentAnswer.getQuestionNumId());
			pstat.setString(3, studentAnswer.getAnswerType());
			pstat.setInt(4, studentAnswer.getStudentScore());
			if (studentAnswer.getStartTime() != null) {
				pstat.setTimestamp(5, new java.sql.Timestamp(studentAnswer.getStartTime().getTime()));
			} else {
				pstat.setTimestamp(5, null);
			}
			if (studentAnswer.getSubmitTime() != null) {
				pstat.setTimestamp(6, new java.sql.Timestamp(studentAnswer.getSubmitTime().getTime()));
			} else {
				pstat.setTimestamp(6, null);
			}
			int refectRows = pstat.executeUpdate();
			return refectRows > 0;
		} finally {
			if (pstat != null) {
				try { pstat.close(); } catch (SQLException e) { e.printStackTrace(); }
			}
		}
	}

	public List<StudentAnswer> search(int page, int recordOfpage)
			throws SQLException{
		List<StudentAnswer> studentAnswerList = new ArrayList<StudentAnswer>();
		String sql = " SELECT a.*, s.student_name, s.student_num "
				+ " FROM student_answer a inner join student_info s on a.student_num_id=s.student_num "
				+ " ORDER BY a.create_time DESC " + " LIMIT ?,?";
		Connection conn = ConnUtil.getConn();
		PreparedStatement pstat = null;
		ResultSet rs = null;
		try {
			pstat = conn.prepareStatement(sql);
			pstat.setInt(1, (page - 1) * recordOfpage);
			pstat.setInt(2, recordOfpage);
			rs = pstat.executeQuery();
			while (rs.next()) {
				StudentAnswer studentAnswer = new StudentAnswer();
				studentAnswer.setId(rs.getInt("id"));
				studentAnswer.setStudentNumId(rs.getInt("student_num_id"));
				studentAnswer.setQuestionNumId(rs.getInt("question_num_id"));
				studentAnswer.setAnswerType(rs.getString("answer_type"));
				studentAnswer.setStudentScore(rs.getInt("student_score"));
				studentAnswer.setStartTime(rs.getTimestamp("start_time"));
				studentAnswer.setSubmitTime(rs.getTimestamp("submit_time"));
				studentAnswer.setCreateTime(rs.getTimestamp("create_time"));
				studentAnswer.setCreator(rs.getInt("creator"));
				studentAnswer.setOperateTime(rs.getTimestamp("operate_time"));
				studentAnswer.setOperator(rs.getInt("operator"));
				studentAnswer.setSwitchCount(rs.getInt("switch_count"));
				studentAnswer.setCheatFlag(rs.getInt("cheat_flag"));

				StudentInfo studentInfo = new StudentInfo();
				studentInfo.setStudentNum(rs.getInt("student_num"));
				studentInfo.setStudentName(rs.getString("student_name"));
				studentAnswer.setStudentInfo(studentInfo);

				studentAnswerList.add(studentAnswer);
			}
			return studentAnswerList;
		} finally {
			if (rs != null) {
				try { rs.close(); } catch (SQLException e) { e.printStackTrace(); }
			}
			if (pstat != null) {
				try { pstat.close(); } catch (SQLException e) { e.printStackTrace(); }
			}
		}
	}

	public int getRecordCount() throws SQLException {
		String sql = "select count(*) as recordCount from student_answer";
		Connection conn = ConnUtil.getConn();
		PreparedStatement pstat = null;
		ResultSet rs = null;
		try {
			pstat = conn.prepareStatement(sql);
			rs = pstat.executeQuery();
			rs.next();
			return rs.getInt("recordCount");
		} finally {
			if (rs != null) {
				try { rs.close(); } catch (SQLException e) { e.printStackTrace(); }
			}
			if (pstat != null) {
				try { pstat.close(); } catch (SQLException e) { e.printStackTrace(); }
			}
		}
	}

	public int getScore(Integer id) throws  SQLException {
		String sql = "select sum(student_score) as sumscore from student_answer where student_num_id=?";
		Connection conn = ConnUtil.getConn();
		PreparedStatement pstat = null;
		ResultSet rs = null;
		try {
			pstat = conn.prepareStatement(sql);
			pstat.setInt(1, id);
			rs = pstat.executeQuery();
			if (rs.next()) {
				return rs.getInt("sumscore");
			}
			return 0;
		} finally {
			if (rs != null) {
				try { rs.close(); } catch (SQLException e) { e.printStackTrace(); }
			}
			if (pstat != null) {
				try { pstat.close(); } catch (SQLException e) { e.printStackTrace(); }
			}
		}
	}

	public StudentAnswer getById(Integer id) throws SQLException{
		String sql = "SELECT a.*, s.student_name, s.student_num "
				+ " FROM student_answer a inner join student_info s on a.student_num_id=s.student_num "
				+ " where a.id=? ";
		Connection conn = ConnUtil.getConn();
		PreparedStatement pstat = null;
		ResultSet rs = null;
		try {
			pstat = conn.prepareStatement(sql);
			pstat.setInt(1, id);
			rs = pstat.executeQuery();

			if (rs.next()) {
				StudentAnswer studentAnswer = new StudentAnswer();
				studentAnswer.setId(rs.getInt("id"));
				studentAnswer.setStudentNumId(rs.getInt("student_num_id"));
				studentAnswer.setQuestionNumId(rs.getInt("question_num_id"));
				studentAnswer.setAnswerType(rs.getString("answer_type"));
				studentAnswer.setStudentScore(rs.getInt("student_score"));
				studentAnswer.setStartTime(rs.getTimestamp("start_time"));
				studentAnswer.setSubmitTime(rs.getTimestamp("submit_time"));
				studentAnswer.setCreateTime(rs.getTimestamp("create_time"));
				studentAnswer.setCreator(rs.getInt("creator"));
				studentAnswer.setOperateTime(rs.getTimestamp("operate_time"));
				studentAnswer.setOperator(rs.getInt("operator"));
				studentAnswer.setSwitchCount(rs.getInt("switch_count"));
				studentAnswer.setCheatFlag(rs.getInt("cheat_flag"));

				StudentInfo studentInfo = new StudentInfo();
				studentInfo.setStudentNum(rs.getInt("student_num"));
				studentInfo.setStudentName(rs.getString("student_name"));
				studentAnswer.setStudentInfo(studentInfo);

				return studentAnswer;
			}
			return null;
		} finally {
			if (rs != null) {
				try { rs.close(); } catch (SQLException e) { e.printStackTrace(); }
			}
			if (pstat != null) {
				try { pstat.close(); } catch (SQLException e) { e.printStackTrace(); }
			}
		}
	}

	public List<StudentAnswer> findAll(int studentNum) throws Exception {
		List<StudentAnswer> studentAnswerList = new ArrayList<StudentAnswer>();

		String sql = " SELECT * FROM ".concat(TABLE_NAME)
				+ " WHERE student_num_id=? ORDER BY question_num_id ";
		Connection conn = ConnUtil.getConn();
		PreparedStatement pstat = null;
		ResultSet rs = null;
		try {
			pstat = conn.prepareStatement(sql);
			pstat.setInt(1, studentNum);
			rs = pstat.executeQuery();
			while (rs.next()) {
				StudentAnswer studentAnswer = new StudentAnswer();
				studentAnswer.setId(rs.getInt("id"));
				studentAnswer.setAnswerType(rs.getString("answer_type"));
				studentAnswer.setQuestionNumId(rs.getInt("question_num_id"));
				studentAnswer.setStartTime(rs.getTimestamp("start_time"));
				studentAnswer.setSubmitTime(rs.getTimestamp("submit_time"));
				studentAnswer.setCreateTime(rs.getTimestamp("create_time"));
				studentAnswer.setStudentScore(rs.getInt("student_score"));
				studentAnswer.setCreator(rs.getInt("creator"));
				studentAnswer.setOperateTime(rs.getTimestamp("operate_time"));
				studentAnswer.setOperator(rs.getInt("operator"));
				studentAnswer.setSwitchCount(rs.getInt("switch_count"));
				studentAnswer.setCheatFlag(rs.getInt("cheat_flag"));

				studentAnswerList.add(studentAnswer);
			}
			return studentAnswerList;
		} finally {
			if (rs != null) {
				try { rs.close(); } catch (SQLException e) { e.printStackTrace(); }
			}
			if (pstat != null) {
				try { pstat.close(); } catch (SQLException e) { e.printStackTrace(); }
			}
		}
	}

	public boolean exist(Integer studentNum) throws
			SQLException {
		String sql = " select count(*) as totalCount from student_answer where student_num_id=? ";
		Connection conn = ConnUtil.getConn();
		PreparedStatement pstat = null;
		ResultSet rs = null;
		try {
			pstat = conn.prepareStatement(sql);
			pstat.setInt(1, studentNum);
			rs = pstat.executeQuery();
			if (rs.next()) {
				return rs.getInt("totalCount") > 0;
			}
			return false;
		} finally {
			if (rs != null) {
				try { rs.close(); } catch (SQLException e) { e.printStackTrace(); }
			}
			if (pstat != null) {
				try { pstat.close(); } catch (SQLException e) { e.printStackTrace(); }
			}
		}
	}

	/**
	 * 更新切屏次数和作弊标记
	 * @param studentNum 学号
	 * @param switchCount 切屏次数
	 * @param cheatFlag 作弊标记
	 * @return 是否更新成功
	 */
	public boolean updateCheatInfo(int studentNum, int switchCount, int cheatFlag) throws SQLException {
		String sql = "UPDATE student_answer SET switch_count=?, cheat_flag=? WHERE student_num_id=?";
		Connection conn = ConnUtil.getConn();
		PreparedStatement pstat = null;
		try {
			pstat = conn.prepareStatement(sql);
			pstat.setInt(1, switchCount);
			pstat.setInt(2, cheatFlag);
			pstat.setInt(3, studentNum);
			int affectedRows = pstat.executeUpdate();
			return affectedRows > 0;
		} finally {
			if (pstat != null) {
				try { pstat.close(); } catch (SQLException e) { e.printStackTrace(); }
			}
		}
	}

	/**
	 * 根据学号获取最新的答题记录
	 * @param studentNum 学号
	 * @return StudentAnswer
	 */
	public StudentAnswer getLatestByStudentNum(int studentNum) throws SQLException {
		String sql = "SELECT a.*, s.student_name, s.student_num "
				+ " FROM student_answer a INNER JOIN student_info s ON a.student_num_id=s.student_num "
				+ " WHERE a.student_num_id=? ORDER BY a.create_time DESC LIMIT 1";
		Connection conn = ConnUtil.getConn();
		PreparedStatement pstat = null;
		ResultSet rs = null;
		try {
			pstat = conn.prepareStatement(sql);
			pstat.setInt(1, studentNum);
			rs = pstat.executeQuery();
			if (rs.next()) {
				StudentAnswer studentAnswer = new StudentAnswer();
				studentAnswer.setId(rs.getInt("id"));
				studentAnswer.setStudentNumId(rs.getInt("student_num_id"));
				studentAnswer.setQuestionNumId(rs.getInt("question_num_id"));
				studentAnswer.setAnswerType(rs.getString("answer_type"));
				studentAnswer.setStudentScore(rs.getInt("student_score"));
				studentAnswer.setStartTime(rs.getTimestamp("start_time"));
				studentAnswer.setSubmitTime(rs.getTimestamp("submit_time"));
				studentAnswer.setCreateTime(rs.getTimestamp("create_time"));
				studentAnswer.setCreator(rs.getInt("creator"));
				studentAnswer.setOperateTime(rs.getTimestamp("operate_time"));
				studentAnswer.setOperator(rs.getInt("operator"));
				studentAnswer.setSwitchCount(rs.getInt("switch_count"));
				studentAnswer.setCheatFlag(rs.getInt("cheat_flag"));

				StudentInfo studentInfo = new StudentInfo();
				studentInfo.setStudentNum(rs.getInt("student_num"));
				studentInfo.setStudentName(rs.getString("student_name"));
				studentAnswer.setStudentInfo(studentInfo);

				return studentAnswer;
			}
			return null;
		} finally {
			if (rs != null) {
				try { rs.close(); } catch (SQLException e) { e.printStackTrace(); }
			}
			if (pstat != null) {
				try { pstat.close(); } catch (SQLException e) { e.printStackTrace(); }
			}
		}
	}

	/**
	 * 查询所有疑似作弊记录（作弊标记=1）
	 * @param page 页码
	 * @param recordOfpage 每页记录数
	 * @return 疑似作弊记录列表
	 */
	public List<StudentAnswer> searchCheatRecords(int page, int recordOfpage) throws SQLException {
		List<StudentAnswer> studentAnswerList = new ArrayList<StudentAnswer>();
		String sql = " SELECT a.*, s.student_name, s.student_num "
				+ " FROM student_answer a INNER JOIN student_info s ON a.student_num_id=s.student_num "
				+ " WHERE a.cheat_flag=1 "
				+ " ORDER BY a.switch_count DESC " + " LIMIT ?,?";
		Connection conn = ConnUtil.getConn();
		PreparedStatement pstat = null;
		ResultSet rs = null;
		try {
			pstat = conn.prepareStatement(sql);
			pstat.setInt(1, (page - 1) * recordOfpage);
			pstat.setInt(2, recordOfpage);
			rs = pstat.executeQuery();
			while (rs.next()) {
				StudentAnswer studentAnswer = new StudentAnswer();
				studentAnswer.setId(rs.getInt("id"));
				studentAnswer.setStudentNumId(rs.getInt("student_num_id"));
				studentAnswer.setQuestionNumId(rs.getInt("question_num_id"));
				studentAnswer.setAnswerType(rs.getString("answer_type"));
				studentAnswer.setStudentScore(rs.getInt("student_score"));
				studentAnswer.setStartTime(rs.getTimestamp("start_time"));
				studentAnswer.setSubmitTime(rs.getTimestamp("submit_time"));
				studentAnswer.setCreateTime(rs.getTimestamp("create_time"));
				studentAnswer.setCreator(rs.getInt("creator"));
				studentAnswer.setOperateTime(rs.getTimestamp("operate_time"));
				studentAnswer.setOperator(rs.getInt("operator"));
				studentAnswer.setSwitchCount(rs.getInt("switch_count"));
				studentAnswer.setCheatFlag(rs.getInt("cheat_flag"));

				StudentInfo studentInfo = new StudentInfo();
				studentInfo.setStudentNum(rs.getInt("student_num"));
				studentInfo.setStudentName(rs.getString("student_name"));
				studentAnswer.setStudentInfo(studentInfo);

				studentAnswerList.add(studentAnswer);
			}
			return studentAnswerList;
		} finally {
			if (rs != null) {
				try { rs.close(); } catch (SQLException e) { e.printStackTrace(); }
			}
			if (pstat != null) {
				try { pstat.close(); } catch (SQLException e) { e.printStackTrace(); }
			}
		}
	}

	/**
	 * 获取疑似作弊记录总数
	 * @return 记录数
	 */
	public int getCheatRecordCount() throws SQLException {
		String sql = "SELECT COUNT(*) AS recordCount FROM student_answer WHERE cheat_flag=1";
		Connection conn = ConnUtil.getConn();
		PreparedStatement pstat = null;
		ResultSet rs = null;
		try {
			pstat = conn.prepareStatement(sql);
			rs = pstat.executeQuery();
			rs.next();
			return rs.getInt("recordCount");
		} finally {
			if (rs != null) {
				try { rs.close(); } catch (SQLException e) { e.printStackTrace(); }
			}
			if (pstat != null) {
				try { pstat.close(); } catch (SQLException e) { e.printStackTrace(); }
			}
		}
	}

}
