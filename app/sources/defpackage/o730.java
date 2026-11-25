package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class o730 extends yk6 {
    public lwx h;
    public lwx i;
    public /* synthetic */ Object j;
    public final /* synthetic */ g830 k;
    public int l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o730(g830 g830Var, Continuation continuation) {
        super(continuation);
        this.k = g830Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.j = obj;
        this.l |= Level.ALL_INT;
        return g830.i(this.k, null, null, null, this);
    }
}
