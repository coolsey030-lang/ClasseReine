class Rock extends Piece {
    @Override
    boolean isValidMove(Position newPosition) {
        if (!super.isValidMove(newPosition)) {
            return false;
        }
        return this.position.row == newPosition.row || this.position.column == newPosition.column;
    }
}
