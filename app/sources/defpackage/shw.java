package defpackage;

import android.os.Bundle;
import android.util.Size;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class shw implements egh {
    public static final shw a = new shw();
    public static final gmv b = ut3.U("android.util.Size", new emv[0]);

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
        Size size = bundle.getSize(str);
        if (size != null) {
            return size;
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
        Size size = (Size) obj;
        size.getClass();
        if (!(taaVar instanceof rpu)) {
            wg3.l(nn1.w(b.a, taaVar));
            return;
        }
        rpu rpuVar = (rpu) taaVar;
        Bundle bundle = rpuVar.u;
        String str = rpuVar.w;
        str.getClass();
        bundle.putSize(str, size);
    }
}
