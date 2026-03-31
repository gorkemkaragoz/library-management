package com.gorkem.librarymanagement.controller;

import com.gorkem.librarymanagement.dto.request.MemberRequest;
import com.gorkem.librarymanagement.dto.response.MemberResponse;
import com.gorkem.librarymanagement.service.MemberService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/members")
@RequiredArgsConstructor
public class MemberController {

    private final MemberService memberService;

    @PostMapping
    public ResponseEntity<MemberResponse> createMember(@Valid @RequestBody MemberRequest memberRequest) {
        MemberResponse response = memberService.create(memberRequest);
        return new ResponseEntity<> (response, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MemberResponse> getMember(@PathVariable Long id) {
        MemberResponse response = memberService.getById(id);
        return new ResponseEntity<> (response, HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<List<MemberResponse>> getAllMembers() {
        List<MemberResponse> response = memberService.getAll();
        return new ResponseEntity<> (response, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<MemberResponse> updateMember(@PathVariable Long id,
                                                       @Valid @RequestBody MemberRequest memberRequest) {
        MemberResponse response = memberService.update(id, memberRequest);
        return new ResponseEntity<> (response, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMember(@PathVariable Long id) {
        memberService.delete(id);
        return new ResponseEntity<> (HttpStatus.NO_CONTENT);
    }

}
