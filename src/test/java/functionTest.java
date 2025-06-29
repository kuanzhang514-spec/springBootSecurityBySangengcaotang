import com.example.springbootsecuritytest.SpringBootSecurityTestApplication;
import com.example.springbootsecuritytest.domain.User;
import com.example.springbootsecuritytest.mapper.MenuMapper;
import com.example.springbootsecuritytest.mapper.UserMapper;
import com.example.springbootsecuritytest.utils.JwtUtils;
import io.jsonwebtoken.Claims;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.List;

@SpringBootTest(classes = SpringBootSecurityTestApplication.class)
public class functionTest {
    @Autowired
    private UserMapper userMapper;
    @Autowired
    private PasswordEncoder passwordEncoder;

    /**
     * 1.测试一下myBatis能不能用
     */
    @Test
    public void demo1() {
        User user = userMapper.queryUserById("zhangsan");
        System.out.println(user);

    }

    /**
     * 2.测试一下BCryptPasswordEncoder是干啥的:  encode加密   matches校验
     */
    @Test
    public void testPasswordEncoder() {
        //创建BCryptPasswordEncoder对象

        //加密
        String encode = passwordEncoder.encode("123456");
        System.out.println(encode);//$2a$10$UMwdpYHUOvux9itbsJ8urufJ3RZGl1c4Lx4EmGCTE.EGB7duxXBDa
        //校验
        boolean matches = passwordEncoder.matches("123456", encode);
        System.out.println(matches);  //true
    }

    /**
     * jwt
     */
    @Test
    public void testJwt() {
        //资料
        String userid = "zhangsan";
        //加密
        String jwtAfter = JwtUtils.generateJwt(userid);
        System.out.println(jwtAfter); //eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJ6aGFuZ3NhbiIsImV4cCI6MTc1MTE2MjM5OX0.waXbSXXefsB6ai-nSnFVgZJGv97TF9XdIiYD1L_ifzw
        //解密
        Claims claims = JwtUtils.parseJWT(jwtAfter);
        System.out.println(claims); //{sub=zhangsan, exp=1751162488}

    }

    @Autowired
    private MenuMapper menuMapper;


    @Test
    public void testSelectPermsByUserId() {
        // 给定用户ID为1
        Long userId = 1L;

        // 调用mapper方法
        List<String> permsList = menuMapper.selectPermsByUserId(userId);

        // 打印结果（可选）
        System.out.println("Permissions for user ID " + userId + ":");
        for (String perm : permsList) {
            System.out.println(perm); //system:test:list
        }

    }


}
