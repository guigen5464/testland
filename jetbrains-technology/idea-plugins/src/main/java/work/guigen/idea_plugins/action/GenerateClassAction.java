package work.guigen.idea_plugins.action;

import com.intellij.openapi.actionSystem.AnAction;
import com.intellij.openapi.actionSystem.AnActionEvent;
import com.intellij.openapi.actionSystem.CommonDataKeys;
import com.intellij.openapi.module.ModuleUtil;
import com.intellij.openapi.project.Project;
import com.intellij.openapi.ui.Messages;
import com.intellij.psi.PsiFile;
import org.jetbrains.annotations.NotNull;

public class GenerateClassAction extends AnAction {
    @Override
    public void actionPerformed(@NotNull AnActionEvent anActionEvent) {
        PsiFile file = anActionEvent.getData(CommonDataKeys.PSI_FILE);
        System.out.println(file);
        com.intellij.openapi.module.Module module = ModuleUtil.findModuleForFile(file);
        System.out.println(module);

//        System.out.println("生成类的测试代码");
//        System.out.println("generate test class of file");
        Project project = anActionEvent.getProject();
        assert project != null;
        String message = "Project " + project.getName() + " selected!";
        String title = anActionEvent.getPresentation().getDescription();
        Messages.showMessageDialog(project, message, title, Messages.getInformationIcon());

////        System.out.println(anActionEvent);
    }

    @Override
    public void update(@NotNull AnActionEvent e) {
        super.update(e);
    }

}
