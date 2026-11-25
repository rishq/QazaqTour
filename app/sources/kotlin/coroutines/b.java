package kotlin.coroutines;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class b implements g {
    public final Function1 b;
    public final g c;

    public b(g gVar, Function1 function1) {
        gVar.getClass();
        this.b = function1;
        this.c = gVar instanceof b ? ((b) gVar).c : gVar;
    }
}
