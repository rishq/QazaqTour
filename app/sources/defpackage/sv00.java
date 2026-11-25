package defpackage;

import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class sv00 implements tv00 {
    public final dv00 a;
    public final oiu b;
    public final boolean c;
    public final Set d;

    public sv00(dv00 dv00Var, oiu oiuVar, boolean z, Set set) {
        dv00Var.getClass();
        set.getClass();
        this.a = dv00Var;
        this.b = oiuVar;
        this.c = z;
        this.d = set;
    }

    public static sv00 a(sv00 sv00Var, oiu oiuVar, boolean z, LinkedHashSet linkedHashSet, int i) {
        dv00 dv00Var = sv00Var.a;
        if ((i & 2) != 0) {
            oiuVar = sv00Var.b;
        }
        if ((i & 4) != 0) {
            z = sv00Var.c;
        }
        Set set = linkedHashSet;
        if ((i & 8) != 0) {
            set = sv00Var.d;
        }
        sv00Var.getClass();
        dv00Var.getClass();
        set.getClass();
        return new sv00(dv00Var, oiuVar, z, set);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sv00)) {
            return false;
        }
        sv00 sv00Var = (sv00) obj;
        return Intrinsics.f(this.a, sv00Var.a) && Intrinsics.f(this.b, sv00Var.b) && this.c == sv00Var.c && Intrinsics.f(this.d, sv00Var.d);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        oiu oiuVar = this.b;
        return this.d.hashCode() + jg3.b((iHashCode + (oiuVar == null ? 0 : oiuVar.hashCode())) * 31, 31, this.c);
    }

    public final String toString() {
        return "Ready(itinerary=" + this.a + ", saveToListToast=" + this.b + ", isSavedToList=" + this.c + ", expandedCompletedTrailIds=" + this.d + ")";
    }
}
