package com.rpgeuphoriaapi.model.service.impl;

    import lombok.RequiredArgsConstructor;
    import lombok.extern.slf4j.Slf4j;
    import com.rpgeuphoriaapi.model.service.MagiaService;
    import com.rpgeuphoriaapi.model.entity.Magia;
    import com.rpgeuphoriaapi.model.domain.dto.MagiaDTO;
    import com.rpgeuphoriaapi.model.domain.filter.MagiaFilter;
    import com.rpgeuphoriaapi.model.repository.MagiaRepository;
    import com.rpgeuphoriaapi.model.repository.specification.MagiaSpecification;
    import com.rpgeuphoriaapi.model.mapper.MagiaMapper;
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
    public class MagiaServiceImpl implements MagiaService {

        private final MagiaRepository magiaRepository;
        private final MagiaMapper magiaMapper;

        @Override
        @Transactional
        public MagiaDTO create(MagiaDTO request) {
            log.info("Criando novo Magia");
            validateBusinessRules(request);
            Magia entity = magiaMapper.toEntity(request);
            Magia savedEntity = magiaRepository.save(entity);
            return magiaMapper.toDTO(savedEntity);
        }

        @Override
        @Transactional
        public MagiaDTO update(Long id, MagiaDTO request) {
            log.info("Atualizando Magia com ID: {}", id);
            Magia existingEntity = magiaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Magia não encontrado com ID: " + id));

            validateBusinessRules(request);

            Magia entity = magiaMapper.toEntity(request);
            magiaMapper.updateEntity(entity, existingEntity);

            Magia updatedEntity = magiaRepository.save(existingEntity);
            return magiaMapper.toDTO(updatedEntity);
        }

        @Override
        @Transactional(readOnly = true)
        public Optional<MagiaDTO> findById(Long id) {
            log.debug("Buscando Magia por ID: {}", id);
            return magiaRepository.findById(id).map(magiaMapper::toDTO);
        }

        @Override
        @Transactional(readOnly = true)
        public List<MagiaDTO> findAll() {
            log.debug("Buscando todos os Magia");
            return magiaRepository.findAll().stream()
                .map(magiaMapper::toDTO)
                .collect(Collectors.toList());
        }

        @Override
        @Transactional(readOnly = true)
        public Page<MagiaDTO> search(MagiaFilter filters, Pageable pageable) {
            log.debug("Buscando Magia com filtros");
            Specification<Magia> spec = MagiaSpecification.withFilters(filters);
            return magiaRepository.findAll(spec, pageable).map(magiaMapper::toDTO);
        }

        @Override
        @Transactional
        public void delete(Long id) {
            log.info("Deletando Magia com ID: {}", id);

            if (!magiaRepository.existsById(id)) {
                throw new RuntimeException("Magia não encontrado com ID: " + id);
            }

            magiaRepository.deleteById(id);
        }

        private void validateBusinessRules(MagiaDTO request) {
            // Implementar validações de negócio específicas
        }
    }
    