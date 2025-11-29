package com.rpgeuphoriaapi.model.service.impl;

    import lombok.RequiredArgsConstructor;
    import lombok.extern.slf4j.Slf4j;
    import com.rpgeuphoriaapi.model.service.ParametroService;
    import com.rpgeuphoriaapi.model.entity.Parametro;
    import com.rpgeuphoriaapi.model.domain.dto.ParametroDTO;
    import com.rpgeuphoriaapi.model.domain.filter.ParametroFilter;
    import com.rpgeuphoriaapi.model.repository.ParametroRepository;
    import com.rpgeuphoriaapi.model.repository.specification.ParametroSpecification;
    import com.rpgeuphoriaapi.model.mapper.ParametroMapper;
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
    public class ParametroServiceImpl implements ParametroService {

        private final ParametroRepository parametroRepository;
        private final ParametroMapper parametroMapper;

        @Override
        @Transactional
        public ParametroDTO create(ParametroDTO request) {
            log.info("Criando novo Parametro");
            validateBusinessRules(request);
            Parametro entity = parametroMapper.toEntity(request);
            Parametro savedEntity = parametroRepository.save(entity);
            return parametroMapper.toDTO(savedEntity);
        }

        @Override
        @Transactional
        public ParametroDTO update(Long id, ParametroDTO request) {
            log.info("Atualizando Parametro com ID: {}", id);
            Parametro existingEntity = parametroRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Parametro não encontrado com ID: " + id));

            validateBusinessRules(request);

            Parametro entity = parametroMapper.toEntity(request);
            parametroMapper.updateEntity(entity, existingEntity);

            Parametro updatedEntity = parametroRepository.save(existingEntity);
            return parametroMapper.toDTO(updatedEntity);
        }

        @Override
        @Transactional(readOnly = true)
        public Optional<ParametroDTO> findById(Long id) {
            log.debug("Buscando Parametro por ID: {}", id);
            return parametroRepository.findById(id).map(parametroMapper::toDTO);
        }

        @Override
        @Transactional(readOnly = true)
        public List<ParametroDTO> findAll() {
            log.debug("Buscando todos os Parametro");
            return parametroRepository.findAll().stream()
                .map(parametroMapper::toDTO)
                .collect(Collectors.toList());
        }

        @Override
        @Transactional(readOnly = true)
        public Page<ParametroDTO> search(ParametroFilter filters, Pageable pageable) {
            log.debug("Buscando Parametro com filtros");
            Specification<Parametro> spec = ParametroSpecification.withFilters(filters);
            return parametroRepository.findAll(spec, pageable).map(parametroMapper::toDTO);
        }

        @Override
        @Transactional
        public void delete(Long id) {
            log.info("Deletando Parametro com ID: {}", id);

            if (!parametroRepository.existsById(id)) {
                throw new RuntimeException("Parametro não encontrado com ID: " + id);
            }

            parametroRepository.deleteById(id);
        }

        private void validateBusinessRules(ParametroDTO request) {
            // Implementar validações de negócio específicas
        }
    }
    