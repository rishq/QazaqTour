package defpackage;

import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ych extends hvo {
    public final Method l;
    public final Method m;

    public ych(Method method, Method method2) {
        method.getClass();
        this.l = method;
        this.m = method2;
    }

    @Override // defpackage.hvo
    public final String q() {
        return bti.W(this.l);
    }
}
