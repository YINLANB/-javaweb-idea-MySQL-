package cn.uu710.service;

import cn.uu710.dao.StudentAnswerDao;
import cn.uu710.domain.StudentAnswer;
import cn.uu710.util.ConnUtil;
import cn.uu710.vo.PageVO;

import java.sql.SQLException;
import java.util.List;


public class StudentAnswerService {
	private StudentAnswerDao studentAnswerDao=new StudentAnswerDao();
	
	public boolean existByStudentNum(int studentNum){
		try {
			return studentAnswerDao.existByStudentNum(studentNum);
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			ConnUtil.closeConn();
		}
		return true;
	}
	

	public boolean add(StudentAnswer studentAnswer) {
		try {
			boolean result = studentAnswerDao.add(studentAnswer);
			return result;
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			ConnUtil.closeConn();

		}
		return false;
	}

	public int getScore(Integer id) {
		try {
			return studentAnswerDao.getScore(id);
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			ConnUtil.closeConn();
		}
		return 0;
	}

	public PageVO<StudentAnswer> search(int page, int recordOfPage) {
		try {
			PageVO<StudentAnswer> pageVO = new PageVO<StudentAnswer>();

			int recordCount = this.studentAnswerDao.getRecordCount();

			int pageCount = ((recordCount - 1) / recordOfPage) + 1;
			if (page < 1) {
				page = 1;
			}
			if (page > pageCount) {
				page = pageCount;
			}

			List<StudentAnswer> studentAnswerList = this.studentAnswerDao
					.search(page, recordOfPage);

			pageVO.setPageCount(pageCount);
			pageVO.setRecordCount(recordCount);
			pageVO.setPage(page);
			pageVO.setRecordOfPage(recordOfPage);
			pageVO.setList(studentAnswerList);
			return pageVO;
		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException(e);
		} finally {
			ConnUtil.closeConn();
		}
	}

	public StudentAnswer getById(Integer id) throws ClassNotFoundException {
		try {
			StudentAnswer studentAnswer = studentAnswerDao.getById(id);
			return studentAnswer;
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			ConnUtil.closeConn();
		}
		return null;
	}

	public List<StudentAnswer> findAll(int studentNum) {
		try {
			return studentAnswerDao.findAll(studentNum);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			ConnUtil.closeConn();
		}
		return null;
	}

	public boolean exist(Integer studentNum) {
		try {
			return studentAnswerDao.exist(studentNum);
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			ConnUtil.closeConn();
		}
		return false;

	}

	/**
	 * 更新切屏次数和作弊标记
	 * @param studentNum 学号
	 * @param switchCount 切屏次数
	 * @param cheatFlag 作弊标记
	 * @return 是否更新成功
	 */
	public boolean updateCheatInfo(int studentNum, int switchCount, int cheatFlag) {
		try {
			return studentAnswerDao.updateCheatInfo(studentNum, switchCount, cheatFlag);
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			ConnUtil.closeConn();
		}
		return false;
	}

	/**
	 * 根据学号获取最新的答题记录
	 * @param studentNum 学号
	 * @return StudentAnswer
	 */
	public StudentAnswer getLatestByStudentNum(int studentNum) {
		try {
			return studentAnswerDao.getLatestByStudentNum(studentNum);
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			ConnUtil.closeConn();
		}
		return null;
	}

	/**
	 * 查询所有疑似作弊记录（分页）
	 * @param page 页码
	 * @param recordOfPage 每页记录数
	 * @return 分页VO
	 */
	public PageVO<StudentAnswer> searchCheatRecords(int page, int recordOfPage) {
		try {
			PageVO<StudentAnswer> pageVO = new PageVO<StudentAnswer>();

			int recordCount = this.studentAnswerDao.getCheatRecordCount();

			int pageCount = ((recordCount - 1) / recordOfPage) + 1;
			if (page < 1) {
				page = 1;
			}
			if (page > pageCount) {
				page = pageCount;
			}

			List<StudentAnswer> studentAnswerList = this.studentAnswerDao
					.searchCheatRecords(page, recordOfPage);

			pageVO.setPageCount(pageCount);
			pageVO.setRecordCount(recordCount);
			pageVO.setPage(page);
			pageVO.setRecordOfPage(recordOfPage);
			pageVO.setList(studentAnswerList);
			return pageVO;
		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException(e);
		} finally {
			ConnUtil.closeConn();
		}
	}
}
