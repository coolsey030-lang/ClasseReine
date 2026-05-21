class Bishop extends Piece {
    @Override
    boolean isValidMove(Position newPosition) {
        if (!super.isValidMove(newPosition)) {
            return false;
        }
        int rowDiff = Math.abs(this.position.row - newPosition.row);
        int colDiff = Math.abs(this.position.column - newPosition.column);
        return rowDiff == colDiff;
    }
}
