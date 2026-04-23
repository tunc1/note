package note.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Note {
    @Id
    @SequenceGenerator(name = "NOTE_SEQUENCE_GENERATOR",sequenceName="NOTE_SEQUENCE",allocationSize=100)
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="NOTE_SEQUENCE_GENERATOR")
    private Long id;

    @Column(nullable = false)
    private String text;

    @Column(name = "create_date", nullable = false, updatable = false)
    private LocalDateTime createDate;
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getText() { return text; }
    public void setText(String text) { this.text = text; }
    public LocalDateTime getCreateDate() { return createDate; }
    public void setCreateDate(LocalDateTime createDate) { this.createDate = createDate; }
}