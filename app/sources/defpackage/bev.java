package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class bev {
    public final long a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final eny f;

    public bev(long j, int i, int i2, int i3, int i4, eny enyVar) {
        this.a = j;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = enyVar;
    }

    public final kfv a(int i) {
        return new kfv(ghj.K(this.f, i), i, this.a);
    }

    public final fz6 b() {
        int i = this.c;
        int i2 = this.d;
        if (i < i2) {
            return fz6.NOT_CROSSED;
        }
        return i > i2 ? fz6.CROSSED : fz6.COLLAPSED;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SelectionInfo(id=");
        sb.append(this.a);
        sb.append(", range=(");
        int i = this.c;
        sb.append(i);
        sb.append(CoreConstants.DASH_CHAR);
        eny enyVar = this.f;
        sb.append(ghj.K(enyVar, i));
        sb.append(',');
        int i2 = this.d;
        sb.append(i2);
        sb.append(CoreConstants.DASH_CHAR);
        sb.append(ghj.K(enyVar, i2));
        sb.append("), prevOffset=");
        return rr4.p(sb, this.e, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
