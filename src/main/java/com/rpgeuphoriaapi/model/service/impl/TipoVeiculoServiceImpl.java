package com.rpgeuphoriaapi.model.service.impl;

    import lombok.RequiredArgsConstructor;
    import lombok.extern.slf4j.Slf4j;
    import com.rpgeuphoriaapi.model.service.TipoVeiculoService;
    import com.rpgeuphoriaapi.model.entity.TipoVeiculo;
    import com.rpgeuphoriaapi.model.domain.dto.TipoVeiculoDTO;
    import com.rpgeuphoriaapi.model.domain.filter.TipoVeiculoFilter;
    import com.rpgeuphoriaapi.model.repository.TipoVeiculoRepository;
    import com.rpgeuphoriaapi.model.repository.specification.TipoVeiculoSpecification;
    import com.rpgeuphoriaapi.model.mapper.TipoVeiculoMapper;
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
    public class TipoVeiculoServiceImpl implements TipoVeiculoService {

        private final TipoVeiculoRepository tipoVeiculoRepository;
        private final TipoVeiculoMapper tipoVeiculoMapper;

        @Override
        @Transactional
        public TipoVeiculoDTO create(TipoVeiculoDTO request) {
            log.info("Criando novo TipoVeiculo");
            validateBusinessRules(request);
            TipoVeiculo entity = tipoVeiculoMapper.toEntity(request);
            TipoVeiculo savedEntity = tipoVeiculoRepository.save(entity);
            return tipoVeiculoMapper.toDTO(savedEntity);
        }

        @Override
        @Transactional
        public TipoVeiculoDTO update(Long id, TipoVeiculoDTO request) {
            log.info("Atualizando TipoVeiculo com ID: {}", id);
            TipoVeiculo existingEntity = tipoVeiculoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("TipoVeiculo não encontrado com ID: " + id));

            validateBusinessRules(request);

            TipoVeiculo entity = tipoVeiculoMapper.toEntity(request);
            tipoVeiculoMapper.updateEntity(entity, existingEntity);

            TipoVeiculo updatedEntity = tipoVeiculoRepository.save(existingEntity);
            return tipoVeiculoMapper.toDTO(updatedEntity);
        }

        @Override
        @Transactional(readOnly = true)
        public Optional<TipoVeiculoDTO> findById(Long id) {
            log.debug("Buscando TipoVeiculo por ID: {}", id);
            return tipoVeiculoRepository.findById(id).map(tipoVeiculoMapper::toDTO);
        }

        @Override
        @Transactional(readOnly = true)
        public List<TipoVeiculoDTO> findAll() {
            log.debug("Buscando todos os TipoVeiculo");
            return tipoVeiculoRepository.findAll().stream()
                .map(tipoVeiculoMapper::toDTO)
                .collect(Collectors.toList());
        }

        @Override
        @Transactional(readOnly = true)
        public Page<TipoVeiculoDTO> search(TipoVeiculoFilter filters, Pageable pageable) {
            log.debug("Buscando TipoVeiculo com filtros");
            Specification<TipoVeiculo> spec = TipoVeiculoSpecification.withFilters(filters);
            return tipoVeiculoRepository.findAll(spec, pageable).map(tipoVeiculoMapper::toDTO);
        }

        @Override
        @Transactional
        public void delete(Long id) {
            log.info("Deletando TipoVeiculo com ID: {}", id);

            if (!tipoVeiculoRepository.existsById(id)) {
                throw new RuntimeException("TipoVeiculo não encontrado com ID: " + id);
            }

            tipoVeiculoRepository.deleteById(id);
        }

        private void validateBusinessRules(TipoVeiculoDTO request) {
            // Implementar validações de negócio específicas
        }
    }
    