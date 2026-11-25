package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ew2 {
    public final List a;
    public final gmu c;
    public zis b = null;
    public final int d = yhv.a.addAndGet(1);

    public ew2(List list, gmu gmuVar) {
        this.a = list;
        this.c = gmuVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ew2)) {
            return false;
        }
        ew2 ew2Var = (ew2) obj;
        return this.a.equals(ew2Var.a) && Intrinsics.f(this.b, ew2Var.b) && this.c == ew2Var.c;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        zis zisVar = this.b;
        return this.c.hashCode() + ((iHashCode + (zisVar != null ? zisVar.hashCode() : 0)) * 31);
    }
}
