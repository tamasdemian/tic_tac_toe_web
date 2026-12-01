import scala.util.Random
import scala.util.boundary, boundary.break

// A perfect strategy can prevent losing, ruining the user experiance of the counterparty.
// Dummy strategy looks ahead 1 step only to decide

object DummyStrategy:
  def next(board: Board, me: Player): Option[Int] =
    val noneIndices = board.zipWithIndex.collect { case (None, idx) => idx }
    if noneIndices.isEmpty then return None
    else
      boundary:
        for (idx <- noneIndices)
          val board2 = board.updated(idx, Some(me))
          if GameLogic.winnerOf(board2) == Some(me) then break(Some(idx)) // to win
        for (idx <- noneIndices)
          val board2 = board.updated(idx, Some(1 - me))
          if GameLogic.winnerOf(board2) == Some(1 - me) then break(Some(idx)) // to prevent counterparty to win
        return Some(noneIndices(Random.nextInt(noneIndices.length)))
        // random step ensuring opportunity for the counterparty