//package se331.lab.rest.dao;
//
//import lombok.RequiredArgsConstructor;
//import org.springframework.data.domain.Page;
//import org.springframework.data.domain.PageRequest;
//import org.springframework.stereotype.Repository;
//import se331.lab.rest.entity.Comment;
//import se331.lab.rest.repository.CommentRepository;
//
//@Repository
//@RequiredArgsConstructor
//public class CommentDaoImpl implements CommentDao {
//
//    private final CommentRepository commentRepository;
//
//    @Override
//    public Integer getCommentSize() {
//        return Math.toIntExact(commentRepository.count());
//    }
//
//    @Override
//    public Page<Comment> getComments(Integer pageSize, Integer page) {
//        return commentRepository.findAll(PageRequest.of(page - 1, pageSize));
//    }
//
//    @Override
//    public Comment getComment(Integer id) {
//        return commentRepository.findById(id).orElse(null);
//    }
//
//    @Override
//    public Comment save(Comment comment) {
//        return commentRepository.save(comment);
//    }
//}
