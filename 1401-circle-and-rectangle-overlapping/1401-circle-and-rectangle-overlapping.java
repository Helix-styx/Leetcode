class Solution {
    public boolean checkOverlap(int radius, int xCenter, int yCenter, int x1, int y1, int x2, int y2) {
        if(x1<xCenter && xCenter<x2 && y1<yCenter && yCenter<y2) return true;
        int cx = Math.min(Math.max(xCenter,x1),x2);
        int cy = Math.min(Math.max(yCenter,y1),y2);

        int dx = cx-xCenter;
        int dy = cy-yCenter;

        int sqdist = dx*dx+dy*dy;

        if(sqdist>radius*radius) return false;
        else return true;
    }
}