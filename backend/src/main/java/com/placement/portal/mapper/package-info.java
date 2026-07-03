/**
 * MapStruct Mapper interfaces for the Campus Placement Portal.
 *
 * Mappers convert between Entity ↔ DTO:
 *   Entity → ResponseDTO  (before sending response to client)
 *   RequestDTO → Entity   (before saving to database)
 *
 * Example:
 *   @Mapper(componentModel = "spring")
 *   public interface StudentMapper {
 *       StudentResponseDto toResponseDto(Student student);
 *       Student toEntity(StudentRequestDto dto);
 *   }
 *
 * MapStruct generates the implementation at compile time (no runtime overhead).
 * componentModel = "spring" → generated class is a Spring @Component (injectable).
 *
 * Populated in Phase 2 onwards.
 */
package com.placement.portal.mapper;
