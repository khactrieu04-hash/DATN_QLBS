package com.bookstore.entity;

import jakarta.persistence.*;
import lombok.*;
import java.sql.Timestamp;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

@Data
@NoArgsConstructor
@AllArgsConstructor
@MappedSuperclass
public abstract class BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @CreationTimestamp
    @Column(name = "NgayTao", updatable = false)
    private Timestamp ngayTao;

    @UpdateTimestamp
    @Column(name = "NgayCapNhat")
    private Timestamp ngayCapNhat;
}
