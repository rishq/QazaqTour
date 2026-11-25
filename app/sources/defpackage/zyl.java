package defpackage;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zyl extends f0m {
    public final t60 b;
    public final b40.c c;
    public final Context d;
    public final boolean e;
    public final boolean f;

    public zyl(t60 t60Var, b40.c cVar, Context context, boolean z, boolean z2) {
        t60Var.getClass();
        this.b = t60Var;
        this.c = cVar;
        this.d = context;
        this.e = z;
        this.f = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zyl)) {
            return false;
        }
        zyl zylVar = (zyl) obj;
        return Intrinsics.f(this.b, zylVar.b) && Intrinsics.f(this.c, zylVar.c) && Intrinsics.f(this.d, zylVar.d) && this.e == zylVar.e && this.f == zylVar.f;
    }

    public final int hashCode() {
        int iHashCode = this.b.hashCode() * 31;
        b40.c cVar = this.c;
        int iM33hashCodeimpl = (iHashCode + (cVar == null ? 0 : b40.c.m33hashCodeimpl(cVar.m35unboximpl()))) * 31;
        Context context = this.d;
        return Boolean.hashCode(this.f) + jg3.b((iM33hashCodeimpl + (context != null ? context.hashCode() : 0)) * 31, 31, this.e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OnTrailSelected(trail=");
        sb.append(this.b);
        sb.append(", mapLocalId=");
        sb.append(this.c);
        sb.append(", context=");
        sb.append(this.d);
        sb.append(", isInitialContentLoad=");
        sb.append(this.e);
        sb.append(", requestSheetState=");
        return u.m(")", sb, this.f);
    }
}
