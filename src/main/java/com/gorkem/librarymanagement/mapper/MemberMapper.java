package com.gorkem.librarymanagement.mapper;

import com.gorkem.librarymanagement.dto.request.MemberRequest;
import com.gorkem.librarymanagement.dto.response.MemberResponse;
import com.gorkem.librarymanagement.entity.Member;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface MemberMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "membershipDate", ignore = true)
    @Mapping(target = "borrowRecords", ignore = true)
    Member toEntity(MemberRequest request);

    MemberResponse toResponse(Member member);

    List<MemberResponse> toResponseList(List<Member> members);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "membershipDate", ignore = true)
    @Mapping(target = "borrowRecords", ignore = true)
    void updateEntityFromRequest(MemberRequest request, @MappingTarget Member member);
}