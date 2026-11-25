package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class myh {
    public static xvh a(f2i f2iVar, Function0 function0) {
        f2iVar.getClass();
        function0.getClass();
        int i = lyh.a[f2iVar.ordinal()];
        if (i == 1) {
            return new v2y(function0, null, 2, null);
        }
        if (i == 2) {
            mgu mguVar = new mgu();
            mguVar.b = function0;
            mguVar.c = q610.a;
            return mguVar;
        }
        if (i != 3) {
            k530.a();
            return null;
        }
        wc10 wc10Var = new wc10();
        wc10Var.b = function0;
        wc10Var.c = q610.a;
        return wc10Var;
    }

    public static v2y b(Function0 function0) {
        function0.getClass();
        return new v2y(function0, null, 2, null);
    }
}
