package defpackage;

import android.util.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lsq extends Pair {
    public lsq(Integer num, Integer num2) {
        super(num, num2);
    }

    @Override // android.util.Pair
    public final boolean equals(Object obj) {
        if (!(obj instanceof lsq)) {
            return false;
        }
        lsq lsqVar = (lsq) obj;
        if (((Integer) ((Pair) this).first).equals(((Pair) lsqVar).first) && ((Integer) ((Pair) this).second).equals(((Pair) lsqVar).second)) {
            return true;
        }
        return ((Integer) ((Pair) this).first).equals(((Pair) lsqVar).second) && ((Integer) ((Pair) this).second).equals(((Pair) lsqVar).first);
    }
}
