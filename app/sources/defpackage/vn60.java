package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class vn60 {
    protected int zza;

    public abstract int a(qu60 qu60Var);

    public final byte[] b() {
        try {
            int iA = ((dr60) this).a(null);
            byte[] bArr = new byte[iA];
            rp60 rp60Var = new rp60(bArr, iA);
            dr60 dr60Var = (dr60) this;
            lu60 lu60Var = lu60.c;
            lu60Var.getClass();
            qu60 qu60VarA = lu60Var.a(dr60Var.getClass());
            w030 w030Var = rp60Var.a;
            if (w030Var == null) {
                w030Var = new w030(rp60Var);
            }
            qu60VarA.h(dr60Var, w030Var);
            if (rp60Var.f() == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e) {
            rbc.i(d6e.B("Serializing ", getClass().getName(), " to a byte array threw an IOException (should never happen)."), e);
            return null;
        }
    }
}
