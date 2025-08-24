package org.example.dto;
import lombok.*;
import org.example.entities.TaskStatus;

import java.time.LocalDate;

@Getter
@Setter
@Data
@AllArgsConstructor
@NoArgsConstructor
public class TaskDto {

        private long id;
        private String title;
        private String description;
        private TaskStatus status;
        private LocalDate dueDate;
}



