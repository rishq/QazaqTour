package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class nau {
    public static final jau Companion = new jau();
    public final String a;
    public final hau b;
    public final mau c;

    public /* synthetic */ nau(int i, String str, hau hauVar, mau mauVar) {
        if (7 != (i & 7)) {
            waj.j0(i, 7, iau.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = hauVar;
        this.c = mauVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nau)) {
            return false;
        }
        nau nauVar = (nau) obj;
        return Intrinsics.f(this.a, nauVar.a) && Intrinsics.f(this.b, nauVar.b) && Intrinsics.f(this.c, nauVar.c);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        mau mauVar = this.c;
        return iHashCode + (mauVar == null ? 0 : mauVar.hashCode());
    }

    public final String toString() {
        return "RouteMetadataResponseApiModel(smoothedElevations=" + this.a + ", metadata=" + this.b + ", location=" + this.c + ")";
    }
}
