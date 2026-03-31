import net.poke_nat.Difficulty;
import net.poke_nat.ToolMaterial;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner voto = new Scanner(System.in);
        Difficulty gameDifficulty = Difficulty.MEDIUM;
        System.out.println("Difficulty is "+ gameDifficulty);

        ToolMaterial toolMaterial1 = ToolMaterial.STONE;
        ToolMaterial toolMaterial2 = ToolMaterial.DIAMOND;

        toolMaterial1.useTool();
        toolMaterial1.mine();

        toolMaterial2.useTool();
        toolMaterial2.mine();
    }
}