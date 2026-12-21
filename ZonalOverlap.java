public class ZonalOverlap {
    public static void main(String[] args) {
        int x1 = -5, y1 = -5;
        int x2 = -1, y2 = -1;

        int x3 = -3, y3 = -3;
        int x4 = 3, y4 = 3;

        int overlapWidth = Math.min(x2, x4) - Math.max(x1, x3);
        int overlapHeight = Math.min(y2, y4) - Math.max(y1, y3);

        if (overlapWidth > 0 && overlapHeight > 0) {
            int overlapArea = overlapWidth * overlapHeight;
            System.out.println("Zones Overlap: Yes | Overlap Area: " + overlapArea + " sq.m");
        } else {
            System.out.println("Zones Overlap: No | Overlap Area: 0 sq.m");
        }
    }
}