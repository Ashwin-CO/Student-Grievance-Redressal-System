package com.examly.springapp.model;

import jakarta.persistence.*;

@Entity
@Table(name = "comments")
public class Comment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long commentId;
    private String content;
    private Boolean isInternal;
    
    @ManyToOne
    @JoinColumn(name = "grievance_id")
    private Grievance grievance;
    
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    public Long getCommentId() { return commentId; }
    public void setCommentId(Long commentId) { this.commentId = commentId; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    public Boolean getIsInternal() { return isInternal; }
    public void setIsInternal(Boolean isInternal) { this.isInternal = isInternal; }
    public Grievance getGrievance() { return grievance; }
    public void setGrievance(Grievance grievance) { this.grievance = grievance; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
}