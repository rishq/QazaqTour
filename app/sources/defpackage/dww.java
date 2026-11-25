package defpackage;

import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class dww implements egh {
    public static final dww a = new dww();
    public static final gmv b = ut3.U("android.util.SparseArray<android.os.Parcelable>", new emv[0]);

    @Override // defpackage.egh
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final SparseArray deserialize(xh8 xh8Var) {
        if (!(xh8Var instanceof qpu)) {
            wg3.l(nn1.t(b.a, xh8Var));
            return null;
        }
        qpu qpuVar = (qpu) xh8Var;
        Bundle bundle = qpuVar.c;
        String str = qpuVar.e;
        ceh cehVarB = tos.a.b(Parcelable.class);
        str.getClass();
        SparseArray sparseArrayL = Build.VERSION.SDK_INT >= 34 ? q6c.l(bundle, str, vbh.E(cehVarB)) : bundle.getSparseParcelableArray(str);
        if (sparseArrayL != null) {
            return sparseArrayL;
        }
        baj.X(str);
        throw null;
    }

    @Override // defpackage.egh
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final void serialize(taa taaVar, SparseArray sparseArray) {
        sparseArray.getClass();
        if (!(taaVar instanceof rpu)) {
            wg3.l(nn1.w(b.a, taaVar));
            return;
        }
        rpu rpuVar = (rpu) taaVar;
        Bundle bundle = rpuVar.u;
        String str = rpuVar.w;
        str.getClass();
        bundle.putSparseParcelableArray(str, sparseArray);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return b;
    }
}
