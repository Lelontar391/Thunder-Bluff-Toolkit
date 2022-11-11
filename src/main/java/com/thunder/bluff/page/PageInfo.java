package com.thunder.bluff.page;

import java.util.List;

/**
 * <b><code>PageInfo</code></b>
 * <p/>
 * Description
 * <p/>
 * <b>Creation Time:</b> 2022/11/11 4:56 PM.
 *
 * @author zhennan.Xu
 * @since Thunder-Bluff-Toolkit
 */
public class PageInfo {

    /**
     * 当前页数
     */
    private int pageNum = 1;
    /**
     * 每页记录数
     */
    private int pageSize;
    /**
     * 每页最大记录数
     */
    private int maxpageSize;
    /**
     * 总数
     */
    private long total;
    /**
     * 总页数
     */
    private int totalPage;
    // 查询路径(用于复用分页链接)
    private String path;
    /**
     * 结果集
     */
    private List<?> rows;

    public PageInfo() {
    }

    public PageInfo(int pageNum, int pageSize) {
        this.pageNum = pageNum;
        this.pageSize = pageSize;
        this.maxpageSize = Integer.MAX_VALUE;
        this.total = 0;
    }

    public PageInfo(int pageNum, int pageSize, int maxpageSize) {
        this.pageNum = pageNum;
        this.pageSize = pageSize;
        this.maxpageSize = maxpageSize;
        this.total = 0;
    }

    public PageInfo(int pageNum, int pageSize, long total) {
        this.pageNum = pageNum;
        this.pageSize = pageSize;
        this.maxpageSize = Integer.MAX_VALUE;
        this.total = total;
    }

    public PageInfo(int pageNum, int pageSize, int maxpageSize, long total) {
        this.pageNum = pageNum;
        this.pageSize = pageSize;
        this.maxpageSize = maxpageSize;
        this.total = total;
    }

    public static int countTotalPage(final int totalCount, final int pageSize) {
        if (totalCount == 0) {
            return 1;
        }
        if (totalCount % pageSize == 0) {
            return totalCount / pageSize; // 刚好整除
        } else {
            return totalCount / pageSize + 1; // 不能整除则总页数为：商 + 1
        }
    }

    public void setPageSize(int pageSize) {
        this.pageSize = pageSize;
    }

    public int getPageNum() {
        return pageNum;
    }

    public void setPageNum(int pageNum) {
        this.pageNum = pageNum;
    }

    public void nextPageNum() {
        this.pageNum = this.pageNum + 1;
    }

    public int getpageSize() {
        return pageSize;
    }

    public int getMaxpageSize() {
        return maxpageSize;
    }

    public void setMaxpageSize(int maxpageSize) {
        this.maxpageSize = maxpageSize;
    }

    public long getTotal() {
        return total;
    }

    public void setTotal(long total) {
        this.total = total;
    }

    public int getTotalPage() {
        return totalPage;
    }

    public void setTotalPage(int totalPage) {
        this.totalPage = totalPage;
    }

    public List<?> getRows() {
        return rows;
    }

    public void setRows(List<?> rows) {
        this.rows = rows;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    /**
     * 获取起始页码
     *
     * @return
     */
    public int getFrom() {
        if (pageNum <= 0) {
            pageNum = 1;
        }
        int from = pageNum - 2;
        if (from < 1) {
            return 1;
        }
        if (from > getTotalPage()) {
            return getTotalPage() - 2;
        }
        return from;
    }

    /**
     * 获取结束页码
     *
     * @return
     */
    public int getTo() {
        int to = pageNum + 2;
        int total = getTotalPage();
        return to > total ? total : to;
    }

    public int getOffset() {
        return pageNum * pageSize - pageSize;
    }
}
