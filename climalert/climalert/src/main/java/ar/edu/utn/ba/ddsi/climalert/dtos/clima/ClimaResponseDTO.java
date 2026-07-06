package ar.edu.utn.ba.ddsi.climalert.dtos.clima;

public record ClimaResponseDTO(
    LocacionEvento location,
    CurrentEvento current
) {
}
