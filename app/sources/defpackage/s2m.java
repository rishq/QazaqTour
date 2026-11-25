package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class s2m {
    public final boolean a;
    public final f3r b;
    public final maw c;

    public s2m(boolean z, f3r f3rVar, maw mawVar) {
        f3rVar.getClass();
        mawVar.getClass();
        this.a = z;
        this.b = f3rVar;
        this.c = mawVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s2m)) {
            return false;
        }
        s2m s2mVar = (s2m) obj;
        return this.a == s2mVar.a && Intrinsics.f(this.b, s2mVar.b) && Intrinsics.f(this.c, s2mVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (Boolean.hashCode(this.a) * 31)) * 31);
    }

    public final String toString() {
        return "UpsellInputs(hasAnyAccess=" + this.a + ", upsellState=" + this.b + ", payload=" + this.c + ")";
    }
}
