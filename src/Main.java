class Main {
    public static void main(String[] args) {
        Queen queen = new Queen();
        queen.position = new Position(4, 5);

        Position pos1 = new Position(4, 8);
        System.out.println("Deplacement horizontal (4,5) -> (4,8) : "
            + (queen.isValidMove(pos1) ? "VALIDE" : "INVALIDE"));

        Position pos2 = new Position(6, 7);
        System.out.println("Deplacement diagonal (4,5) -> (6,7) : "
            + (queen.isValidMove(pos2) ? "VALIDE" : "INVALIDE"));

        Position pos3 = new Position(0, 5);
        System.out.println("Deplacement hors plateau (4,5) -> (0,5) : "
            + (queen.isValidMove(pos3) ? "VALIDE" : "INVALIDE"));
    }
}
