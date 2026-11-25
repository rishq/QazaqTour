package defpackage;

import com.alltrails.alltrails.R;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class j5x implements k5x {
    public final String a;
    public final String b;

    public j5x(String str, String str2) {
        str.getClass();
        this.a = str;
        this.b = str2;
    }

    @Override // defpackage.k5x
    public final String a(rk5 rk5Var) {
        wce wceVar = (wce) rk5Var;
        wceVar.F0(293404573);
        String strC0 = uq50.c0(R.string.stat_value_with_unit, new Object[]{this.a, this.b}, wceVar);
        wceVar.w(false);
        return strC0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j5x)) {
            return false;
        }
        j5x j5xVar = (j5x) obj;
        return Intrinsics.f(this.a, j5xVar.a) && this.b.equals(j5xVar.b);
    }

    @Override // defpackage.k5x
    public final Integer getLabel() {
        return Integer.valueOf(R.string.stat_value_with_unit);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return u.k("WithUnit(text=", this.a, ", unit=", this.b, ")");
    }
}
