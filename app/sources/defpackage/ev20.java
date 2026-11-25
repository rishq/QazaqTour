package defpackage;

import com.qazaqtour.invalid.localmunity.service.privacy.a;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ev20 {
    public final long a;
    public final String b;
    public final String c;
    public final vie d;
    public final String e;
    public final g50 f;
    public final Boolean g;
    public final boolean h;
    public final boolean i;

    public ev20(long j, String str, String str2, vie vieVar, String str3, g50 g50Var, Boolean bool, boolean z, boolean z2) {
        str.getClass();
        str3.getClass();
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = vieVar;
        this.e = str3;
        this.f = g50Var;
        this.g = bool;
        this.h = z;
        this.i = z2;
    }

    public final h50 a(h50 h50Var) {
        a.c cVar;
        k40 k40Var = h50Var.k;
        vie vieVar = this.d;
        k40 k40Var2 = vieVar != null ? new k40(k40Var.a, vieVar) : k40Var;
        String str = this.b;
        str.getClass();
        String str2 = this.e;
        str2.getClass();
        Boolean bool = this.g;
        if (bool != null) {
            cVar = bool.booleanValue() ? a.Companion.getPUBLIC() : a.Companion.getONLY_ME();
        } else {
            cVar = null;
        }
        a.c cVar2 = cVar;
        String str3 = this.c;
        return h50.a(h50Var, 0L, 0L, str, str2, str, str3, str2, str3, 0, k40Var2, this.f, cVar2, this.h, true, 82439);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ev20)) {
            return false;
        }
        ev20 ev20Var = (ev20) obj;
        return d50.b(this.a, ev20Var.a) && Intrinsics.f(this.b, ev20Var.b) && this.c.equals(ev20Var.c) && Intrinsics.f(this.d, ev20Var.d) && Intrinsics.f(this.e, ev20Var.e) && this.f == ev20Var.f && Intrinsics.f(this.g, ev20Var.g) && this.h == ev20Var.h && this.i == ev20Var.i;
    }

    public final int hashCode() {
        int iA = fbu.a(fbu.a(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c);
        vie vieVar = this.d;
        int iA2 = fbu.a((iA + (vieVar == null ? 0 : vieVar.hashCode())) * 31, 31, this.e);
        g50 g50Var = this.f;
        int iHashCode = (iA2 + (g50Var == null ? 0 : g50Var.hashCode())) * 31;
        Boolean bool = this.g;
        return Boolean.hashCode(this.i) + jg3.b((iHashCode + (bool != null ? bool.hashCode() : 0)) * 31, 31, this.h);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("WaypointUpdateData(updatingWaypointId=", d50.c(this.a), ", newName=", this.b, ", newDescription=");
        sbW.append(this.c);
        sbW.append(", newCoordinate=");
        sbW.append(this.d);
        sbW.append(", waypointLocale=");
        sbW.append(this.e);
        sbW.append(", newWaypointCategory=");
        sbW.append(this.f);
        sbW.append(", isPublic=");
        sbW.append(this.g);
        sbW.append(", isGlobal=");
        sbW.append(this.h);
        sbW.append(", hasCustomName=");
        return u.m(")", sbW, this.i);
    }
}
