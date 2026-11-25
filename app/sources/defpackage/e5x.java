package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class e5x implements k5x {
    public final String a;
    public final Integer b;

    public e5x(Integer num, String str) {
        str.getClass();
        this.a = str;
        this.b = num;
    }

    @Override // defpackage.k5x
    public final String a(rk5 rk5Var) {
        String strC0;
        wce wceVar = (wce) rk5Var;
        wceVar.F0(-1400282208);
        String str = this.a;
        Integer num = this.b;
        if (num == null) {
            wceVar.F0(1210119358);
            wceVar.w(false);
            strC0 = null;
        } else {
            wceVar.F0(1210119359);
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
        if (!(obj instanceof e5x)) {
            return false;
        }
        e5x e5xVar = (e5x) obj;
        return Intrinsics.f(this.a, e5xVar.a) && Intrinsics.f(this.b, e5xVar.b);
    }

    @Override // defpackage.k5x
    public final Integer getLabel() {
        return this.b;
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
