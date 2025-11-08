package org.burkina.carnet.sante.dto;

/**
 * DTO pour les requêtes de pagination standardisées
 */
public class PageRequestDTO {
    private int page = 0;
    private int size = 20;
    private String sortBy = "id";
    private String sortDirection = "ASC";

    public PageRequestDTO() {}

    public PageRequestDTO(int page, int size) {
        this.page = page;
        this.size = size;
    }

    public PageRequestDTO(int page, int size, String sortBy, String sortDirection) {
        this.page = page;
        this.size = size;
        this.sortBy = sortBy;
        this.sortDirection = sortDirection;
    }

    // Getters and Setters
    public int getPage() { return page; }
    public void setPage(int page) { this.page = page; }

    public int getSize() { return size; }
    public void setSize(int size) { 
        // Limiter la taille maximale pour éviter les problèmes de performance
        this.size = Math.min(size, 100); 
    }

    public String getSortBy() { return sortBy; }
    public void setSortBy(String sortBy) { this.sortBy = sortBy; }

    public String getSortDirection() { return sortDirection; }
    public void setSortDirection(String sortDirection) { 
        if ("DESC".equalsIgnoreCase(sortDirection)) {
            this.sortDirection = "DESC";
        } else {
            this.sortDirection = "ASC";
        }
    }
}

