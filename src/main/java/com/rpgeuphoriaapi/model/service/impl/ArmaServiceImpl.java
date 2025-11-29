package com.rpgeuphoriaapi.model.service.impl;

    import lombok.RequiredArgsConstructor;
    import lombok.extern.slf4j.Slf4j;
    import com.rpgeuphoriaapi.model.service.ArmaService;
    import com.rpgeuphoriaapi.model.entity.Arma;
    import com.rpgeuphoriaapi.model.domain.dto.ArmaDTO;
    import com.rpgeuphoriaapi.model.domain.filter.ArmaFilter;
    import com.rpgeuphoriaapi.model.repository.ArmaRepository;
    import com.rpgeuphoriaapi.model.repository.specification.ArmaSpecification;
    import com.rpgeuphoriaapi.model.mapper.ArmaMapper;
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
    public class ArmaServiceImpl implements ArmaService {

        private final ArmaRepository armaRepository;
        private final ArmaMapper armaMapper;

        @Override
        @Transactional
        public ArmaDTO create(ArmaDTO request) {
            log.info("Criando novo Arma");
            validateBusinessRules(request);
            Arma entity = armaMapper.toEntity(request);
            Arma savedEntity = armaRepository.save(entity);
            return armaMapper.toDTO(savedEntity);
        }

        @Override
        @Transactional
        public ArmaDTO update(Long id, ArmaDTO request) {
            log.info("Atualizando Arma com ID: {}", id);
            Arma existingEntity = armaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Arma não encontrado com ID: " + id));

            validateBusinessRules(request);

            Arma entity = armaMapper.toEntity(request);
            armaMapper.updateEntity(entity, existingEntity);

            Arma updatedEntity = armaRepository.save(existingEntity);
            return armaMapper.toDTO(updatedEntity);
        }

        @Override
        @Transactional(readOnly = true)
        public Optional<ArmaDTO> findById(Long id) {
            log.debug("Buscando Arma por ID: {}", id);
            return armaRepository.findById(id).map(armaMapper::toDTO);
        }

        @Override
        @Transactional(readOnly = true)
        public List<ArmaDTO> findAll() {
            log.debug("Buscando todos os Arma");
            return armaRepository.findAll().stream()
                .map(armaMapper::toDTO)
                .collect(Collectors.toList());
        }

        @Override
        @Transactional(readOnly = true)
        public Page<ArmaDTO> search(ArmaFilter filters, Pageable pageable) {
            log.debug("Buscando Arma com filtros");
            Specification<Arma> spec = ArmaSpecification.withFilters(filters);
            return armaRepository.findAll(spec, pageable).map(armaMapper::toDTO);
        }

        @Override
        @Transactional
        public void delete(Long id) {
            log.info("Deletando Arma com ID: {}", id);

            if (!armaRepository.existsById(id)) {
                throw new RuntimeException("Arma não encontrado com ID: " + id);
            }

            armaRepository.deleteById(id);
        }

        private void validateBusinessRules(ArmaDTO request) {
            // Implementar validações de negócio específicas
        }
    }
    