package defpackage;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ybr implements uhl, to6 {
    public final /* synthetic */ uhl b;
    public final CoroutineContext c;

    public ybr(uhl uhlVar, CoroutineContext coroutineContext) {
        this.b = uhlVar;
        this.c = coroutineContext;
    }

    @Override // defpackage.uhl
    public final Object component1() {
        return this.b.component1();
    }

    @Override // defpackage.uhl
    public final Function1 component2() {
        return this.b.component2();
    }

    @Override // defpackage.to6
    public final CoroutineContext getCoroutineContext() {
        return this.c;
    }

    @Override // defpackage.w5x
    public final Object getValue() {
        return this.b.getValue();
    }

    @Override // defpackage.uhl
    public final void setValue(Object obj) {
        this.b.setValue(obj);
    }
}
