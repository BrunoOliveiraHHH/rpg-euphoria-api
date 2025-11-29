package com.rpgeuphoriaapi.model.service.impl;

    import lombok.RequiredArgsConstructor;
    import lombok.extern.slf4j.Slf4j;
    import com.rpgeuphoriaapi.model.service.EscolaMagiaService;
    import com.rpgeuphoriaapi.model.entity.EscolaMagia;
    import com.rpgeuphoriaapi.model.domain.dto.EscolaMagiaDTO;
    import com.rpgeuphoriaapi.model.domain.filter.EscolaMagiaFilter;
    import com.rpgeuphoriaapi.model.repository.EscolaMagiaRepository;
    import com.rpgeuphoriaapi.model.repository.specification.EscolaMagiaSpecification;
    import com.rpgeuphoriaapi.model.mapper.EscolaMagiaMapper;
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
    public class EscolaMagiaServiceImpl implements EscolaMagiaService {

        private final EscolaMagiaRepository escolaMagiaRepository;
        private final EscolaMagiaMapper escolaMagiaMapper;

        @Override
        @Transactional
        public EscolaMagiaDTO create(EscolaMagiaDTO request) {
            log.info("Criando novo EscolaMagia");
            validateBusinessRules(request);
            EscolaMagia entity = escolaMagiaMapper.toEntity(request);
            EscolaMagia savedEntity = escolaMagiaRepository.save(entity);
            return escolaMagiaMapper.toDTO(savedEntity);
        }

        @Override
        @Transactional
        public EscolaMagiaDTO update(Long id, EscolaMagiaDTO request) {
            log.info("Atualizando EscolaMagia com ID: {}", id);
            EscolaMagia existingEntity = escolaMagiaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("EscolaMagia não encontrado com ID: " + id));

            validateBusinessRules(request);

            EscolaMagia entity = escolaMagiaMapper.toEntity(request);
            escolaMagiaMapper.updateEntity(entity, existingEntity);

            EscolaMagia updatedEntity = escolaMagiaRepository.save(existingEntity);
            return escolaMagiaMapper.toDTO(updatedEntity);
        }

        @Override
        @Transactional(readOnly = true)
        public Optional<EscolaMagiaDTO> findById(Long id) {
            log.debug("Buscando EscolaMagia por ID: {}", id);
            return escolaMagiaRepository.findById(id).map(escolaMagiaMapper::toDTO);
        }

        @Override
        @Transactional(readOnly = true)
        public List<EscolaMagiaDTO> findAll() {
            log.debug("Buscando todos os EscolaMagia");
            return escolaMagiaRepository.findAll().stream()
                .map(escolaMagiaMapper::toDTO)
                .collect(Collectors.toList());
        }

        @Override
        @Transactional(readOnly = true)
        public Page<EscolaMagiaDTO> search(EscolaMagiaFilter filters, Pageable pageable) {
            log.debug("Buscando EscolaMagia com filtros");
            Specification<EscolaMagia> spec = EscolaMagiaSpecification.withFilters(filters);
            return escolaMagiaRepository.findAll(spec, pageable).map(escolaMagiaMapper::toDTO);
        }

        @Override
        @Transactional
        public void delete(Long id) {
            log.info("Deletando EscolaMagia com ID: {}", id);

            if (!escolaMagiaRepository.existsById(id)) {
                throw new RuntimeException("EscolaMagia não encontrado com ID: " + id);
            }

            escolaMagiaRepository.deleteById(id);
        }

        private void validateBusinessRules(EscolaMagiaDTO request) {
            // Implementar validações de negócio específicas
        }
    }
    