package com.jack.jackspringboot.utils;


import com.baomidou.mybatisplus.generator.FastAutoGenerator;
import com.baomidou.mybatisplus.generator.config.OutputFile;
import com.baomidou.mybatisplus.generator.config.StrategyConfig;
import com.baomidou.mybatisplus.generator.engine.FreemarkerTemplateEngine;


import java.util.Collections;

/**
 * mp代码生成器
 * by jack
 * @since 2024-03-15
 *
 */

public class CodeGenerator {
    public static void main(String[] args) {
        generator();

    }

    private static void generator() {
        FastAutoGenerator.create("jdbc:mysql://localhost:3306/jack?serverTimezone=GMT%2B8", "root", "")
                .globalConfig(builder -> {
                    builder.author("Jack") // 设置作者
                            .enableSwagger() // 开启 swagger 模式
                            //.fileOverride() // 覆盖已生成文件
                            .outputDir("E:\\IdeaProject\\JackSpringBoot\\jackspringboot\\src\\main\\java\\"); // 指定输出目录
                })

                .packageConfig(builder -> {
                    builder.parent("com.jack.jackspringboot") // 设置父包名
                            .moduleName(null) // 设置父包模块名
                            .pathInfo(Collections.singletonMap(OutputFile.xml, "E:\\IdeaProject\\JackSpringBoot" +
                                    "\\jackspringboot\\src\\main\\resources\\mapper\\")); // 设置mapperXml生成路径
                })
                .strategyConfig(builder -> {
                    builder.addInclude("sys_menu") // 设置需要生成的表名
                            .addTablePrefix("t_", "sys_")  //设置过滤表前缀
                            .entityBuilder().enableLombok().enableFileOverride()
                            .controllerBuilder().enableHyphenStyle().enableRestStyle().enableFileOverride()
                            .mapperBuilder().enableFileOverride()
                            .serviceBuilder().enableFileOverride()
                            .build(); // 设置过滤表前缀
                })
                //.templateEngine(new FreemarkerTemplateEngine()) // 使用Freemarker引擎模板，默认的是Velocity引擎模板
                .execute();

        /*.strategyConfig(builder -> {
             builder.addInclude("t_simple") // 设置需要生成的表名
            .addTablePrefix("t_", "c_"); // 设置过滤表前缀
    })*/

        /*    StrategyConfig config = new StrategyConfig.Builder()
                .entityBuilder().enableLombok().enableFileOverride()
                .controllerBuilder().enableFileOverride()
                .mapperBuilder().enableFileOverride()
                .serviceBuilder().enableFileOverride()
                .build()   ;*/


    }


}
