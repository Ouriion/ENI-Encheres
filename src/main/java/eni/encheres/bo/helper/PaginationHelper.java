package eni.encheres.bo.helper;

public class PaginationHelper {
    int totalPages;
    int currentPage;

    public PaginationHelper(int totalPages, int currentPage) {
        this.totalPages = totalPages;
        this.currentPage = currentPage;
    }

    public PaginationHelper() {
    }

    public int addPage(int page) {
        return getCurrentPage() + page;
    }

    public int getTotalPages() {
        return totalPages;
    }

    public void setTotalPages(int totalPages) {
        this.totalPages = totalPages;
    }

    public int getCurrentPage() {
        return currentPage;
    }

    public void setCurrentPage(int currentPage) {
        this.currentPage = currentPage;
    }
}
