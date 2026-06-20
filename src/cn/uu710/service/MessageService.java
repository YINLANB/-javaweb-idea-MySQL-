package cn.uu710.service;

import cn.uu710.dao.MessageDao;
import cn.uu710.domain.Message;
import cn.uu710.util.ConnUtil;
import cn.uu710.vo.PageVO;

import java.util.List;

/**
 * 消息Service
 */
public class MessageService {
    private MessageDao dao = new MessageDao();

    /**
     * 分页查询所有消息（管理员端）
     */
    public PageVO<Message> findAll(int page, int recordOfPage) {
        try {
            PageVO<Message> pageVO = new PageVO<>();
            int recordCount = dao.getRecordCount();
            int pageCount = ((recordCount - 1) / recordOfPage) + 1;
            if (page < 1) {
                page = 1;
            }
            if (page > pageCount) {
                page = pageCount;
            }
            List<Message> list = dao.findAll(page, recordOfPage);
            pageVO.setPageCount(pageCount);
            pageVO.setRecordCount(recordCount);
            pageVO.setPage(page);
            pageVO.setRecordOfPage(recordOfPage);
            pageVO.setList(list);
            return pageVO;
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        } finally {
            ConnUtil.closeConn();
        }
    }

    /**
     * 查询某用户收到的消息（学生端，分页）
     */
    public PageVO<Message> findByReceiver(int receiver, int page, int recordOfPage) {
        try {
            PageVO<Message> pageVO = new PageVO<>();
            int recordCount = dao.getReceiverRecordCount(receiver);
            int pageCount = ((recordCount - 1) / recordOfPage) + 1;
            if (page < 1) {
                page = 1;
            }
            if (page > pageCount) {
                page = pageCount;
            }
            List<Message> list = dao.findByReceiver(receiver, page, recordOfPage);
            pageVO.setPageCount(pageCount);
            pageVO.setRecordCount(recordCount);
            pageVO.setPage(page);
            pageVO.setRecordOfPage(recordOfPage);
            pageVO.setList(list);
            return pageVO;
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        } finally {
            ConnUtil.closeConn();
        }
    }

    /**
     * 发送消息
     */
    public int add(Message message) {
        try {
            return dao.add(message);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnUtil.closeConn();
        }
        return -1;
    }

    /**
     * 标记消息为已读
     */
    public int markAsRead(int id) {
        try {
            return dao.markAsRead(id);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnUtil.closeConn();
        }
        return -1;
    }

    /**
     * 删除消息（逻辑删除）
     */
    public int delete(int id) {
        try {
            return dao.delete(id);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnUtil.closeConn();
        }
        return -1;
    }

    /**
     * 获取某用户未读消息数
     */
    public int getUnreadCount(int receiver) {
        try {
            return dao.getUnreadCount(receiver);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnUtil.closeConn();
        }
        return 0;
    }

    /**
     * 根据ID获取消息详情
     */
    public Message getById(int id) {
        try {
            return dao.getById(id);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnUtil.closeConn();
        }
        return null;
    }
}
