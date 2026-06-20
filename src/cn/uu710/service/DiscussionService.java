package cn.uu710.service;

import cn.uu710.dao.DiscussionDao;
import cn.uu710.domain.Discussion;
import cn.uu710.util.ConnUtil;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 讨论区Service
 */
public class DiscussionService {
    private DiscussionDao dao = new DiscussionDao();

    /**
     * 获取评论树形结构（顶级评论 + 回复列表）
     * 顶级评论（parent_id=0）按时间倒序，每条顶级评论下的回复按时间正序
     *
     * @param questionNumId 题目ID
     * @return 顶级评论列表，每条顶级评论包含replyList
     */
    public List<Discussion> getDiscussionTree(int questionNumId) {
        try {
            List<Discussion> allList = dao.findByQuestionNumId(questionNumId);

            // 按parent_id分组
            Map<Integer, List<Discussion>> grouped = allList.stream()
                    .collect(Collectors.groupingBy(Discussion::getParentId));

            // 获取顶级评论（parent_id=0），按时间倒序
            List<Discussion> topList = grouped.getOrDefault(0, new ArrayList<>());
            Collections.sort(topList, new Comparator<Discussion>() {
                @Override
                public int compare(Discussion d1, Discussion d2) {
                    return d2.getCreateTime().compareTo(d1.getCreateTime());
                }
            });

            // 为每条顶级评论设置回复列表（按时间正序）
            for (Discussion top : topList) {
                List<Discussion> replies = grouped.getOrDefault(top.getId(), new ArrayList<>());
                Collections.sort(replies, new Comparator<Discussion>() {
                    @Override
                    public int compare(Discussion d1, Discussion d2) {
                        return d1.getCreateTime().compareTo(d2.getCreateTime());
                    }
                });
                top.setReplyList(replies);
            }

            return topList;
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        } finally {
            ConnUtil.closeConn();
        }
    }

    /**
     * 发表评论
     *
     * @param discussion 评论对象
     * @return 影响行数
     */
    public int add(Discussion discussion) {
        try {
            return dao.add(discussion);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnUtil.closeConn();
        }
        return -1;
    }

    /**
     * 删除评论（逻辑删除）
     *
     * @param id 评论ID
     * @return 影响行数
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
     * 获取某题的评论数量
     *
     * @param questionNumId 题目ID
     * @return 评论数量
     */
    public int getRecordCount(int questionNumId) {
        try {
            return dao.getRecordCount(questionNumId);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnUtil.closeConn();
        }
        return 0;
    }

    /**
     * 根据ID获取单条评论
     *
     * @param id 评论ID
     * @return 评论对象
     */
    public Discussion getById(int id) {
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
