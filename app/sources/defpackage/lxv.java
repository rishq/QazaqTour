package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class lxv implements xg6 {
    public final String a;
    public final int b;
    public final ib1 c;
    public final boolean d;

    public lxv(String str, int i, ib1 ib1Var, boolean z) {
        this.a = str;
        this.b = i;
        this.c = ib1Var;
        this.d = z;
    }

    @Override // defpackage.xg6
    public final ja6 a(ylj yljVar, elj eljVar, v33 v33Var) {
        return new uwv(yljVar, v33Var, this);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ShapePath{name=");
        sb.append(this.a);
        sb.append(", index=");
        return rr4.p(sb, this.b, CoreConstants.CURLY_RIGHT);
    }
}
