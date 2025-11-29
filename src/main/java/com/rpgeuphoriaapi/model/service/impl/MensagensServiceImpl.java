package com.rpgeuphoriaapi.model.service.impl;

    import lombok.RequiredArgsConstructor;
    import lombok.extern.slf4j.Slf4j;
    import com.rpgeuphoriaapi.model.service.MensagensService;
    import com.rpgeuphoriaapi.model.entity.Mensagens;
    import com.rpgeuphoriaapi.model.domain.dto.MensagensDTO;
    import com.rpgeuphoriaapi.model.domain.filter.MensagensFilter;
    import com.rpgeuphoriaapi.model.repository.MensagensRepository;
    import com.rpgeuphoriaapi.model.repository.specification.MensagensSpecification;
    import com.rpgeuphoriaapi.model.mapper.MensagensMapper;
    import org.springframework.data.domain.Page;
    import org.springframework.data.domain.Pageable;
    import org.springframework.data.jpa.domain.Specification;
    import org.springframework.stereotype.Service;
    import org.springframework.transaction.annotation.Transactional;

    import java.util.List;
    import java.util.Optional;
    import java.util.stream.Collectors;

    @Slf4j
    @Service
    @RequiredArgsConstructor
    public class MensagensServiceImpl implements MensagensService {

        private final MensagensRepository mensagensRepository;
        private final MensagensMapper mensagensMapper;

        @Override
        @Transactional
        public MensagensDTO create(MensagensDTO request) {
            log.info("Criando novo Mensagens");
            validateBusinessRules(request);
            Mensagens entity = mensagensMapper.toEntity(request);
            Mensagens savedEntity = mensagensRepository.save(entity);
            return mensagensMapper.toDTO(savedEntity);
        }

        @Override
        @Transactional
        public MensagensDTO update(Long id, MensagensDTO request) {
            log.info("Atualizando Mensagens com ID: {}", id);
            Mensagens existingEntity = mensagensRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Mensagens não encontrado com ID: " + id));

            validateBusinessRules(request);

            Mensagens entity = mensagensMapper.toEntity(request);
            mensagensMapper.updateEntity(entity, existingEntity);

            Mensagens updatedEntity = mensagensRepository.save(existingEntity);
            return mensagensMapper.toDTO(updatedEntity);
        }

        @Override
        @Transactional(readOnly = true)
        public Optional<MensagensDTO> findById(Long id) {
            log.debug("Buscando Mensagens por ID: {}", id);
            return mensagensRepository.findById(id).map(mensagensMapper::toDTO);
        }

        @Override
        @Transactional(readOnly = true)
        public List<MensagensDTO> findAll() {
            log.debug("Buscando todos os Mensagens");
            return mensagensRepository.findAll().stream()
                .map(mensagensMapper::toDTO)
                .collect(Collectors.toList());
        }

        @Override
        @Transactional(readOnly = true)
        public Page<MensagensDTO> search(MensagensFilter filters, Pageable pageable) {
            log.debug("Buscando Mensagens com filtros");
            Specification<Mensagens> spec = MensagensSpecification.withFilters(filters);
            return mensagensRepository.findAll(spec, pageable).map(mensagensMapper::toDTO);
        }

        @Override
        @Transactional
        public void delete(Long id) {
            log.info("Deletando Mensagens com ID: {}", id);

            if (!mensagensRepository.existsById(id)) {
                throw new RuntimeException("Mensagens não encontrado com ID: " + id);
            }

            mensagensRepository.deleteById(id);
        }

        private void validateBusinessRules(MensagensDTO request) {
            // Implementar validações de negócio específicas
        }
    }
    