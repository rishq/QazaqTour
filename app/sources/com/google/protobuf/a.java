package com.google.protobuf;

import defpackage.jwu;
import defpackage.ks4;
import defpackage.os4;
import defpackage.q1l;
import java.io.IOException;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class a implements q1l {
    protected int memoizedHashCode;

    public abstract int h(jwu jwuVar);

    public final byte[] i() {
        try {
            int iH = ((d) this).h(null);
            byte[] bArr = new byte[iH];
            Logger logger = os4.b;
            ks4 ks4Var = new ks4(bArr, iH);
            ((d) this).v(ks4Var);
            if (ks4Var.B() == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e) {
            throw new RuntimeException("Serializing " + getClass().getName() + " to a byte array threw an IOException (should never happen).", e);
        }
    }
}
