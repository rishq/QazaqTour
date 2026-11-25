package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class dgv {
    public final ehf a;
    public final long b;
    public final cgv c;
    public final boolean d;

    public dgv(ehf ehfVar, long j, cgv cgvVar, boolean z) {
        this.a = ehfVar;
        this.b = j;
        this.c = cgvVar;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dgv)) {
            return false;
        }
        dgv dgvVar = (dgv) obj;
        return this.a == dgvVar.a && z1o.d(this.b, dgvVar.b) && this.c == dgvVar.c && this.d == dgvVar.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + ((this.c.hashCode() + u.b(this.a.hashCode() * 31, 31, this.b)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SelectionHandleInfo(handle=");
        sb.append(this.a);
        sb.append(", position=");
        sb.append((Object) z1o.k(this.b));
        sb.append(", anchor=");
        sb.append(this.c);
        sb.append(", visible=");
        return fbu.n(sb, this.d, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
