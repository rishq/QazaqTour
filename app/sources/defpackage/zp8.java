package defpackage;

import android.os.Bundle;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class zp8 implements egh {
    public static final zp8 b = new zp8();
    public final gmv a = ut3.U("android.os.Parcelable", new emv[0]);

    @Override // defpackage.egh
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Parcelable deserialize(xh8 xh8Var) {
        if (!(xh8Var instanceof qpu)) {
            wg3.l(nn1.t(this.a.a, xh8Var));
            return null;
        }
        qpu qpuVar = (qpu) xh8Var;
        Bundle bundle = qpuVar.c;
        String str = qpuVar.e;
        ceh cehVarB = tos.a.b(Parcelable.class);
        str.getClass();
        Parcelable parcelable = (Parcelable) oo3.L(bundle, str, vbh.E(cehVarB));
        if (parcelable != null) {
            return parcelable;
        }
        baj.X(str);
        throw null;
    }

    @Override // defpackage.egh
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final void serialize(taa taaVar, Parcelable parcelable) {
        parcelable.getClass();
        if (!(taaVar instanceof rpu)) {
            wg3.l(nn1.w(this.a.a, taaVar));
            return;
        }
        rpu rpuVar = (rpu) taaVar;
        Bundle bundle = rpuVar.u;
        String str = rpuVar.w;
        str.getClass();
        parcelable.getClass();
        bundle.putParcelable(str, parcelable);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return this.a;
    }
}
