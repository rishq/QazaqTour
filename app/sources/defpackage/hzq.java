package defpackage;

import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class hzq implements k98 {
    public final k98 a;

    public hzq(k98 k98Var) {
        this.a = k98Var;
    }

    @Override // defpackage.k98
    public final Object a(Function2 function2, Continuation continuation) {
        return this.a.a(new gzq(function2, null, (byte) 0), continuation);
    }

    @Override // defpackage.k98
    public final ycd getData() {
        return this.a.getData();
    }
}
