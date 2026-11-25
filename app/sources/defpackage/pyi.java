package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class pyi {
    public final Object a(Function1 function1, Function1 function2) {
        if (this instanceof oyi) {
            return function1.invoke(((oyi) this).a);
        }
        if (this instanceof lyi) {
            return function2.invoke(((lyi) this).a);
        }
        k530.a();
        return null;
    }

    public final Object b() {
        if (this instanceof oyi) {
            return ((oyi) this).a;
        }
        if (this instanceof lyi) {
            ((lyi) this).a.getClass();
            return null;
        }
        k530.a();
        return null;
    }
}
