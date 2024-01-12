package work.guigen.idea_plugins.action;

import com.intellij.openapi.actionSystem.AnAction;
import com.intellij.openapi.actionSystem.AnActionEvent;
import com.intellij.openapi.project.Project;
import com.intellij.openapi.ui.Messages;
import org.jetbrains.annotations.NotNull;

public class GenerateMethodAction extends AnAction {
    @Override
    public void actionPerformed(@NotNull AnActionEvent anActionEvent) {
//        System.out.println("generate test class of method");
//        System.out.println("生成方法的测试代码");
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
