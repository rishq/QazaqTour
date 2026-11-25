package defpackage;

import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class jqu implements egh {
    public static final jqu a = new jqu();
    public static final gmv b = ut3.U("androidx.savedstate.SavedState", new emv[0]);

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        if (!(xh8Var instanceof qpu)) {
            wg3.l(nn1.t(b.a, xh8Var));
            return null;
        }
        qpu qpuVar = (qpu) xh8Var;
        boolean zF = Intrinsics.f(qpuVar.e, "");
        Bundle bundle = qpuVar.c;
        return zF ? bundle : x9j.L(bundle, qpuVar.e);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return b;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        Bundle bundle = (Bundle) obj;
        bundle.getClass();
        if (!(taaVar instanceof rpu)) {
            wg3.l(nn1.w(b.a, taaVar));
            return;
        }
        rpu rpuVar = (rpu) taaVar;
        boolean zF = Intrinsics.f(rpuVar.w, "");
        Bundle bundle2 = rpuVar.u;
        if (zF) {
            bundle2.putAll(bundle);
        } else {
            waj.e0(bundle2, rpuVar.w, bundle);
        }
    }
}
