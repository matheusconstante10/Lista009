package com.example.demo_lista009.controller;

import com.example.demo_lista009.dto.CarroRequest;
import com.example.demo_lista009.dto.CarroResponse;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClient;

import java.util.*;


public class FipeController {

    private final RestClient restClient = RestClient.create();
    private final String BASE_URL = "https://parallelum.com.br/fipe/api/v1/carros";


    public CarroResponse consultarFipe(@RequestBody CarroRequest request) {
        List<Map<String, String>> marcas = restClient.get().uri(BASE_URL+ "/marcas").retrieve().body(List.class);
        Map<String, String> marcaEncontrada = marcas.stream().filter(m -> m.get("nome").equalsIgnoreCase(request.getMarca())).findFirst().orElseThrow(() -> new RuntimeException("Marca não encontrada."));

        String codigoMarca = marcaEncontrada.get("codigo");
        Map<String, Object> modelosResponse = restClient.get().uri(BASE_URL + "/marcas/" + codigoMarca + "/modelos").retrieve().body(Map.class);
        List<Map<String, String>> modelos = (List<Map<String, String>>) modelosResponse.get("modelos");

        Map<String, String> modeloEncontrado = modelos.stream().filter(m -> m.get("nome").equalsIgnoreCase(request.getModelo())).findFirst().orElseThrow(() -> new RuntimeException("Modelo não encontrado."));


        String codigoModelo = modeloEncontrado.get("codigo");
        List<Map<String, String>> anos = restClient.get().uri(BASE_URL + "/marcas/" + codigoMarca + "/modelos/" + codigoModelo + "/anos").retrieve().body(List.class);
        Map<String, String> anoEncontrado = anos.stream().filter(a -> a.get("nome").startsWith(String.valueof(request.getAno()))).findFirst().orElseThrow(() -> new RuntimeException("Ano não encontrado."));


        String codigoAno = anoEncontrado.get("codigo");
        Map<String, Object> fipeResponse = restClient.get().uri(BASE_URL + "/marcas/" + codigoMarca + "/modelos/" + codigoModelo + "/anos/" + codigoAno).retrieve().body(Map.class);

        String valor = (String) fipeResponse.get("Valor");
        String mes = (String) fipeResponse.get("MesReferencia");

        return new CarroResponse(valor, mes);
    }
}
