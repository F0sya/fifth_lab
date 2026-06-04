package rpg.model.ItemsDir;

import java.io.Serializable;

public class Weapon implements Cloneable, Serializable {
    private static final long serialVersionUID = 1L;
    private int durability;

    public Weapon(int durability) {
        this.durability = durability;
    }

    public int getDurability() { return durability; }
    public void setDurability(int durability) { this.durability = durability; }

    @Override
    public Weapon clone() {
        try {
            return (Weapon) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }
}
