package defpackage;

import java.io.IOException;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class rg60 {
    protected int zzq;

    public abstract int a(xi60 xi60Var);

    public final xg60 b() {
        try {
            int iA = ((rh60) this).a(null);
            xg60 xg60Var = bh60.c;
            byte[] bArr = new byte[iA];
            Logger logger = hh60.b;
            fh60 fh60Var = new fh60(bArr, iA);
            ((rh60) this).t(fh60Var);
            if (iA - fh60Var.f == 0) {
                return new xg60(bArr);
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e) {
            rbc.i(d("ByteString"), e);
            return null;
        }
    }

    public final byte[] c() {
        try {
            int iA = ((rh60) this).a(null);
            byte[] bArr = new byte[iA];
            Logger logger = hh60.b;
            fh60 fh60Var = new fh60(bArr, iA);
            ((rh60) this).t(fh60Var);
            if (iA - fh60Var.f == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e) {
            rbc.i(d("byte array"), e);
            return null;
        }
    }

    public final String d(String str) {
        return u.k("Serializing ", getClass().getName(), " to a ", str, " threw an IOException (should never happen).");
    }
}
