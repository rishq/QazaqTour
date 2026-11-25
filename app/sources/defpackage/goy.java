package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class goy {
    public final String a;
    public String b;
    public boolean c = false;
    public m2p d = null;

    public goy(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof goy)) {
            return false;
        }
        goy goyVar = (goy) obj;
        return Intrinsics.f(this.a, goyVar.a) && Intrinsics.f(this.b, goyVar.b) && this.c == goyVar.c && Intrinsics.f(this.d, goyVar.d);
    }

    public final int hashCode() {
        int iB = jg3.b(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        m2p m2pVar = this.d;
        return iB + (m2pVar == null ? 0 : m2pVar.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextSubstitution(layoutCache=");
        sb.append(this.d);
        sb.append(", isShowingSubstitution=");
        return fbu.n(sb, this.c, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
