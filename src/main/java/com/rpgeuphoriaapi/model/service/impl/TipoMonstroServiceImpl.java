package com.rpgeuphoriaapi.model.service.impl;

    import lombok.RequiredArgsConstructor;
    import lombok.extern.slf4j.Slf4j;
    import com.rpgeuphoriaapi.model.service.TipoMonstroService;
    import com.rpgeuphoriaapi.model.entity.TipoMonstro;
    import com.rpgeuphoriaapi.model.domain.dto.TipoMonstroDTO;
    import com.rpgeuphoriaapi.model.domain.filter.TipoMonstroFilter;
    import com.rpgeuphoriaapi.model.repository.TipoMonstroRepository;
    import com.rpgeuphoriaapi.model.repository.specification.TipoMonstroSpecification;
    import com.rpgeuphoriaapi.model.mapper.TipoMonstroMapper;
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
    public class TipoMonstroServiceImpl implements TipoMonstroService {

        private final TipoMonstroRepository tipoMonstroRepository;
        private final TipoMonstroMapper tipoMonstroMapper;

        @Override
        @Transactional
        public TipoMonstroDTO create(TipoMonstroDTO request) {
            log.info("Criando novo TipoMonstro");
            validateBusinessRules(request);
            TipoMonstro entity = tipoMonstroMapper.toEntity(request);
            TipoMonstro savedEntity = tipoMonstroRepository.save(entity);
            return tipoMonstroMapper.toDTO(savedEntity);
        }

        @Override
        @Transactional
        public TipoMonstroDTO update(Long id, TipoMonstroDTO request) {
            log.info("Atualizando TipoMonstro com ID: {}", id);
            TipoMonstro existingEntity = tipoMonstroRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("TipoMonstro não encontrado com ID: " + id));

            validateBusinessRules(request);

            TipoMonstro entity = tipoMonstroMapper.toEntity(request);
            tipoMonstroMapper.updateEntity(entity, existingEntity);

            TipoMonstro updatedEntity = tipoMonstroRepository.save(existingEntity);
            return tipoMonstroMapper.toDTO(updatedEntity);
        }

        @Override
        @Transactional(readOnly = true)
        public Optional<TipoMonstroDTO> findById(Long id) {
            log.debug("Buscando TipoMonstro por ID: {}", id);
            return tipoMonstroRepository.findById(id).map(tipoMonstroMapper::toDTO);
        }

        @Override
        @Transactional(readOnly = true)
        public List<TipoMonstroDTO> findAll() {
            log.debug("Buscando todos os TipoMonstro");
            return tipoMonstroRepository.findAll().stream()
                .map(tipoMonstroMapper::toDTO)
                .collect(Collectors.toList());
        }

        @Override
        @Transactional(readOnly = true)
        public Page<TipoMonstroDTO> search(TipoMonstroFilter filters, Pageable pageable) {
            log.debug("Buscando TipoMonstro com filtros");
            Specification<TipoMonstro> spec = TipoMonstroSpecification.withFilters(filters);
            return tipoMonstroRepository.findAll(spec, pageable).map(tipoMonstroMapper::toDTO);
        }

        @Override
        @Transactional
        public void delete(Long id) {
            log.info("Deletando TipoMonstro com ID: {}", id);

            if (!tipoMonstroRepository.existsById(id)) {
                throw new RuntimeException("TipoMonstro não encontrado com ID: " + id);
            }

            tipoMonstroRepository.deleteById(id);
        }

        private void validateBusinessRules(TipoMonstroDTO request) {
            // Implementar validações de negócio específicas
        }
    }
    