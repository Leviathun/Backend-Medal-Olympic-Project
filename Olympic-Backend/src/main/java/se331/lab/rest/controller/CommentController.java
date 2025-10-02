//package se331.lab.rest.controller;
//
//import lombok.RequiredArgsConstructor;
//import org.springframework.data.domain.Page;
//import org.springframework.http.HttpHeaders;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//import org.springframework.web.server.ResponseStatusException;
//import se331.lab.rest.entity.Comment;
//import se331.lab.rest.service.CommentService;
//import se331.lab.rest.util.LabMapper;
//
//@RestController
//@RequiredArgsConstructor
//public class CommentController {
//
//    private final CommentService commentService;
//
//    @GetMapping("/comments")
//    public ResponseEntity<?> getCommentList(@RequestParam(value = "_limit", required = false) Integer perPage,
//                                            @RequestParam(value = "_page", required = false) Integer page) {
//        perPage = perPage == null ? 3 : perPage;
//        page = page == null ? 1 : page;
//        Page<Comment> pageOutput = commentService.getComments(perPage, page);
//        HttpHeaders responseHeader = new HttpHeaders();
//        responseHeader.set("x-total-count", String.valueOf(pageOutput.getTotalElements()));
//        return new ResponseEntity<>(LabMapper.INSTANCE.getCommentDTO(pageOutput.getContent()), responseHeader, HttpStatus.OK);
//    }
//
//    @GetMapping("/comments/{id}")
//    public ResponseEntity<?> getComment(@PathVariable("id") Integer id) {
//        Comment output = commentService.getComment(id);
//        if (output != null) {
//            return ResponseEntity.ok(LabMapper.INSTANCE.getCommentDTO(output));
//        } else {
//            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "The given id is not found");
//        }
//    }
//
//    @PostMapping("/comments")
//    public ResponseEntity<?> addComment(@RequestBody Comment comment) {
//        Comment output = commentService.save(comment);
//        return ResponseEntity.ok(LabMapper.INSTANCE.getCommentDTO(output));
//    }
//}
