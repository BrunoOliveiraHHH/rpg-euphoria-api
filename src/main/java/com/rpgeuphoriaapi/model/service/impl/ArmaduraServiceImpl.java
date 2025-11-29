package com.rpgeuphoriaapi.model.service.impl;

    import lombok.RequiredArgsConstructor;
    import lombok.extern.slf4j.Slf4j;
    import com.rpgeuphoriaapi.model.service.ArmaduraService;
    import com.rpgeuphoriaapi.model.entity.Armadura;
    import com.rpgeuphoriaapi.model.domain.dto.ArmaduraDTO;
    import com.rpgeuphoriaapi.model.domain.filter.ArmaduraFilter;
    import com.rpgeuphoriaapi.model.repository.ArmaduraRepository;
    import com.rpgeuphoriaapi.model.repository.specification.ArmaduraSpecification;
    import com.rpgeuphoriaapi.model.mapper.ArmaduraMapper;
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
    public class ArmaduraServiceImpl implements ArmaduraService {

        private final ArmaduraRepository armaduraRepository;
        private final ArmaduraMapper armaduraMapper;

        @Override
        @Transactional
        public ArmaduraDTO create(ArmaduraDTO request) {
            log.info("Criando novo Armadura");
            validateBusinessRules(request);
            Armadura entity = armaduraMapper.toEntity(request);
            Armadura savedEntity = armaduraRepository.save(entity);
            return armaduraMapper.toDTO(savedEntity);
        }

        @Override
        @Transactional
        public ArmaduraDTO update(Long id, ArmaduraDTO request) {
            log.info("Atualizando Armadura com ID: {}", id);
            Armadura existingEntity = armaduraRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Armadura não encontrado com ID: " + id));

            validateBusinessRules(request);

            Armadura entity = armaduraMapper.toEntity(request);
            armaduraMapper.updateEntity(entity, existingEntity);

            Armadura updatedEntity = armaduraRepository.save(existingEntity);
            return armaduraMapper.toDTO(updatedEntity);
        }

        @Override
        @Transactional(readOnly = true)
        public Optional<ArmaduraDTO> findById(Long id) {
            log.debug("Buscando Armadura por ID: {}", id);
            return armaduraRepository.findById(id).map(armaduraMapper::toDTO);
        }

        @Override
        @Transactional(readOnly = true)
        public List<ArmaduraDTO> findAll() {
            log.debug("Buscando todos os Armadura");
            return armaduraRepository.findAll().stream()
                .map(armaduraMapper::toDTO)
                .collect(Collectors.toList());
        }

        @Override
        @Transactional(readOnly = true)
        public Page<ArmaduraDTO> search(ArmaduraFilter filters, Pageable pageable) {
            log.debug("Buscando Armadura com filtros");
            Specification<Armadura> spec = ArmaduraSpecification.withFilters(filters);
            return armaduraRepository.findAll(spec, pageable).map(armaduraMapper::toDTO);
        }

        @Override
        @Transactional
        public void delete(Long id) {
            log.info("Deletando Armadura com ID: {}", id);

            if (!armaduraRepository.existsById(id)) {
                throw new RuntimeException("Armadura não encontrado com ID: " + id);
            }

            armaduraRepository.deleteById(id);
        }

        private void validateBusinessRules(ArmaduraDTO request) {
            // Implementar validações de negócio específicas
        }
    }
    