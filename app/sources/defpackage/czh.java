package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class czh extends n7l implements xr9 {
    public fzh p;

    @Override // defpackage.n7l
    public final void U0() {
        this.p.j = this;
    }

    @Override // defpackage.n7l
    public final void V0() {
        this.p.h();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof czh) && Intrinsics.f(this.p, ((czh) obj).p);
    }

    @Override // defpackage.xr9
    public final void f(dvh dvhVar) {
        m74 m74Var = dvhVar.b;
        ArrayList arrayList = this.p.i;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            zyh zyhVar = (zyh) arrayList.get(i);
            m4f m4fVar = zyhVar.n;
            if (m4fVar != null) {
                long j = zyhVar.m;
                long j2 = m4fVar.t;
                float f = ((int) (j >> 32)) - ((int) (j2 >> 32));
                float f2 = ((int) (j & 4294967295L)) - ((int) (4294967295L & j2));
                ((s0f) m74Var.c.b).C(f, f2);
                try {
                    khg.e0(dvhVar, m4fVar);
                    ((s0f) m74Var.c.b).C(-f, -f2);
                } catch (Throwable th) {
                    ((s0f) m74Var.c.b).C(-f, -f2);
                    throw th;
                }
            }
        }
        dvhVar.a();
    }

    public final int hashCode() {
        return this.p.hashCode();
    }

    public final String toString() {
        return "DisplayingDisappearingItemsNode(animator=" + this.p + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
