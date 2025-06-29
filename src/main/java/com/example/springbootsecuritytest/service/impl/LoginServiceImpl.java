package com.example.springbootsecuritytest.service.impl;

import com.example.springbootsecuritytest.domain.LoginUser;
import com.example.springbootsecuritytest.domain.ResponseResult;
import com.example.springbootsecuritytest.domain.User;
import com.example.springbootsecuritytest.service.LoginService;
import com.example.springbootsecuritytest.utils.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * 登录任务:调用 AuthenticationManager 接口的 ProviderManager 实现类的 authenticate 方法进行认证
 * authenticate方法在底层就会调用我们自定义的UserDetailsService接口的实现类，并把查数据库的结果封装成Authentication对象返回
 * 所以需要在SecurityConfig中配置把AuthenticationManager注入容器*******
 */
@Service
public class LoginServiceImpl implements LoginService {
    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    /**
     * 登录
     *
     * @param user
     * @return
     */
    @Override
    public ResponseResult<Object> login(User user) {
        //AuthenticationManager authenticate进行认证
        //由于authenticate方法的参数是Authentication接口类型的，所以要把user里面的信息封装一下
        UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken
                = new UsernamePasswordAuthenticationToken(user.getUserName(), user.getPassword());
        Authentication authenticate = authenticationManager.authenticate(usernamePasswordAuthenticationToken);
        //如果认证没通过，给出对应的提示信息
        if (Objects.isNull(authenticate)) {
            throw new RuntimeException("登陆失败");
        }
        //----->走到这就说明登录成功了
        //如果认证通过了，使用userId生成一个jwt 存入ResponseResult进行返回
        LoginUser loginUser = (LoginUser) authenticate.getPrincipal();
        String userId = loginUser.getUser().getId().toString();
        String jwt = JwtUtils.generateJwt(userId);   //生成Jwt令牌
        Map<String, String> map = new HashMap<>();
        map.put("token", jwt);
        //把完整的用户信息存入redis  userId作为key
        redisTemplate.delete("login:" + userId);  //删除上一次登录的数据
        redisTemplate.opsForValue().set("login:" + userId, loginUser);
        return ResponseResult.success(map);
    }

    /**
     * 退出登录
     * 获取SecurityContextHolder中的认证信息，删除redis中对应的数据
     * 为什么不一起删除SecurityContextHolder中的认证信息？
     * 因为当重新发起请求的时候 会先经过自定义的JwtAuthenticationTokenFilter过滤器，
     * 在这里先从redis中取数据，然而这时候就已经失败了，会抛出"用户未登录"的异常
     */
    @Override
    public ResponseResult<String> logout() {
        //获取SecurityContextHolder中的用户id
        UsernamePasswordAuthenticationToken authentication
                = (UsernamePasswordAuthenticationToken) SecurityContextHolder.getContext().getAuthentication();
        LoginUser loginUser = (LoginUser) authentication.getPrincipal();
        Long userId = loginUser.getUser().getId();
        //删除redis中的值
        redisTemplate.delete("login:" + userId);

        return ResponseResult.success("成功退出登录");
    }
}
