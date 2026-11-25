package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class jch extends u8o {
    public final String w;
    public final String x;

    public jch(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.w = str;
        this.x = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jch)) {
            return false;
        }
        jch jchVar = (jch) obj;
        return Intrinsics.f(this.w, jchVar.w) && Intrinsics.f(this.x, jchVar.x);
    }

    public final int hashCode() {
        return this.x.hashCode() + (this.w.hashCode() * 31);
    }

    @Override // defpackage.u8o
    public final String u() {
        return this.w + CoreConstants.COLON_CHAR + this.x;
    }
}
