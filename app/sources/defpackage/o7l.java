package defpackage;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public interface o7l {
    Object a(Object obj, Function2 function2);

    boolean b(Function1 function1);

    default o7l d(o7l o7lVar) {
        return o7lVar == l7l.b ? this : new k15(this, o7lVar);
    }
}
