package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class dv30 implements b140 {
    public final boolean b;

    public dv30(Boolean bool) {
        if (bool == null) {
            this.b = false;
        } else {
            this.b = bool.booleanValue();
        }
    }

    @Override // defpackage.b140
    public final Double c() {
        return Double.valueOf(this.b ? 1.0d : 0.0d);
    }

    @Override // defpackage.b140
    public final String d() {
        return Boolean.toString(this.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof dv30) && this.b == ((dv30) obj).b;
    }

    @Override // defpackage.b140
    public final b140 f(String str, gi40 gi40Var, ArrayList arrayList) {
        boolean zEquals = "toString".equals(str);
        boolean z = this.b;
        if (zEquals) {
            return new j240(Boolean.toString(z));
        }
        k530.l(fbu.j(Boolean.toString(z), ".", str, " is not a function."));
        return null;
    }

    @Override // defpackage.b140
    public final Iterator h() {
        return null;
    }

    public final int hashCode() {
        return Boolean.valueOf(this.b).hashCode();
    }

    @Override // defpackage.b140
    public final b140 i() {
        return new dv30(Boolean.valueOf(this.b));
    }

    @Override // defpackage.b140
    public final Boolean k() {
        return Boolean.valueOf(this.b);
    }

    public final String toString() {
        return String.valueOf(this.b);
    }
}
