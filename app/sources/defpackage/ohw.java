package defpackage;

import android.os.Bundle;
import android.util.SizeF;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ohw implements egh {
    public static final ohw a = new ohw();
    public static final gmv b = ut3.U("android.util.SizeF", new emv[0]);

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        if (!(xh8Var instanceof qpu)) {
            wg3.l(nn1.t(b.a, xh8Var));
            return null;
        }
        qpu qpuVar = (qpu) xh8Var;
        Bundle bundle = qpuVar.c;
        String str = qpuVar.e;
        str.getClass();
        SizeF sizeF = bundle.getSizeF(str);
        if (sizeF != null) {
            return sizeF;
        }
        baj.X(str);
        throw null;
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return b;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        SizeF sizeF = (SizeF) obj;
        sizeF.getClass();
        if (!(taaVar instanceof rpu)) {
            wg3.l(nn1.w(b.a, taaVar));
            return;
        }
        rpu rpuVar = (rpu) taaVar;
        Bundle bundle = rpuVar.u;
        String str = rpuVar.w;
        str.getClass();
        bundle.putSizeF(str, sizeF);
    }
}
