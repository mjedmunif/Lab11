package org.example.lab11.Model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Post {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull(message = "categoryId must be not empty")
    private Integer categoryId;

    @NotEmpty(message = "title must be not empty")
    private String title;

    @NotEmpty(message = "content must be not empty")
    private String content;

    @NotNull(message = "user id must be not empty")
    private Integer userId;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate publishDate;
}
