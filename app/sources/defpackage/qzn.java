package defpackage;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class qzn {
    public final vzg a;
    public final int[] b;
    public final String[] c;
    public final Set d;

    public qzn(vzg vzgVar, int[] iArr, String[] strArr) {
        vzgVar.getClass();
        iArr.getClass();
        strArr.getClass();
        this.a = vzgVar;
        this.b = iArr;
        this.c = strArr;
        if (iArr.length == strArr.length) {
            this.d = !(strArr.length == 0) ? luv.b(strArr[0]) : jaa.b;
        } else {
            k530.f("Check failed.");
            throw null;
        }
    }

    public final int[] a() {
        return this.b;
    }
}
