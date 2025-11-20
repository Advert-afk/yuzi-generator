package com.yupi;

import com.yupi.cli.CommandExecutor;

import java.io.File;

import static com.yupi.generator.StaticGenerator.copyFilesByHutool;

//TIP 要<b>运行</b>代码，请按 <shortcut actionId="Run"/> 或
// 点击装订区域中的 <icon src="AllIcons.Actions.Execute"/> 图标。
public class Main {
    public static void main(String[] args) {
        //args = new String[]{"generate", "-1", "-a", "-o"};
        //args = new String[]{"config"};
        //args = new String[]{"list"};
        CommandExecutor commandExecutor = new CommandExecutor();
        commandExecutor.doExecute(args);
    }
}