package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mac {
    public final uac a;
    public final List b;
    public final t9c c;
    public final Long d;

    public mac(uac uacVar, List list, t9c t9cVar, Long l) {
        list.getClass();
        this.a = uacVar;
        this.b = list;
        this.c = t9cVar;
        this.d = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mac)) {
            return false;
        }
        mac macVar = (mac) obj;
        return Intrinsics.f(this.a, macVar.a) && Intrinsics.f(this.b, macVar.b) && Intrinsics.f(this.c, macVar.c) && Intrinsics.f(this.d, macVar.d);
    }

    public final int hashCode() {
        uac uacVar = this.a;
        int iB = fbu.b((uacVar == null ? 0 : Integer.hashCode(uacVar.a)) * 31, 31, this.b);
        t9c t9cVar = this.c;
        int iHashCode = (iB + (t9cVar == null ? 0 : t9cVar.hashCode())) * 31;
        Long l = this.d;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        return "FallFoliageParams(week=" + this.a + ", tiers=" + this.b + ", colors=" + this.c + ", sourceMaxZoom=" + this.d + ")";
    }

    public mac() {
        this(null, nac.e.a, null, null);
    }
}
