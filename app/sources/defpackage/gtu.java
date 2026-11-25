package defpackage;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class gtu implements ctu {
    public final /* synthetic */ Function2 b;
    public final /* synthetic */ Function1 c;

    public gtu(Function2 function2, Function1 function1) {
        this.b = function2;
        this.c = function1;
    }

    @Override // defpackage.ctu
    public final Object b(dju djuVar, Object obj) {
        return this.b.invoke(djuVar, obj);
    }

    @Override // defpackage.ctu
    public final Object d(Object obj) {
        return this.c.invoke(obj);
    }
}
