package defpackage;

import java.io.Serializable;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class f14 {
    public final Object[] a;
    public final Object b;
    public final String c;

    public f14(Object[] objArr, Serializable serializable, String str) {
        this.a = objArr;
        this.b = serializable;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !f14.class.equals(obj.getClass())) {
            return false;
        }
        f14 f14Var = (f14) obj;
        return Intrinsics.f(f14Var.c, this.c) && Arrays.equals(f14Var.a, this.a) && Intrinsics.f(f14Var.b, this.b);
    }

    public final int hashCode() {
        int iHashCode = Arrays.hashCode(this.a) * 31;
        String str = this.c;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        Object obj = this.b;
        return iHashCode2 + (obj != null ? obj.hashCode() : 0);
    }
}
