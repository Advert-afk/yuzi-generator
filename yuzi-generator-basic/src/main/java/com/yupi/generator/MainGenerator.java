package com.yupi.generator;

import cn.hutool.extra.template.TemplateException;
import com.yupi.model.MainTemplateConfig;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class MainGenerator {
    //生成
    public static void doGenerate(Object model) throws TemplateException, IOException, freemarker.template.TemplateException {
        String projectPath = System.getProperty("user.dir");
        //整个项目的根路径
        File parentFile = new File(projectPath);
        //输入路径
        String inputPath = new File(parentFile, "acm-template").getAbsolutePath();
        //输出路径
        String outputPath = projectPath;
        //生成静态文件
        StaticGenerator.copyFilesByHutool(inputPath, outputPath);
        //生成动态文件
        String inputDynamicFilePath = projectPath + File.separator + "src/main/resources/templates/MainTemplate.java.ftl";
        String outputDynamicFilePath = outputPath + File.separator + "acm-template/src/com/yupi/acm/MainTemplate.java";
        DynamicGenerator.doGenerate(inputDynamicFilePath,outputDynamicFilePath,model);
    }

    public static void main(String[] args) throws TemplateException, IOException, freemarker.template.TemplateException {
        MainTemplateConfig mainTemplateConfig = new MainTemplateConfig();
        mainTemplateConfig.setAuthor("yupi");
        mainTemplateConfig.setLoop(false);
        mainTemplateConfig.setOutputText("求和结果：");
        Map<String, Object> dataModel = new HashMap<>();
        dataModel.put("mainTemplate", mainTemplateConfig);
        doGenerate(dataModel);
    }
}
