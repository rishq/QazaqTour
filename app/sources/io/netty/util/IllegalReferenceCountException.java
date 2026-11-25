package io.netty.util;

import defpackage.fbu;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public class IllegalReferenceCountException extends IllegalStateException {
    private static final long serialVersionUID = -2507492394288153468L;

    /* JADX WARN: Illegal instructions before constructor call */
    public IllegalReferenceCountException(int i, int i2) {
        String strF;
        StringBuilder sbO = fbu.o(i, "refCnt: ", ", ");
        if (i2 > 0) {
            strF = fbu.f(i2, "increment: ");
        } else {
            strF = "decrement: " + (-i2);
        }
        sbO.append(strF);
        this(sbO.toString());
    }

    public IllegalReferenceCountException(int i) {
        this(fbu.f(i, "refCnt: "));
    }

    public IllegalReferenceCountException() {
    }

    public IllegalReferenceCountException(String str) {
        super(str);
    }

    public IllegalReferenceCountException(String str, Throwable th) {
        super(str, th);
    }

    public IllegalReferenceCountException(Throwable th) {
        super(th);
    }
}
