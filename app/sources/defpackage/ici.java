package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ici implements jci {
    public final ufx a;

    public ici(ufx ufxVar) {
        ufxVar.getClass();
        this.a = ufxVar;
    }

    @Override // defpackage.jci
    public final yl3 a(rk5 rk5Var) {
        wce wceVar = (wce) rk5Var;
        wceVar.F0(-325870709);
        wrw wrwVar = new wrw(this.a.a(wceVar, 0).a);
        wceVar.w(false);
        return wrwVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ici) && Intrinsics.f(this.a, ((ici) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Color(color=" + this.a + ")";
    }
}
