package com.rpgeuphoriaapi.model.service.impl;

    import lombok.RequiredArgsConstructor;
    import lombok.extern.slf4j.Slf4j;
    import com.rpgeuphoriaapi.model.service.MonstroService;
    import com.rpgeuphoriaapi.model.entity.Monstro;
    import com.rpgeuphoriaapi.model.domain.dto.MonstroDTO;
    import com.rpgeuphoriaapi.model.domain.filter.MonstroFilter;
    import com.rpgeuphoriaapi.model.repository.MonstroRepository;
    import com.rpgeuphoriaapi.model.repository.specification.MonstroSpecification;
    import com.rpgeuphoriaapi.model.mapper.MonstroMapper;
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
    public class MonstroServiceImpl implements MonstroService {

        private final MonstroRepository monstroRepository;
        private final MonstroMapper monstroMapper;

        @Override
        @Transactional
        public MonstroDTO create(MonstroDTO request) {
            log.info("Criando novo Monstro");
            validateBusinessRules(request);
            Monstro entity = monstroMapper.toEntity(request);
            Monstro savedEntity = monstroRepository.save(entity);
            return monstroMapper.toDTO(savedEntity);
        }

        @Override
        @Transactional
        public MonstroDTO update(Long id, MonstroDTO request) {
            log.info("Atualizando Monstro com ID: {}", id);
            Monstro existingEntity = monstroRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Monstro não encontrado com ID: " + id));

            validateBusinessRules(request);

            Monstro entity = monstroMapper.toEntity(request);
            monstroMapper.updateEntity(entity, existingEntity);

            Monstro updatedEntity = monstroRepository.save(existingEntity);
            return monstroMapper.toDTO(updatedEntity);
        }

        @Override
        @Transactional(readOnly = true)
        public Optional<MonstroDTO> findById(Long id) {
            log.debug("Buscando Monstro por ID: {}", id);
            return monstroRepository.findById(id).map(monstroMapper::toDTO);
        }

        @Override
        @Transactional(readOnly = true)
        public List<MonstroDTO> findAll() {
            log.debug("Buscando todos os Monstro");
            return monstroRepository.findAll().stream()
                .map(monstroMapper::toDTO)
                .collect(Collectors.toList());
        }

        @Override
        @Transactional(readOnly = true)
        public Page<MonstroDTO> search(MonstroFilter filters, Pageable pageable) {
            log.debug("Buscando Monstro com filtros");
            Specification<Monstro> spec = MonstroSpecification.withFilters(filters);
            return monstroRepository.findAll(spec, pageable).map(monstroMapper::toDTO);
        }

        @Override
        @Transactional
        public void delete(Long id) {
            log.info("Deletando Monstro com ID: {}", id);

            if (!monstroRepository.existsById(id)) {
                throw new RuntimeException("Monstro não encontrado com ID: " + id);
            }

            monstroRepository.deleteById(id);
        }

        private void validateBusinessRules(MonstroDTO request) {
            // Implementar validações de negócio específicas
        }
    }
    