package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class vxv {
    public final sn6 a;
    public final sn6 b;
    public final sn6 c;

    public vxv(sn6 sn6Var, sn6 sn6Var2, sn6 sn6Var3) {
        this.a = sn6Var;
        this.b = sn6Var2;
        this.c = sn6Var3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vxv)) {
            return false;
        }
        vxv vxvVar = (vxv) obj;
        return Intrinsics.f(this.a, vxvVar.a) && Intrinsics.f(this.b, vxvVar.b) && Intrinsics.f(this.c, vxvVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "Shapes(small=" + this.a + ", medium=" + this.b + ", large=" + this.c + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
