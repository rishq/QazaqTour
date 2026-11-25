package defpackage;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class kl7 {
    public static final kl7 h;
    public final tfg a;
    public final Map b;
    public final gl7 c;
    public final boolean d;
    public final i1r e;
    public final int f;
    public final List g;

    static {
        tfg tfgVarH = isg.H(new gl7[0]);
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        h = new kl7(tfgVarH, aaaVar, bl7.f, false, null);
    }

    public kl7(tfg tfgVar, Map map, gl7 gl7Var, boolean z, i1r i1rVar) {
        gl7Var.getClass();
        this.a = tfgVar;
        this.b = map;
        this.c = gl7Var;
        this.d = z;
        this.e = i1rVar;
        this.f = tfgVar.b.size() + (z ? 1 : 0);
        this.g = CollectionsKt.v0(tfgVar);
    }

    public static kl7 a(kl7 kl7Var, tfg tfgVar, LinkedHashMap linkedHashMap, gl7 gl7Var, boolean z, i1r i1rVar, int i) {
        if ((i & 1) != 0) {
            tfgVar = kl7Var.a;
        }
        tfg tfgVar2 = tfgVar;
        Map map = linkedHashMap;
        if ((i & 2) != 0) {
            map = kl7Var.b;
        }
        Map map2 = map;
        if ((i & 4) != 0) {
            gl7Var = kl7Var.c;
        }
        gl7 gl7Var2 = gl7Var;
        if ((i & 8) != 0) {
            z = kl7Var.d;
        }
        boolean z2 = z;
        if ((i & 16) != 0) {
            i1rVar = kl7Var.e;
        }
        kl7Var.getClass();
        gl7Var2.getClass();
        return new kl7(tfgVar2, map2, gl7Var2, z2, i1rVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kl7)) {
            return false;
        }
        kl7 kl7Var = (kl7) obj;
        return this.a.equals(kl7Var.a) && this.b.equals(kl7Var.b) && Intrinsics.f(this.c, kl7Var.c) && this.d == kl7Var.d && this.e == kl7Var.e;
    }

    public final int hashCode() {
        int iB = jg3.b((this.c.hashCode() + yjx.a(this.a.b.hashCode() * 31, 31, this.b)) * 31, 31, this.d);
        i1r i1rVar = this.e;
        return iB + (i1rVar == null ? 0 : i1rVar.hashCode());
    }

    public final String toString() {
        return "CustomRouteEditorToastViewState(toasts=" + this.a + ", visibleToasts=" + this.b + ", stickyToast=" + this.c + ", isStickyToastVisible=" + this.d + ", userTierBadge=" + this.e + ")";
    }
}
