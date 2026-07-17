package com.bookmanager.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.bookmanager.common.Result;
import com.bookmanager.entity.Book;
import com.bookmanager.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {

    @Autowired
    private BookService bookService;

    /**
     * 分页查询 (带关键词搜索)
     */
    @GetMapping("/page")
    public Result<IPage<Book>> page(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) String keyword) {
        IPage<Book> page = bookService.listBooks(pageNum, pageSize, keyword);
        return Result.success(page);
    }

    /**
     * 获取全部图书
     */
    @GetMapping
    public Result<List<Book>> list() {
        return Result.success(bookService.listAll());
    }

    /**
     * 按ID查询
     */
    @GetMapping("/{id}")
    public Result<Book> getById(@PathVariable Integer id) {
        Book book = bookService.getById(id);
        return book != null ? Result.success(book) : Result.error("图书不存在");
    }

    /**
     * 按分类查询
     */
    @GetMapping("/category/{category}")
    public Result<List<Book>> listByCategory(@PathVariable String category) {
        return Result.success(bookService.listByCategory(category));
    }

    /**
     * 新增图书
     */
    @PostMapping
    public Result<String> add(@RequestBody Book book) {
        bookService.addBook(book);
        return Result.success("添加成功");
    }

    /**
     * 更新图书
     */
    @PutMapping("/{id}")
    public Result<String> update(@PathVariable Integer id, @RequestBody Book book) {
        book.setId(id);
        bookService.updateBook(book);
        return Result.success("更新成功");
    }

    /**
     * 删除图书
     */
    @DeleteMapping("/{id}")
    public Result<String> delete(@PathVariable Integer id) {
        bookService.deleteBook(id);
        return Result.success("删除成功");
    }
}
