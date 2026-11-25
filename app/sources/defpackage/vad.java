package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class vad implements Comparable {
    public int b;
    public int c;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        vad vadVar = (vad) obj;
        int i = this.c;
        int i2 = vadVar.c;
        return i != i2 ? i - i2 : this.b - vadVar.b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Order{order=");
        sb.append(this.c);
        sb.append(", index=");
        return rr4.p(sb, this.b, CoreConstants.CURLY_RIGHT);
    }
}
