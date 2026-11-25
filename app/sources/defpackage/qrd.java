package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class qrd extends yk6 {
    public wsq h;
    public Function2 i;
    public CoroutineContext j;
    public /* synthetic */ Object k;
    public int l;

    public qrd(Continuation continuation) {
        super(continuation);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.k = obj;
        this.l |= Level.ALL_INT;
        return bb20.I(null, null, this);
    }
}
