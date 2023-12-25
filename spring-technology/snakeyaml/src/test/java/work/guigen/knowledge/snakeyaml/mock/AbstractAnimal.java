package work.guigen.knowledge.snakeyaml.mock;

public abstract class AbstractAnimal<T> {

  private String name;

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public abstract T getHome();

  public abstract void setHome(T home);
}
