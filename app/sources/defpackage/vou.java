package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vou {
    public final qou a;
    public final xty b;
    public final boolean c;

    public vou(qou qouVar, xty xtyVar, boolean z) {
        qouVar.getClass();
        this.a = qouVar;
        this.b = xtyVar;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vou)) {
            return false;
        }
        vou vouVar = (vou) obj;
        return Intrinsics.f(this.a, vouVar.a) && Intrinsics.f(this.b, vouVar.b) && this.c == vouVar.c;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2 = this.a.hashCode() * 31;
        xty xtyVar = this.b;
        if (xtyVar == null) {
            iHashCode = 0;
        } else {
            long j = xtyVar.a;
            vu9 vu9Var = wu9.c;
            iHashCode = Long.hashCode(j);
        }
        return Boolean.hashCode(this.c) + ((iHashCode2 + iHashCode) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SavedSearchItem(entity=");
        sb.append(this.a);
        sb.append(", savedAt=");
        sb.append(this.b);
        sb.append(", confirmedDownloaded=");
        return u.m(")", sb, this.c);
    }

    public /* synthetic */ vou(qou qouVar, xty xtyVar, int i) {
        this(qouVar, (i & 2) != 0 ? null : xtyVar, false);
    }
}
