package com.rpgeuphoriaapi.model.service.impl;

    import lombok.RequiredArgsConstructor;
    import lombok.extern.slf4j.Slf4j;
    import com.rpgeuphoriaapi.model.service.VeiculoService;
    import com.rpgeuphoriaapi.model.entity.Veiculo;
    import com.rpgeuphoriaapi.model.domain.dto.VeiculoDTO;
    import com.rpgeuphoriaapi.model.domain.filter.VeiculoFilter;
    import com.rpgeuphoriaapi.model.repository.VeiculoRepository;
    import com.rpgeuphoriaapi.model.repository.specification.VeiculoSpecification;
    import com.rpgeuphoriaapi.model.mapper.VeiculoMapper;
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
    public class VeiculoServiceImpl implements VeiculoService {

        private final VeiculoRepository veiculoRepository;
        private final VeiculoMapper veiculoMapper;

        @Override
        @Transactional
        public VeiculoDTO create(VeiculoDTO request) {
            log.info("Criando novo Veiculo");
            validateBusinessRules(request);
            Veiculo entity = veiculoMapper.toEntity(request);
            Veiculo savedEntity = veiculoRepository.save(entity);
            return veiculoMapper.toDTO(savedEntity);
        }

        @Override
        @Transactional
        public VeiculoDTO update(Long id, VeiculoDTO request) {
            log.info("Atualizando Veiculo com ID: {}", id);
            Veiculo existingEntity = veiculoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Veiculo não encontrado com ID: " + id));

            validateBusinessRules(request);

            Veiculo entity = veiculoMapper.toEntity(request);
            veiculoMapper.updateEntity(entity, existingEntity);

            Veiculo updatedEntity = veiculoRepository.save(existingEntity);
            return veiculoMapper.toDTO(updatedEntity);
        }

        @Override
        @Transactional(readOnly = true)
        public Optional<VeiculoDTO> findById(Long id) {
            log.debug("Buscando Veiculo por ID: {}", id);
            return veiculoRepository.findById(id).map(veiculoMapper::toDTO);
        }

        @Override
        @Transactional(readOnly = true)
        public List<VeiculoDTO> findAll() {
            log.debug("Buscando todos os Veiculo");
            return veiculoRepository.findAll().stream()
                .map(veiculoMapper::toDTO)
                .collect(Collectors.toList());
        }

        @Override
        @Transactional(readOnly = true)
        public Page<VeiculoDTO> search(VeiculoFilter filters, Pageable pageable) {
            log.debug("Buscando Veiculo com filtros");
            Specification<Veiculo> spec = VeiculoSpecification.withFilters(filters);
            return veiculoRepository.findAll(spec, pageable).map(veiculoMapper::toDTO);
        }

        @Override
        @Transactional
        public void delete(Long id) {
            log.info("Deletando Veiculo com ID: {}", id);

            if (!veiculoRepository.existsById(id)) {
                throw new RuntimeException("Veiculo não encontrado com ID: " + id);
            }

            veiculoRepository.deleteById(id);
        }

        private void validateBusinessRules(VeiculoDTO request) {
            // Implementar validações de negócio específicas
        }
    }
    