package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class k46 implements i4e, Function0 {
    public final /* synthetic */ a5 b;

    public k46(a5 a5Var) {
        this.b = a5Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof k46) {
            return Intrinsics.f(getFunctionDelegate(), ((i4e) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // defpackage.i4e
    public final b4e getFunctionDelegate() {
        return new v4e(0, this.b, a5.class, "refresh", "refresh()V", 0);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.b.B();
        return Unit.a;
    }
}
