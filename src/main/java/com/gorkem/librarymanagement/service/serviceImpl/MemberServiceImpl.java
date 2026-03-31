package com.gorkem.librarymanagement.service.serviceImpl;

import com.gorkem.librarymanagement.dto.request.MemberRequest;
import com.gorkem.librarymanagement.dto.response.MemberResponse;
import com.gorkem.librarymanagement.entity.Member;
import com.gorkem.librarymanagement.exception.EmailAlreadyExistsException;
import com.gorkem.librarymanagement.exception.MemberNotFoundException;
import com.gorkem.librarymanagement.mapper.MemberMapper;
import com.gorkem.librarymanagement.repository.MemberRepository;
import com.gorkem.librarymanagement.service.MemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MemberServiceImpl implements MemberService {

    private final MemberRepository memberRepository;
    private final MemberMapper memberMapper;

    @Override
    public MemberResponse create(MemberRequest request) {
        if (memberRepository.existsByEmail(request.email())) {
            throw new EmailAlreadyExistsException("Email already exists: " + request.email());
        }

        Member member = memberMapper.toEntity(request);
        member.setMembershipDate(LocalDate.now());

        Member savedMember = memberRepository.save(member);
        return memberMapper.toResponse(savedMember);
    }

    @Override
    public MemberResponse getById(Long id) {
        Member member = memberRepository.findById(id)
                .orElseThrow(() -> new MemberNotFoundException("Member not found: " + id));
        return memberMapper.toResponse(member);
    }

    @Override
    public List<MemberResponse> getAll() {
        List<Member> members = memberRepository.findAll();
        return memberMapper.toResponseList(members);
    }

    @Override
    public MemberResponse update(Long id, MemberRequest request) {
        Member member = memberRepository.findById(id)
                .orElseThrow(() -> new MemberNotFoundException("Member not found with id: " + id));

        /*
        Kullanıcın gönderdiği yeni mail mevcut db'deki isteği gönderen kullanıcın mailinden farklı mı ?
        Kullanıcın gönderdiği yeni mail mevcut db'de başka birinde var mı ?
         */
        if (!member.getEmail().equals(request.email()) && memberRepository.existsByEmail(request.email())) {
            throw new EmailAlreadyExistsException("Email already exists: " + request.email());
        }

        memberMapper.updateEntityFromRequest(request, member);

        Member updatedMember = memberRepository.save(member);
        return memberMapper.toResponse(updatedMember);
    }

    @Override
    public void delete(Long id) {
        Member member = memberRepository.findById(id)
                .orElseThrow(() -> new MemberNotFoundException("Member not found with id: " + id));
        memberRepository.delete(member);
    }
}
