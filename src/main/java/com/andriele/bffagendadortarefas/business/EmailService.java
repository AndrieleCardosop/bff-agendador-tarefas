package com.andriele.bffagendadortarefas.business;


import com.andriele.bffagendadortarefas.business.dto.in.TarefasDTORequest;
import com.andriele.bffagendadortarefas.business.dto.out.TarefasDTOResponse;
import com.andriele.bffagendadortarefas.business.enums.StatusNotificacaoEnum;
import com.andriele.bffagendadortarefas.infrastructure.client.EmailClient;
import com.andriele.bffagendadortarefas.infrastructure.client.TarefasClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor

public class EmailService {
    private final EmailClient emailClient;

    public void enviaEmail (TarefasDTOResponse dto){
        emailClient.enviarEmail(dto);
    }


}


