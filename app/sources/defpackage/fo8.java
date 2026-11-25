package defpackage;

import android.os.Build;
import android.os.Bundle;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class fo8 implements egh {
    public static final fo8 b = new fo8();
    public final gmv a = ut3.U("java.io.Serializable", new emv[0]);

    @Override // defpackage.egh
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Serializable deserialize(xh8 xh8Var) {
        Serializable serializable;
        if (!(xh8Var instanceof qpu)) {
            wg3.l(nn1.t(this.a.a, xh8Var));
            return null;
        }
        qpu qpuVar = (qpu) xh8Var;
        Bundle bundle = qpuVar.c;
        String str = qpuVar.e;
        ceh cehVarB = tos.a.b(Serializable.class);
        str.getClass();
        Class clsE = vbh.E(cehVarB);
        if (Build.VERSION.SDK_INT >= 34) {
            serializable = q6c.j(bundle, str, clsE);
        } else {
            serializable = bundle.getSerializable(str);
            if (!clsE.isInstance(serializable)) {
                serializable = null;
            }
        }
        if (serializable != null) {
            return serializable;
        }
        baj.X(str);
        throw null;
    }

    @Override // defpackage.egh
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final void serialize(taa taaVar, Serializable serializable) {
        serializable.getClass();
        if (!(taaVar instanceof rpu)) {
            wg3.l(nn1.w(this.a.a, taaVar));
            return;
        }
        rpu rpuVar = (rpu) taaVar;
        Bundle bundle = rpuVar.u;
        String str = rpuVar.w;
        str.getClass();
        bundle.putSerializable(str, serializable);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return this.a;
    }
}
