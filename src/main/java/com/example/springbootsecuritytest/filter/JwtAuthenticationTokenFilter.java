package com.example.springbootsecuritytest.filter;

import com.example.springbootsecuritytest.domain.LoginUser;
import io.jsonwebtoken.Claims;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import com.example.springbootsecuritytest.utils.JwtUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Objects;

/**
 * 这是一个过滤器类，用于作为 -----> Jwt认证过滤器 对已登录用户的请求进行认证
 * 设置执行顺序： 这个过滤器执行在UsernamePasswordAuthenticationFilter过滤器之前执行
 * 作用：使用请求头中的 token --->解析获取userId ---> 获取redis中LoginUser对象
 * 封装Authentication对象存入SecurityContextHolder。
 * SpringSecurity后面执行的过滤器会去SecurityContextHolder中获取信息，所以在放行之前要将信息存入SecurityContextHolder。
 *
 * 这样, Spring Security后续就知道你是谁，并且拥有哪些权限了。
 *
 * Spring Security 底层通过 SecurityContextHolder 获取用户权限信息，并通过 AccessDecisionManager 判断当前用户是否拥有访问接口所需的权限。
 * 请求到来 → FilterSecurityInterceptor 拦截 → 获取当前URL所需权限 → 获取当前用户权限 → AccessDecisionManager 判断是否放行
 */
@Component
public class JwtAuthenticationTokenFilter extends OncePerRequestFilter {

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        //获取token，这是token是登录成功时候存入的
        //如果还没有登录，那么就放行，会经过自定义的LoginController完成登录逻辑（把用户信息存入redis,生成jwt返回），下次再访问就会携带token了
        String token = request.getHeader("token");
        if (!StringUtils.hasText(token)) {
            //放行,在后面的过滤器中会检查SecurityContextHolder，所以这里直接放行就可以
            filterChain.doFilter(request, response);
            return;
        }
        //解析token
        String userId;
        try {
            Claims claims = JwtUtils.parseJWT(token);
            userId = claims.getSubject();
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("token非法");
        }
        //从redis中获取用户信息，这个用户信息是登录成功的时候存到redis里面的
        String redisKey = "login:" + userId;
        LoginUser loginUser = (LoginUser) redisTemplate.opsForValue().get(redisKey);
        if (Objects.isNull(loginUser)) {
            throw new RuntimeException("用户未登录");
        }
        //把用户信息存入SecurityContextHolder
        //从loginUser中获取权限信息封装到Authentication中
        UsernamePasswordAuthenticationToken authenticationToken
                = new UsernamePasswordAuthenticationToken(loginUser, null, loginUser.getAuthorities());
        SecurityContextHolder.getContext().setAuthentication(authenticationToken);
        //放行
        filterChain.doFilter(request, response);
    }

}
