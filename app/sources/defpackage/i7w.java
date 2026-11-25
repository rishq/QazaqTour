package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class i7w {
    public final aub a;
    public final boolean b;
    public final boolean c;

    public i7w(aub aubVar, boolean z, boolean z2) {
        this.a = aubVar;
        this.b = z;
        this.c = z2;
    }

    public static i7w a(i7w i7wVar, aub aubVar, boolean z, boolean z2, int i) {
        if ((i & 1) != 0) {
            aubVar = i7wVar.a;
        }
        if ((i & 2) != 0) {
            z = i7wVar.b;
        }
        if ((i & 4) != 0) {
            z2 = i7wVar.c;
        }
        i7wVar.getClass();
        return new i7w(aubVar, z, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i7w)) {
            return false;
        }
        i7w i7wVar = (i7w) obj;
        return Intrinsics.f(this.a, i7wVar.a) && this.b == i7wVar.b && this.c == i7wVar.c;
    }

    public final int hashCode() {
        aub aubVar = this.a;
        return Boolean.hashCode(this.c) + jg3.b((aubVar == null ? 0 : aubVar.hashCode()) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SheetStatesInputs(results=");
        sb.append(this.a);
        sb.append(", isInMoreMapMode=");
        sb.append(this.b);
        sb.append(", isTrailSelected=");
        return u.m(")", sb, this.c);
    }
}
