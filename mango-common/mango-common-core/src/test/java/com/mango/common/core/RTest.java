package com.mango.common.core;

import com.mango.common.core.constant.HttpStatus;
import com.mango.common.core.domain.R;

import java.util.Map;

public class RTest {
    public static void main(String[] args) {
        // 创建一个响应对象
        R<String> result = new R<>();

        // 设置响应内容
        result.setCode(200);
        result.setMsg("操作成功");
        result.setData("Hello Mango Cloud");

        // 打印响应内容
        System.out.println(result.getCode());
        System.out.println(result.getMsg());
        System.out.println(result.getData());

        // 创建第二个响应对象
        R<Integer> result2 = new R<>();
        result2.setCode(200);
        result2.setMsg("操作成功");
        result2.setData(1);

        // 打印响应内容
        System.out.println(result2.getCode());
        System.out.println(result2.getMsg());
        System.out.println(result2.getData());

        System.out.println("========== 静态方法测试 ==========");

        R<String> result3 = R.ok("Hello Mango Cloud");

        System.out.println(result3.getCode());
        System.out.println(result3.getMsg());
        System.out.println(result3.getData());

        R<Integer> result4 = R.ok(100);

        System.out.println(result4.getCode());
        System.out.println(result4.getMsg());
        System.out.println(result4.getData());

        System.out.println("========== 静态方法重载测试 ==========");
        R<Void> result5 = R.ok();

        System.out.println(result5.getCode());
        System.out.println(result5.getMsg());
        System.out.println(result5.getData());

        R<Void> result6 = R.fail("用户名或密码错误");
        System.out.println(result6.getCode());
        System.out.println(result6.getMsg());
        System.out.println(result6.getData());

        R<Void> result7 = R.fail();
        System.out.println(result7.getCode());
        System.out.println(result7.getMsg());
        System.out.println(result7.getData());

        Map<String, Object> user = Map.of(
                "userId", 1,
                "username", "admin",
                "nickname", "芒果"
        );

        R<Map<String, Object>> result8 = R.ok(user);

        System.out.println(result8.getCode());
        System.out.println(result8.getMsg());
        System.out.println(result8.getData());

        System.out.println("========== 支持自定义失败状态码 ==========");
        R<Void> result9 = R.fail(
                HttpStatus.UNAUTHORIZED,
                "请先登录"
        );
        System.out.println(result9.getCode());
        System.out.println(result9.getMsg());
        System.out.println(result9.getData());

        System.out.println("========== 支持自定义成功消息 ==========");
        R<Integer> result10 = R.ok(100, "查询成功");
        System.out.println(result10.getCode());
        System.out.println(result10.getMsg());
        System.out.println(result10.getData());

        System.out.println("========== 判断响应是否成功 ==========");
        R<String> result11 = R.ok("Hello");

        System.out.println(result11.isSuccess());

        R<Void> result12 = R.fail("操作失败");

        System.out.println(result12.isSuccess());
    }
}
