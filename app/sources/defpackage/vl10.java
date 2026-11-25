package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vl10 implements xm10 {
    public final onx a;
    public final List b;

    public vl10(onx onxVar, List list) {
        onxVar.getClass();
        list.getClass();
        this.a = onxVar;
        this.b = list;
    }

    @Override // defpackage.xm10
    public final boolean e() {
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vl10)) {
            return false;
        }
        vl10 vl10Var = (vl10) obj;
        return Intrinsics.f(this.a, vl10Var.a) && Intrinsics.f(this.b, vl10Var.b);
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + fbu.b(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return "Header(selectedTier=" + this.a + ", availableTiers=" + this.b + ", useDefaultSpacer=false)";
    }
}
