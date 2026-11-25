package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public interface dnv {
    void b(ceh cehVar, ceh cehVar2, egh eghVar);

    void c(ceh cehVar, Function1 function1);

    default void d(ceh cehVar, egh eghVar) {
        e(cehVar, new kiu(eghVar, (byte) 18));
    }

    void e(ceh cehVar, Function1 function1);

    void f(ceh cehVar, Function1 function1);
}
