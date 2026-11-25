package defpackage;

import java.util.Collection;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class u69 extends iyi {
    public final /* synthetic */ zta a;
    public final /* synthetic */ LinkedHashSet b;
    public final /* synthetic */ boolean c;

    public u69(zta ztaVar, LinkedHashSet linkedHashSet, boolean z) {
        this.a = ztaVar;
        this.b = linkedHashSet;
        this.c = z;
    }

    public static /* synthetic */ void T(int i) {
        Object[] objArr = new Object[3];
        if (i == 1) {
            objArr[0] = "fromSuper";
        } else if (i == 2) {
            objArr[0] = "fromCurrent";
        } else if (i == 3) {
            objArr[0] = "member";
        } else if (i != 4) {
            objArr[0] = "fakeOverride";
        } else {
            objArr[0] = "overridden";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils$1";
        if (i == 1 || i == 2) {
            objArr[2] = "conflict";
        } else if (i == 3 || i == 4) {
            objArr[2] = "setOverriddenDescriptors";
        } else {
            objArr[2] = "addFakeOverride";
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    @Override // defpackage.iyi
    public final void I(fw3 fw3Var, Collection collection) {
        if (fw3Var == null) {
            T(3);
            throw null;
        }
        if (!this.c || fw3Var.b() == ew3.FAKE_OVERRIDE) {
            fw3Var.Y(collection);
        }
    }

    @Override // defpackage.iyi
    public final void m(fw3 fw3Var) {
        if (fw3Var == null) {
            T(0);
            throw null;
        }
        rqo.r(fw3Var, new c1(this, (byte) 10));
        this.b.add(fw3Var);
    }
}
