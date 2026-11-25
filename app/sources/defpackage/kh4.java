package defpackage;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.h;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class kh4 extends jh4 {
    public kh4(ycd ycdVar, CoroutineContext coroutineContext, int i, im3 im3Var, int i2) {
        super((i2 & 4) != 0 ? -3 : i, (i2 & 8) != 0 ? im3.SUSPEND : im3Var, ycdVar, (i2 & 2) != 0 ? h.b : coroutineContext);
    }

    @Override // defpackage.gh4
    public final gh4 h(CoroutineContext coroutineContext, int i, im3 im3Var) {
        return new kh4(i, im3Var, this.e, coroutineContext);
    }

    @Override // defpackage.gh4
    public final ycd i() {
        return this.e;
    }
}
