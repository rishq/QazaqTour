package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class syr {
    public static final oyr toRatingsBreakdown(List<? extends fet> list) {
        list.getClass();
        oyr oyrVar = new oyr(0, 0, 0, 0, 0, 31, null);
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            int rating = ((fet) it.next()).getRating();
            if (rating == 1) {
                oyrVar.setOneStar(oyrVar.getOneStar() + 1);
            } else if (rating == 2) {
                oyrVar.setTwoStar(oyrVar.getTwoStar() + 1);
            } else if (rating == 3) {
                oyrVar.setThreeStar(oyrVar.getThreeStar() + 1);
            } else if (rating == 4) {
                oyrVar.setFourStar(oyrVar.getFourStar() + 1);
            } else if (rating == 5) {
                oyrVar.setFiveStar(oyrVar.getFiveStar() + 1);
            }
        }
        return oyrVar;
    }
}
