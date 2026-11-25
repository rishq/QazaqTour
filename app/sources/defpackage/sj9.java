package defpackage;

import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class sj9 extends vzc {
    public final boolean c;
    public int d;

    public sj9(boolean z, Integer num) {
        super("DistanceAwayFilterField", R.string.rating);
        this.c = z;
        this.d = num != null ? num.intValue() : d();
    }

    public final int d() {
        return this.c ? 7 : 6;
    }
}
