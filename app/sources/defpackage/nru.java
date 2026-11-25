package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nru {
    public final bpy a;
    public final mru b;
    public final boolean c;

    public nru(bpy bpyVar, mru mruVar, boolean z) {
        mruVar.getClass();
        this.a = bpyVar;
        this.b = mruVar;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nru)) {
            return false;
        }
        nru nruVar = (nru) obj;
        return Intrinsics.f(this.a, nruVar.a) && this.b == nruVar.b && this.c == nruVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + ((this.b.hashCode() + (Integer.hashCode(this.a.a) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Cta(text=");
        sb.append(this.a);
        sb.append(", action=");
        sb.append(this.b);
        sb.append(", isEnabled=");
        return u.m(")", sb, this.c);
    }
}
