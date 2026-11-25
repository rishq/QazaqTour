package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class hhw {
    public final hb1 a;
    public long b;

    public hhw(hb1 hb1Var, long j) {
        this.a = hb1Var;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof hhw) {
            hhw hhwVar = (hhw) obj;
            if (this.a == hhwVar.a && uug.a(this.b, hhwVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "AnimData(anim=" + this.a + ", startSize=" + ((Object) uug.b(this.b)) + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
