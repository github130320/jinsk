package jinsk;

import java.util.Scanner;

/**
 * The REPL (like Minsk's msi). Episode 1 fills this in:
 * lex + parse the line, print the tree if #showTree is on, then evaluate.
 */
public class Program {

    public static void main(String[] args) {
        var scanner = new Scanner(System.in);
        var showTree = false;

        while (true) {
            System.out.print("> ");
            if (!scanner.hasNextLine()) {
                return;
            }
            var line = scanner.nextLine();
            if (line.isBlank()) {
                return;
            }

            if (line.equals("#showTree")) {
                showTree = !showTree;
                System.out.println(showTree ? "Showing parse trees." : "Not showing parse trees.");
                continue;
            }
            if (line.equals("#cls")) {
                System.out.print("\033[H\033[2J");
                System.out.flush();
                continue;
            }

            // TODO Episode 1: SyntaxTree.parse(line), print diagnostics or evaluate.
            System.out.println("(not implemented yet) " + line);
        }
    }
}
