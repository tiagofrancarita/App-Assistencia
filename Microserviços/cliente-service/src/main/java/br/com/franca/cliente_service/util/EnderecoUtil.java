package br.com.franca.cliente_service.util;

import br.com.franca.cliente_service.application.dto.ApiCepResponseDTO;
import br.com.franca.cliente_service.application.dto.ViaCepResponseDTO;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EnderecoUtil {

    private String logradouro;
    private String bairro;
    private String cidade;
    private String estado;

    public static EnderecoUtil fromViaCep(ViaCepResponseDTO resp) {
        return new EnderecoUtil(resp.getLogradouro(), resp.getBairro(), resp.getLocalidade(), resp.getUf());
    }

    public static EnderecoUtil fromApiCep(ApiCepResponseDTO resp) {
        return new EnderecoUtil(resp.getAddress(), resp.getDistrict(), resp.getCity(), resp.getState());
    }
}