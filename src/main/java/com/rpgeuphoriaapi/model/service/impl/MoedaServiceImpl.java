package com.rpgeuphoriaapi.model.service.impl;

    import lombok.RequiredArgsConstructor;
    import lombok.extern.slf4j.Slf4j;
    import com.rpgeuphoriaapi.model.service.MoedaService;
    import com.rpgeuphoriaapi.model.entity.Moeda;
    import com.rpgeuphoriaapi.model.domain.dto.MoedaDTO;
    import com.rpgeuphoriaapi.model.domain.filter.MoedaFilter;
    import com.rpgeuphoriaapi.model.repository.MoedaRepository;
    import com.rpgeuphoriaapi.model.repository.specification.MoedaSpecification;
    import com.rpgeuphoriaapi.model.mapper.MoedaMapper;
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
    public class MoedaServiceImpl implements MoedaService {

        private final MoedaRepository moedaRepository;
        private final MoedaMapper moedaMapper;

        @Override
        @Transactional
        public MoedaDTO create(MoedaDTO request) {
            log.info("Criando novo Moeda");
            validateBusinessRules(request);
            Moeda entity = moedaMapper.toEntity(request);
            Moeda savedEntity = moedaRepository.save(entity);
            return moedaMapper.toDTO(savedEntity);
        }

        @Override
        @Transactional
        public MoedaDTO update(Long id, MoedaDTO request) {
            log.info("Atualizando Moeda com ID: {}", id);
            Moeda existingEntity = moedaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Moeda não encontrado com ID: " + id));

            validateBusinessRules(request);

            Moeda entity = moedaMapper.toEntity(request);
            moedaMapper.updateEntity(entity, existingEntity);

            Moeda updatedEntity = moedaRepository.save(existingEntity);
            return moedaMapper.toDTO(updatedEntity);
        }

        @Override
        @Transactional(readOnly = true)
        public Optional<MoedaDTO> findById(Long id) {
            log.debug("Buscando Moeda por ID: {}", id);
            return moedaRepository.findById(id).map(moedaMapper::toDTO);
        }

        @Override
        @Transactional(readOnly = true)
        public List<MoedaDTO> findAll() {
            log.debug("Buscando todos os Moeda");
            return moedaRepository.findAll().stream()
                .map(moedaMapper::toDTO)
                .collect(Collectors.toList());
        }

        @Override
        @Transactional(readOnly = true)
        public Page<MoedaDTO> search(MoedaFilter filters, Pageable pageable) {
            log.debug("Buscando Moeda com filtros");
            Specification<Moeda> spec = MoedaSpecification.withFilters(filters);
            return moedaRepository.findAll(spec, pageable).map(moedaMapper::toDTO);
        }

        @Override
        @Transactional
        public void delete(Long id) {
            log.info("Deletando Moeda com ID: {}", id);

            if (!moedaRepository.existsById(id)) {
                throw new RuntimeException("Moeda não encontrado com ID: " + id);
            }

            moedaRepository.deleteById(id);
        }

        private void validateBusinessRules(MoedaDTO request) {
            // Implementar validações de negócio específicas
        }
    }
    