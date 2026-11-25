package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class f5x implements l5x {
    public final String a;
    public final Integer b;

    public f5x(Integer num, String str) {
        str.getClass();
        this.a = str;
        this.b = num;
    }

    @Override // defpackage.l5x
    public final String a(rk5 rk5Var) {
        String strC0;
        wce wceVar = (wce) rk5Var;
        wceVar.F0(1838468517);
        String str = this.a;
        Integer num = this.b;
        if (num == null) {
            wceVar.F0(392663193);
            wceVar.w(false);
            strC0 = null;
        } else {
            wceVar.F0(392663194);
            strC0 = uq50.c0(num.intValue(), new Object[]{str}, wceVar);
            wceVar.w(false);
        }
        if (strC0 != null) {
            str = strC0;
        }
        wceVar.w(false);
        return str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f5x)) {
            return false;
        }
        f5x f5xVar = (f5x) obj;
        return Intrinsics.f(this.a, f5xVar.a) && Intrinsics.f(this.b, f5xVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Integer num = this.b;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "Text(text=" + this.a + ", label=" + this.b + ")";
    }
}
