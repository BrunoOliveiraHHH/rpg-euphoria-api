package com.rpgeuphoriaapi.model.service.impl;

    import lombok.RequiredArgsConstructor;
    import lombok.extern.slf4j.Slf4j;
    import com.rpgeuphoriaapi.model.service.ItemService;
    import com.rpgeuphoriaapi.model.entity.Item;
    import com.rpgeuphoriaapi.model.domain.dto.ItemDTO;
    import com.rpgeuphoriaapi.model.domain.filter.ItemFilter;
    import com.rpgeuphoriaapi.model.repository.ItemRepository;
    import com.rpgeuphoriaapi.model.repository.specification.ItemSpecification;
    import com.rpgeuphoriaapi.model.mapper.ItemMapper;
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
    public class ItemServiceImpl implements ItemService {

        private final ItemRepository itemRepository;
        private final ItemMapper itemMapper;

        @Override
        @Transactional
        public ItemDTO create(ItemDTO request) {
            log.info("Criando novo Item");
            validateBusinessRules(request);
            Item entity = itemMapper.toEntity(request);
            Item savedEntity = itemRepository.save(entity);
            return itemMapper.toDTO(savedEntity);
        }

        @Override
        @Transactional
        public ItemDTO update(Long id, ItemDTO request) {
            log.info("Atualizando Item com ID: {}", id);
            Item existingEntity = itemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Item não encontrado com ID: " + id));

            validateBusinessRules(request);

            Item entity = itemMapper.toEntity(request);
            itemMapper.updateEntity(entity, existingEntity);

            Item updatedEntity = itemRepository.save(existingEntity);
            return itemMapper.toDTO(updatedEntity);
        }

        @Override
        @Transactional(readOnly = true)
        public Optional<ItemDTO> findById(Long id) {
            log.debug("Buscando Item por ID: {}", id);
            return itemRepository.findById(id).map(itemMapper::toDTO);
        }

        @Override
        @Transactional(readOnly = true)
        public List<ItemDTO> findAll() {
            log.debug("Buscando todos os Item");
            return itemRepository.findAll().stream()
                .map(itemMapper::toDTO)
                .collect(Collectors.toList());
        }

        @Override
        @Transactional(readOnly = true)
        public Page<ItemDTO> search(ItemFilter filters, Pageable pageable) {
            log.debug("Buscando Item com filtros");
            Specification<Item> spec = ItemSpecification.withFilters(filters);
            return itemRepository.findAll(spec, pageable).map(itemMapper::toDTO);
        }

        @Override
        @Transactional
        public void delete(Long id) {
            log.info("Deletando Item com ID: {}", id);

            if (!itemRepository.existsById(id)) {
                throw new RuntimeException("Item não encontrado com ID: " + id);
            }

            itemRepository.deleteById(id);
        }

        private void validateBusinessRules(ItemDTO request) {
            // Implementar validações de negócio específicas
        }
    }
    