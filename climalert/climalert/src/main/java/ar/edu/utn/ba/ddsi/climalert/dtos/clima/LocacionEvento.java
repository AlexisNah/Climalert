package ar.edu.utn.ba.ddsi.climalert.dtos.clima;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDateTime;

public record LocacionEvento(
        String name,
        @JsonFormat(pattern = "yyyy-MM-dd HH:mm")
        LocalDateTime localtime
) {
}
