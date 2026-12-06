package waff.aoc2026.day3;

import java.io.InputStream;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Forest {
    private ForestCoordinate[][] map;
    private Set<Tree> trees;

    private static final char TREE = '#';

    public void parseTrees(InputStream is) {
        Set<Tree> output = new HashSet<>();
        Scanner scanner = new Scanner(is);
        int i = 0;
        while (scanner.hasNext()) {
            String line = scanner.nextLine();
            for (int j = 0; j < line.length(); j++) {
                if (line.charAt(j) == TREE) {
                    output.add(new Tree(j, i));
                }
            }
            i++;
        }

        this.trees = output;
        int maxX = trees.stream().mapToInt(Tree::getX).max().orElseThrow();
        int maxY = trees.stream().mapToInt(Tree::getY).max().orElseThrow();

        map = new ForestCoordinate[maxX+1][maxY+1];

        for (Tree tree : trees) {
            map[tree.getX()][tree.getY()] = ForestCoordinate.TREE;
        }
    }

    public Set<TreeSquare> findSquares() {
        Set<TreeSquare> squares = new HashSet<>();
        for (Tree tree : trees) {
            for (int size = 1; tree.getX() + size < map.length && tree.getY() + size < map[0].length; size++) {
                if (
                    map[tree.getX() + size][tree.getY() + size] != null &&
                    map[tree.getX()][tree.getY() + size] != null &&
                    map[tree.getX() + size][tree.getY()] != null
                ) {
                    squares.add(new TreeSquare(tree,
                            new Tree(tree.getX() + size, tree.getY()),
                            new Tree(tree.getX(), tree.getY() + size),
                            new Tree(tree.getX() + size, tree.getY() + size)
                    ));
                }
            }
        }
        return squares;
    }

    public Set<TreeSquare> findSkewSquares() {
        Set<TreeSquare> squares = new HashSet<>();
        for (Tree tree : trees) {
            for (int xSkew = 1; tree.getX() + xSkew < map.length; xSkew++) {
                for (int ySkew = 0; tree.getY() + ySkew + xSkew < map[0].length; ySkew++) {
                    if (tree.getX() - ySkew < 0) {
                        break;
                    }
                    if (
                        map[tree.getX() + xSkew][tree.getY() + ySkew] != null &&
                        map[tree.getX() + xSkew - ySkew][tree.getY() + ySkew + xSkew] != null &&
                        map[tree.getX() - ySkew][tree.getY() + xSkew] != null
                    ) {
                        squares.add(new TreeSquare(tree,
                                new Tree(tree.getX() + xSkew, tree.getY() + ySkew),
                                new Tree(tree.getX() - ySkew, tree.getY() + xSkew),
                                new Tree(tree.getX() + xSkew - ySkew, tree.getY() + xSkew + ySkew)
                        ));
                    }
                }
            }
        }
        return squares;
    }
}
