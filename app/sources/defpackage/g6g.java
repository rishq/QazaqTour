package defpackage;

import android.os.Bundle;
import android.os.IBinder;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class g6g implements egh {
    public static final gmv a = ut3.U("android.os.IBinder", new emv[0]);

    public static IBinder a(xh8 xh8Var) {
        if (!(xh8Var instanceof qpu)) {
            wg3.l(nn1.t(a.a, xh8Var));
            return null;
        }
        qpu qpuVar = (qpu) xh8Var;
        Bundle bundle = qpuVar.c;
        String str = qpuVar.e;
        str.getClass();
        IBinder binder = bundle.getBinder(str);
        if (binder != null) {
            return binder;
        }
        baj.X(str);
        throw null;
    }
}
