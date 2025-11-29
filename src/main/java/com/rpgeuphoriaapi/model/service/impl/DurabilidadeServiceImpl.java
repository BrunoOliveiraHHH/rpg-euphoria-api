package com.rpgeuphoriaapi.model.service.impl;

    import lombok.RequiredArgsConstructor;
    import lombok.extern.slf4j.Slf4j;
    import com.rpgeuphoriaapi.model.service.DurabilidadeService;
    import com.rpgeuphoriaapi.model.entity.Durabilidade;
    import com.rpgeuphoriaapi.model.domain.dto.DurabilidadeDTO;
    import com.rpgeuphoriaapi.model.domain.filter.DurabilidadeFilter;
    import com.rpgeuphoriaapi.model.repository.DurabilidadeRepository;
    import com.rpgeuphoriaapi.model.repository.specification.DurabilidadeSpecification;
    import com.rpgeuphoriaapi.model.mapper.DurabilidadeMapper;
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
    public class DurabilidadeServiceImpl implements DurabilidadeService {

        private final DurabilidadeRepository durabilidadeRepository;
        private final DurabilidadeMapper durabilidadeMapper;

        @Override
        @Transactional
        public DurabilidadeDTO create(DurabilidadeDTO request) {
            log.info("Criando novo Durabilidade");
            validateBusinessRules(request);
            Durabilidade entity = durabilidadeMapper.toEntity(request);
            Durabilidade savedEntity = durabilidadeRepository.save(entity);
            return durabilidadeMapper.toDTO(savedEntity);
        }

        @Override
        @Transactional
        public DurabilidadeDTO update(Long id, DurabilidadeDTO request) {
            log.info("Atualizando Durabilidade com ID: {}", id);
            Durabilidade existingEntity = durabilidadeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Durabilidade não encontrado com ID: " + id));

            validateBusinessRules(request);

            Durabilidade entity = durabilidadeMapper.toEntity(request);
            durabilidadeMapper.updateEntity(entity, existingEntity);

            Durabilidade updatedEntity = durabilidadeRepository.save(existingEntity);
            return durabilidadeMapper.toDTO(updatedEntity);
        }

        @Override
        @Transactional(readOnly = true)
        public Optional<DurabilidadeDTO> findById(Long id) {
            log.debug("Buscando Durabilidade por ID: {}", id);
            return durabilidadeRepository.findById(id).map(durabilidadeMapper::toDTO);
        }

        @Override
        @Transactional(readOnly = true)
        public List<DurabilidadeDTO> findAll() {
            log.debug("Buscando todos os Durabilidade");
            return durabilidadeRepository.findAll().stream()
                .map(durabilidadeMapper::toDTO)
                .collect(Collectors.toList());
        }

        @Override
        @Transactional(readOnly = true)
        public Page<DurabilidadeDTO> search(DurabilidadeFilter filters, Pageable pageable) {
            log.debug("Buscando Durabilidade com filtros");
            Specification<Durabilidade> spec = DurabilidadeSpecification.withFilters(filters);
            return durabilidadeRepository.findAll(spec, pageable).map(durabilidadeMapper::toDTO);
        }

        @Override
        @Transactional
        public void delete(Long id) {
            log.info("Deletando Durabilidade com ID: {}", id);

            if (!durabilidadeRepository.existsById(id)) {
                throw new RuntimeException("Durabilidade não encontrado com ID: " + id);
            }

            durabilidadeRepository.deleteById(id);
        }

        private void validateBusinessRules(DurabilidadeDTO request) {
            // Implementar validações de negócio específicas
        }
    }
    