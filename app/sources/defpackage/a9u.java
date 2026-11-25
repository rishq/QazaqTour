package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class a9u {
    public static final z8u Companion = new z8u();
    public static final xvh[] d = {myh.a(f2i.PUBLICATION, new o4u(11)), null, null};
    public final tov a;
    public final String b;
    public final eov c;

    public /* synthetic */ a9u(int i, tov tovVar, String str, eov eovVar) {
        if (7 != (i & 7)) {
            waj.j0(i, 7, y8u.a.getDescriptor());
            throw null;
        }
        this.a = tovVar;
        this.b = str;
        this.c = eovVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a9u)) {
            return false;
        }
        a9u a9uVar = (a9u) obj;
        return this.a == a9uVar.a && Intrinsics.f(this.b, a9uVar.b) && this.c == a9uVar.c;
    }

    public final int hashCode() {
        tov tovVar = this.a;
        return this.c.hashCode() + fbu.a((tovVar == null ? 0 : tovVar.hashCode()) * 31, 31, this.b);
    }

    public final String toString() {
        return "RoutingType(routingMode=" + this.a + ", name=" + this.b + ", defaultActivityUid=" + this.c + ")";
    }
}
