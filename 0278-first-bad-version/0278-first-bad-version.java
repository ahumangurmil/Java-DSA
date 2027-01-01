

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int hi=1;
        int lol=n;
        while(hi<lol){
            int louder=hi+(lol-hi)/2;
            if(isBadVersion(louder))
            lol=louder;
            else
            hi=louder+1;
        }
        return lol;
    }
}