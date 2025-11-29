package com.rpgeuphoriaapi.model.service.impl;

    import lombok.RequiredArgsConstructor;
    import lombok.extern.slf4j.Slf4j;
    import com.rpgeuphoriaapi.model.service.NdMonstroService;
    import com.rpgeuphoriaapi.model.entity.NdMonstro;
    import com.rpgeuphoriaapi.model.domain.dto.NdMonstroDTO;
    import com.rpgeuphoriaapi.model.domain.filter.NdMonstroFilter;
    import com.rpgeuphoriaapi.model.repository.NdMonstroRepository;
    import com.rpgeuphoriaapi.model.repository.specification.NdMonstroSpecification;
    import com.rpgeuphoriaapi.model.mapper.NdMonstroMapper;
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
    public class NdMonstroServiceImpl implements NdMonstroService {

        private final NdMonstroRepository ndMonstroRepository;
        private final NdMonstroMapper ndMonstroMapper;

        @Override
        @Transactional
        public NdMonstroDTO create(NdMonstroDTO request) {
            log.info("Criando novo NdMonstro");
            validateBusinessRules(request);
            NdMonstro entity = ndMonstroMapper.toEntity(request);
            NdMonstro savedEntity = ndMonstroRepository.save(entity);
            return ndMonstroMapper.toDTO(savedEntity);
        }

        @Override
        @Transactional
        public NdMonstroDTO update(Long id, NdMonstroDTO request) {
            log.info("Atualizando NdMonstro com ID: {}", id);
            NdMonstro existingEntity = ndMonstroRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("NdMonstro não encontrado com ID: " + id));

            validateBusinessRules(request);

            NdMonstro entity = ndMonstroMapper.toEntity(request);
            ndMonstroMapper.updateEntity(entity, existingEntity);

            NdMonstro updatedEntity = ndMonstroRepository.save(existingEntity);
            return ndMonstroMapper.toDTO(updatedEntity);
        }

        @Override
        @Transactional(readOnly = true)
        public Optional<NdMonstroDTO> findById(Long id) {
            log.debug("Buscando NdMonstro por ID: {}", id);
            return ndMonstroRepository.findById(id).map(ndMonstroMapper::toDTO);
        }

        @Override
        @Transactional(readOnly = true)
        public List<NdMonstroDTO> findAll() {
            log.debug("Buscando todos os NdMonstro");
            return ndMonstroRepository.findAll().stream()
                .map(ndMonstroMapper::toDTO)
                .collect(Collectors.toList());
        }

        @Override
        @Transactional(readOnly = true)
        public Page<NdMonstroDTO> search(NdMonstroFilter filters, Pageable pageable) {
            log.debug("Buscando NdMonstro com filtros");
            Specification<NdMonstro> spec = NdMonstroSpecification.withFilters(filters);
            return ndMonstroRepository.findAll(spec, pageable).map(ndMonstroMapper::toDTO);
        }

        @Override
        @Transactional
        public void delete(Long id) {
            log.info("Deletando NdMonstro com ID: {}", id);

            if (!ndMonstroRepository.existsById(id)) {
                throw new RuntimeException("NdMonstro não encontrado com ID: " + id);
            }

            ndMonstroRepository.deleteById(id);
        }

        private void validateBusinessRules(NdMonstroDTO request) {
            // Implementar validações de negócio específicas
        }
    }
    