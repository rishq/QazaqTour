package defpackage;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.h;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public interface r5e extends ycd {
    static /* synthetic */ ycd d(r5e r5eVar, CoroutineContext coroutineContext, int i, im3 im3Var, int i2) {
        if ((i2 & 1) != 0) {
            coroutineContext = h.b;
        }
        if ((i2 & 2) != 0) {
            i = -3;
        }
        if ((i2 & 4) != 0) {
            im3Var = im3.SUSPEND;
        }
        return r5eVar.e(coroutineContext, i, im3Var);
    }

    ycd e(CoroutineContext coroutineContext, int i, im3 im3Var);
}
