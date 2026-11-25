package defpackage;

import java.util.List;
import kotlin.collections.a;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class o4e extends a0f {
    public final /* synthetic */ byte e = 0;

    public /* synthetic */ o4e(fcj fcjVar, l1 l1Var) {
        super(fcjVar, l1Var);
    }

    @Override // defpackage.a0f
    public final List h() {
        switch (this.e) {
            case 0:
                l4e l4eVar = (l4e) this.b;
                a5e a5eVar = l4eVar.h;
                if (Intrinsics.f(a5eVar, w4e.d)) {
                    return a.c(b0f.i(l4eVar, false));
                }
                return Intrinsics.f(a5eVar, z4e.d) ? a.c(b0f.i(l4eVar, true)) : y9a.b;
            default:
                return y9a.b;
        }
    }

    public o4e(fn4 fn4Var, fcj fcjVar) {
        super(fcjVar, fn4Var);
    }
}
