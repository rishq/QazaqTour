package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class g1s implements c6x, ycd, r5e {
    public final /* synthetic */ c6x b;
    private final m7h job;

    public g1s(vhl vhlVar, y1x y1xVar) {
        this.b = vhlVar;
        this.job = y1xVar;
    }

    @Override // defpackage.i4w
    public final List b() {
        return this.b.b();
    }

    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) {
        return this.b.collect(addVar, continuation);
    }

    @Override // defpackage.r5e
    public final ycd e(CoroutineContext coroutineContext, int i, im3 im3Var) {
        return (((i < 0 || i >= 2) && i != -2) || im3Var != im3.DROP_OLDEST) ? cn1.O(this, coroutineContext, i, im3Var) : this;
    }

    @Override // defpackage.c6x
    public final Object getValue() {
        return this.b.getValue();
    }
}
