class Queen extends Piece {
    @Override
    boolean isValidMove(Position newPosition) {
        if (!super.isValidMove(newPosition)) {
            return false;
        }

        boolean horizontal = this.position.row == newPosition.row;
        boolean vertical = this.position.column == newPosition.column;
        boolean diagonal = Math.abs(this.position.row - newPosition.row)
                         == Math.abs(this.position.column - newPosition.column);

        return horizontal || vertical || diagonal;
    }
}
