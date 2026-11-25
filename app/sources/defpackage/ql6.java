package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ql6 implements rl6 {
    public final isb a;

    public ql6(isb isbVar) {
        isbVar.getClass();
        this.a = isbVar;
    }

    @Override // defpackage.rl6
    public final vie a() {
        isb isbVar = this.a;
        csb csbVar = isbVar.e;
        if (csbVar == null) {
            csbVar = isbVar.d;
        }
        return new vie(csbVar.a, csbVar.b, (n3l) null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ql6) && Intrinsics.f(this.a, ((ql6) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "VerifiedTrail(trail=" + this.a + ")";
    }
}
