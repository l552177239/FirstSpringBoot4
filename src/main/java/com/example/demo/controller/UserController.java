package com.example.demo.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.dev33.satoken.stp.SaTokenInfo;
import cn.dev33.satoken.stp.StpUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.common.Result;
import com.example.demo.entity.User;
import com.example.demo.service.UserService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {

    @Resource
//    private UserMapper userMapper; // 用户Mapper的接口,没有拆分service层时直接使用Mapper做
    private UserService userService;

    // 测试登录，浏览器访问： http://localhost:8081/user/doLogin?username=zhang&password=123456
    @RequestMapping("doLogin")
    public Result doLogin(String username, String password) {
        // 此处仅作模拟示例，真实项目需要从数据库中查询数据进行比对
        System.out.println("username = " + username + ", password = " + password);
        if("zhang".equals(username) && "123456".equals(password)) {
            StpUtil.login(10001);
            SaTokenInfo tokenInfo = StpUtil.getTokenInfo();
            return Result.success(tokenInfo);
        }
        return Result.error("登录失败");
    }

    // 查询登录状态，浏览器访问： http://localhost:8081/user/isLogin
    @RequestMapping("isLogin")
    public Result isLogin() {
        return Result.success("当前会话是否登录：" + StpUtil.isLogin());
    }

    @GetMapping("/logout")
    public Result logout() {
        StpUtil.logout();
        return Result.success("登出成功");
    }

    /**
     * Saves a user.
     *
     * @param user the user to be saved
     * @return a success message
     */
    @PostMapping
    @SaCheckPermission("user.add")
    public Result save(@RequestBody User user) {
        // Result的success方法返回一个Result对象
        return Result.success(userService.save(user));
    }

    /**
     * Retrieves all users.
     *
     * @return a list of users
     */
    @GetMapping
    @SaCheckPermission("user.get")
    public Result getAll() {
        //        if(true){
        //            throw new RuntimeException("Error occurred");
        //        } else {
        //            return userMapper.selectList(new LambdaUpdateWrapper<>());
        //            return userMapper.selectPage(new Page<User>(1, 10), new LambdaUpdateWrapper<>());
        //        }
        return Result.success(userService.list());
    }

    /**
     * Retrieves one user by id.
     *
     * @param id the id of the user to be retrieved
     * @return a success message
     */
    @GetMapping("/{id}")
    @SaCheckPermission("user.get")
    public Result getOne(@PathVariable Long id) {
        return Result.success(userService.getById(id));
    }

    /**
     * Updates a user.
     *
     * @param user the user to be updated
     * @return a success message
     */
    @PutMapping("/{id}")
    @SaCheckPermission("user.update")
    public Result update(@PathVariable Long id, @RequestBody User user) {
        user.setId(id);
        return Result.success(userService.updateById(user));
    }

    /**
     * Deletes a user.
     *
     * @param id the id of the user to be deleted
     * @return a success message
     */
    @DeleteMapping("/{id}")
    @SaCheckPermission("user.delete")
    public Result delete(@PathVariable Long id) {
        return Result.success(userService.removeById(id));
    }

    @PostMapping("/page")
    public Result findPage(@RequestParam(defaultValue = "1") Integer pageNum, @RequestParam(defaultValue = "10") Integer pageSize, @RequestParam(defaultValue = "") String name) {
        LambdaQueryWrapper<User> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        if(!"".equals(name)&&name!=null){
            lambdaQueryWrapper.like(User::getName, name);
        }
        return Result.success(userService.page(new Page<>(pageNum, pageSize), lambdaQueryWrapper));
    }
}
