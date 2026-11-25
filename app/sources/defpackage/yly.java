package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class yly {
    public static final yly c = new yly(roy.g(0), roy.g(0));
    public final long a;
    public final long b;

    public yly(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yly)) {
            return false;
        }
        yly ylyVar = (yly) obj;
        return qoy.a(this.a, ylyVar.a) && qoy.a(this.b, ylyVar.b);
    }

    public final int hashCode() {
        soy[] soyVarArr = qoy.b;
        return Long.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "TextIndent(firstLine=" + ((Object) qoy.d(this.a)) + ", restLine=" + ((Object) qoy.d(this.b)) + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
