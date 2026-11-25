package defpackage;

import java.lang.reflect.Method;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class c540 {
    public final k440 a;
    public final String b;
    public final String c;
    public final Class[] e;
    public volatile Method d = null;
    public final CountDownLatch f = new CountDownLatch(1);

    public c540(k440 k440Var, String str, String str2, Class... clsArr) {
        this.a = k440Var;
        this.b = str;
        this.c = str2;
        this.e = clsArr;
        k440Var.b.submit(new o340(this, (byte) 2));
    }
}
