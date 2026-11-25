package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class f330 {
    public static final e330 Companion = new e330();
    public final String a;
    public final double b;
    public final double c;
    public final List d;

    public f330(int i, String str, double d, double d2, List list) {
        if (7 != (i & 7)) {
            waj.j0(i, 7, d330.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = d;
        this.c = d2;
        if ((i & 8) == 0) {
            this.d = y9a.b;
        } else {
            this.d = list;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f330)) {
            return false;
        }
        f330 f330Var = (f330) obj;
        return Intrinsics.f(this.a, f330Var.a) && Double.compare(this.b, f330Var.b) == 0 && Double.compare(this.c, f330Var.c) == 0 && Intrinsics.f(this.d, f330Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + jg3.a(this.c, jg3.a(this.b, this.a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Temperature(day=");
        sb.append(this.a);
        sb.append(", highTemperature=");
        sb.append(this.b);
        jg3.o(sb, ", lowTemperature=", this.c, ", gradient=");
        return u.l(")", sb, this.d);
    }
}
