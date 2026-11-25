package defpackage;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ayl extends f0m {
    public final long b;
    public final Context c;
    public final boolean d;
    public final boolean e;

    public ayl(long j, Context context, boolean z, boolean z2) {
        this.b = j;
        this.c = context;
        this.d = z;
        this.e = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ayl)) {
            return false;
        }
        ayl aylVar = (ayl) obj;
        return this.b == aylVar.b && Intrinsics.f(this.c, aylVar.c) && this.d == aylVar.d && this.e == aylVar.e;
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.b) * 31;
        Context context = this.c;
        return Boolean.hashCode(this.e) + jg3.b((iHashCode + (context == null ? 0 : context.hashCode())) * 31, 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OnMapSelected(mapLocalId=");
        sb.append(this.b);
        sb.append(", context=");
        sb.append(this.c);
        hza.k(", isInitialContentLoad=", ", requestSheetState=", sb, this.d, this.e);
        sb.append(")");
        return sb.toString();
    }
}
