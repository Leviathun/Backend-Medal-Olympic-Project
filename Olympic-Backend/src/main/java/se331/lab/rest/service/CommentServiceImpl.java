//package se331.lab.rest.service;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.data.domain.Page;
//import org.springframework.stereotype.Service;
//import se331.lab.rest.dao.CommentDao;
//import se331.lab.rest.entity.Comment;
//
//@Service
//public class CommentServiceImpl implements CommentService {
//
//    private final CommentDao commentDao;
//
//    @Autowired
//    public CommentServiceImpl(CommentDao commentDao) {
//        this.commentDao = commentDao;
//    }
//
//    @Override
//    public Integer getCommentSize() {
//        return commentDao.getCommentSize();
//    }
//
//    @Override
//    public Page<Comment> getComments(Integer pageSize, Integer page) {
//        return commentDao.getComments(pageSize, page);
//    }
//
//    @Override
//    public Comment getComment(Integer id) {
//        return commentDao.getComment(id);
//    }
//
//    @Override
//    public Comment save(Comment comment) {
//        return commentDao.save(comment);
//    }
//}
