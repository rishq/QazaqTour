package defpackage;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class v1i extends y1x {
    public final Continuation f;

    public v1i(CoroutineContext coroutineContext, Function2 function2) {
        super(coroutineContext, true, false);
        this.f = ozg.a(function2, this, this);
    }

    @Override // defpackage.u7h
    public final void Z() {
        p45.b0(this.f, this);
    }
}
