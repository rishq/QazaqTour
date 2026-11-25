package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class n2p implements rf1 {
    public final int a;
    public final int b;
    public final long c;
    public final yly d;
    public final kfq e;
    public final tbi f;
    public final int g;
    public final int h;
    public final nny i;

    public n2p(int i, int i2, long j, yly ylyVar, kfq kfqVar, tbi tbiVar, int i3, int i4, nny nnyVar) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = ylyVar;
        this.e = kfqVar;
        this.f = tbiVar;
        this.g = i3;
        this.h = i4;
        this.i = nnyVar;
        soy[] soyVarArr = qoy.b;
        if (qoy.a(j, qoy.c)) {
            return;
        }
        if (qoy.c(j) >= 0.0f) {
            return;
        }
        hmg.c("lineHeight can't be negative (" + qoy.c(j) + CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }

    public final n2p a(n2p n2pVar) {
        return n2pVar == null ? this : o2p.a(this, n2pVar.a, n2pVar.b, n2pVar.c, n2pVar.d, n2pVar.e, n2pVar.f, n2pVar.g, n2pVar.h, n2pVar.i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n2p)) {
            return false;
        }
        n2p n2pVar = (n2p) obj;
        return this.a == n2pVar.a && this.b == n2pVar.b && qoy.a(this.c, n2pVar.c) && Intrinsics.f(this.d, n2pVar.d) && Intrinsics.f(this.e, n2pVar.e) && Intrinsics.f(this.f, n2pVar.f) && this.g == n2pVar.g && this.h == n2pVar.h && Intrinsics.f(this.i, n2pVar.i);
    }

    public final int hashCode() {
        int iA = d6e.a(this.b, Integer.hashCode(this.a) * 31, 31);
        soy[] soyVarArr = qoy.b;
        int iB = u.b(iA, 31, this.c);
        yly ylyVar = this.d;
        int iHashCode = (iB + (ylyVar != null ? ylyVar.hashCode() : 0)) * 31;
        kfq kfqVar = this.e;
        int iHashCode2 = (iHashCode + (kfqVar != null ? kfqVar.hashCode() : 0)) * 31;
        tbi tbiVar = this.f;
        int iA2 = d6e.a(this.h, d6e.a(this.g, (iHashCode2 + (tbiVar != null ? tbiVar.hashCode() : 0)) * 31, 31), 31);
        nny nnyVar = this.i;
        return iA2 + (nnyVar != null ? nnyVar.hashCode() : 0);
    }

    public final String toString() {
        return "ParagraphStyle(textAlign=" + ((Object) uhy.a(this.a)) + ", textDirection=" + ((Object) yjy.a(this.b)) + ", lineHeight=" + ((Object) qoy.d(this.c)) + ", textIndent=" + this.d + ", platformStyle=" + this.e + ", lineHeightStyle=" + this.f + ", lineBreak=" + ((Object) r9i.a(this.g)) + ", hyphens=" + ((Object) y5g.a(this.h)) + ", textMotion=" + this.i + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
