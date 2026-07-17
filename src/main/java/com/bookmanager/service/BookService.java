package com.bookmanager.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.bookmanager.entity.Book;
import java.util.List;

public interface BookService {

    /**
     * 分页查询图书
     */
    IPage<Book> listBooks(Integer pageNum, Integer pageSize, String keyword);

    /**
     * 查询所有图书
     */
    List<Book> listAll();

    /**
     * 根据ID查询
     */
    Book getById(Integer id);

    /**
     * 新增图书
     */
    boolean addBook(Book book);

    /**
     * 更新图书
     */
    boolean updateBook(Book book);

    /**
     * 删除图书
     */
    boolean deleteBook(Integer id);

    /**
     * 按分类查询
     */
    List<Book> listByCategory(String category);
}
