package defpackage;

import android.os.Parcelable;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class r3p implements egh {
    public static final r3p a = new r3p();
    public static final gmv b = ut3.U("kotlin.collections.List<android.os.Parcelable>", new emv[0]);

    @Override // defpackage.egh
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final List deserialize(xh8 xh8Var) {
        if (xh8Var instanceof qpu) {
            qpu qpuVar = (qpu) xh8Var;
            return x9j.K(qpuVar.c, qpuVar.e, tos.a.b(Parcelable.class));
        }
        wg3.l(nn1.t(b.a, xh8Var));
        return null;
    }

    @Override // defpackage.egh
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final void serialize(taa taaVar, List list) {
        list.getClass();
        if (!(taaVar instanceof rpu)) {
            wg3.l(nn1.w(b.a, taaVar));
        } else {
            rpu rpuVar = (rpu) taaVar;
            waj.d0(rpuVar.u, rpuVar.w, list);
        }
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return b;
    }
}
