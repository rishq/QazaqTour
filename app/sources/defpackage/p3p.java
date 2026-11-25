package defpackage;

import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class p3p implements egh {
    public static final gmv a = ut3.U("kotlin.Array<android.os.Parcelable>", new emv[0]);

    public static Parcelable[] a(xh8 xh8Var) {
        if (!(xh8Var instanceof qpu)) {
            wg3.l(nn1.t(a.a, xh8Var));
            return null;
        }
        qpu qpuVar = (qpu) xh8Var;
        Bundle bundle = qpuVar.c;
        String str = qpuVar.e;
        ceh cehVarB = tos.a.b(Parcelable.class);
        str.getClass();
        Parcelable[] parcelableArray = Build.VERSION.SDK_INT >= 34 ? (Parcelable[]) q6c.g(bundle, str, vbh.E(cehVarB)) : bundle.getParcelableArray(str);
        if (parcelableArray == null) {
            parcelableArray = null;
        }
        if (parcelableArray != null) {
            return parcelableArray;
        }
        baj.X(str);
        throw null;
    }
}
