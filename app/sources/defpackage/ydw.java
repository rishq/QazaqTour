package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@lmv
public final class ydw extends dew {
    public static final xdw Companion = new xdw();
    public static final xvh[] f = {null, null, myh.a(f2i.PUBLICATION, new kqv(22)), null};
    public final pz0 b;
    public final boolean c;
    public final wyu d;
    public final String e;

    public /* synthetic */ ydw(int i, pz0 pz0Var, boolean z, wyu wyuVar, String str) {
        if (15 != (i & 15)) {
            waj.j0(i, 15, wdw.a.getDescriptor());
            throw null;
        }
        this.b = pz0Var;
        this.c = z;
        this.d = wyuVar;
        this.e = str;
    }

    @Override // defpackage.dew
    public final wyu a() {
        return this.d;
    }

    @Override // defpackage.dew
    public final boolean b() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ydw)) {
            return false;
        }
        ydw ydwVar = (ydw) obj;
        return Intrinsics.f(this.b, ydwVar.b) && this.c == ydwVar.c && Intrinsics.f(this.d, ydwVar.d) && Intrinsics.f(this.e, ydwVar.e);
    }

    public final int hashCode() {
        pz0 pz0Var = this.b;
        return this.e.hashCode() + ((this.d.hashCode() + jg3.b((pz0Var == null ? 0 : pz0Var.hashCode()) * 31, 31, this.c)) * 31);
    }

    public final String toString() {
        return "ByUrl(analyticsPost=" + this.b + ", showKeyboard=" + this.c + ", initialScrollPosition=" + this.d + ", postUrl=" + this.e + ")";
    }

    public ydw(pz0 pz0Var, boolean z, wyu wyuVar, String str) {
        wyuVar.getClass();
        str.getClass();
        this.b = pz0Var;
        this.c = z;
        this.d = wyuVar;
        this.e = str;
    }
}
