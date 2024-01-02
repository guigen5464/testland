package work.guigen.idea_plugins.action;

import com.intellij.openapi.actionSystem.AnAction;
import com.intellij.openapi.actionSystem.AnActionEvent;
import org.jetbrains.annotations.NotNull;

public class GenerateClassAction extends AnAction {
    @Override
    public void actionPerformed(@NotNull AnActionEvent anActionEvent) {
        System.out.println("生成类的测试代码");
        System.out.println("generate test class of file");
//        Project project = anActionEvent.getProject();
//        assert project != null;
//        String message = "Project " + project.getName() + " selected!";
//        String title = anActionEvent.getPresentation().getDescription();
//        Messages.showMessageDialog(project, message, title, Messages.getInformationIcon());
////        System.out.println(anActionEvent);
    }

    @Override
    public void update(@NotNull AnActionEvent e) {
        super.update(e);
    }

}
