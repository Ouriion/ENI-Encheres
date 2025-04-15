package eni.encheres.bo.utils;

public class PaginationUtils {
    int totalPages;
    int currentPage;

    public PaginationUtils(int totalPages, int currentPage) {
        this.totalPages = totalPages;
        this.currentPage = currentPage;
    }

    public PaginationUtils() {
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
