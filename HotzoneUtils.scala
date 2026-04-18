package cse511

object HotzoneUtils {

  def ST_Contains(rectangleString: String, pointString: String ): Boolean = {
    val rect = rectangleString.split(",").map(_.trim.toDouble)
    val point = pointString.split(",").map(_.trim.toDouble)

    val x1 = Math.min(rect(0), rect(2))
    val x2 = Math.max(rect(0), rect(2))
    val y1 = Math.min(rect(1), rect(3))
    val y2 = Math.max(rect(1), rect(3))

    val px = point(0)
    val py = point(1)

    px >= x1 && px <= x2 && py >= y1 && py <= y2
  }
}
