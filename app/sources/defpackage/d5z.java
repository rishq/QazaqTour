package defpackage;

import com.alltrails.shared.tooltips.domain.Tooltip;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class d5z {
    public final Tooltip a;
    public final boolean b;
    public final boolean c;
    public final boolean d;

    public d5z(Tooltip tooltip, boolean z, boolean z2, boolean z3) {
        tooltip.getClass();
        this.a = tooltip;
        this.b = z;
        this.c = z2;
        this.d = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d5z)) {
            return false;
        }
        d5z d5zVar = (d5z) obj;
        return Intrinsics.f(this.a, d5zVar.a) && this.b == d5zVar.b && this.c == d5zVar.c && this.d == d5zVar.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + jg3.b(jg3.b(this.a.hashCode() * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TooltipEligibilityState(tooltip=");
        sb.append(this.a);
        sb.append(", isEligibleFromPrefs=");
        sb.append(this.b);
        sb.append(", isEligibleFromUserProperties=");
        return rr4.m(", isEligibleFromXps=", ")", sb, this.c, this.d);
    }
}
