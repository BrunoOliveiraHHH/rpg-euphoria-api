package com.rpgeuphoriaapi.model.service.impl;

    import lombok.RequiredArgsConstructor;
    import lombok.extern.slf4j.Slf4j;
    import com.rpgeuphoriaapi.model.service.TipoArmaduraService;
    import com.rpgeuphoriaapi.model.entity.TipoArmadura;
    import com.rpgeuphoriaapi.model.domain.dto.TipoArmaduraDTO;
    import com.rpgeuphoriaapi.model.domain.filter.TipoArmaduraFilter;
    import com.rpgeuphoriaapi.model.repository.TipoArmaduraRepository;
    import com.rpgeuphoriaapi.model.repository.specification.TipoArmaduraSpecification;
    import com.rpgeuphoriaapi.model.mapper.TipoArmaduraMapper;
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
    public class TipoArmaduraServiceImpl implements TipoArmaduraService {

        private final TipoArmaduraRepository tipoArmaduraRepository;
        private final TipoArmaduraMapper tipoArmaduraMapper;

        @Override
        @Transactional
        public TipoArmaduraDTO create(TipoArmaduraDTO request) {
            log.info("Criando novo TipoArmadura");
            validateBusinessRules(request);
            TipoArmadura entity = tipoArmaduraMapper.toEntity(request);
            TipoArmadura savedEntity = tipoArmaduraRepository.save(entity);
            return tipoArmaduraMapper.toDTO(savedEntity);
        }

        @Override
        @Transactional
        public TipoArmaduraDTO update(Long id, TipoArmaduraDTO request) {
            log.info("Atualizando TipoArmadura com ID: {}", id);
            TipoArmadura existingEntity = tipoArmaduraRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("TipoArmadura não encontrado com ID: " + id));

            validateBusinessRules(request);

            TipoArmadura entity = tipoArmaduraMapper.toEntity(request);
            tipoArmaduraMapper.updateEntity(entity, existingEntity);

            TipoArmadura updatedEntity = tipoArmaduraRepository.save(existingEntity);
            return tipoArmaduraMapper.toDTO(updatedEntity);
        }

        @Override
        @Transactional(readOnly = true)
        public Optional<TipoArmaduraDTO> findById(Long id) {
            log.debug("Buscando TipoArmadura por ID: {}", id);
            return tipoArmaduraRepository.findById(id).map(tipoArmaduraMapper::toDTO);
        }

        @Override
        @Transactional(readOnly = true)
        public List<TipoArmaduraDTO> findAll() {
            log.debug("Buscando todos os TipoArmadura");
            return tipoArmaduraRepository.findAll().stream()
                .map(tipoArmaduraMapper::toDTO)
                .collect(Collectors.toList());
        }

        @Override
        @Transactional(readOnly = true)
        public Page<TipoArmaduraDTO> search(TipoArmaduraFilter filters, Pageable pageable) {
            log.debug("Buscando TipoArmadura com filtros");
            Specification<TipoArmadura> spec = TipoArmaduraSpecification.withFilters(filters);
            return tipoArmaduraRepository.findAll(spec, pageable).map(tipoArmaduraMapper::toDTO);
        }

        @Override
        @Transactional
        public void delete(Long id) {
            log.info("Deletando TipoArmadura com ID: {}", id);

            if (!tipoArmaduraRepository.existsById(id)) {
                throw new RuntimeException("TipoArmadura não encontrado com ID: " + id);
            }

            tipoArmaduraRepository.deleteById(id);
        }

        private void validateBusinessRules(TipoArmaduraDTO request) {
            // Implementar validações de negócio específicas
        }
    }
    