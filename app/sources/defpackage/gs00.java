package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class gs00 extends yk6 {
    public int[] h;
    public /* synthetic */ Object i;
    public final /* synthetic */ hs00 j;
    public int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gs00(hs00 hs00Var, Continuation continuation) {
        super(continuation);
        this.j = hs00Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.i = obj;
        this.k |= Level.ALL_INT;
        return this.j.emit(null, this);
    }
}
