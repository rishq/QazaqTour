package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vx3 {
    public final x3h[] a;
    public final double b;
    public final Function1 c;
    public final Function1 d;
    public final Function1 e;

    public vx3(x3h[] x3hVarArr, double d, Function1 function1, Function1 function2, Function1 function3) {
        x3hVarArr.getClass();
        this.a = x3hVarArr;
        this.b = d;
        this.c = function1;
        this.d = function2;
        this.e = function3;
    }

    public final String a(double d) {
        return (String) this.e.invoke(Integer.valueOf((int) Math.rint(((Number) this.d.invoke(Double.valueOf(d))).doubleValue())));
    }
}
