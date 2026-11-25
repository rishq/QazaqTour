package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class n730 extends yk6 {
    public Object h;
    public lwx i;
    public lwx j;
    public /* synthetic */ Object k;
    public final /* synthetic */ g830 l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n730(g830 g830Var, Continuation continuation) {
        super(continuation);
        this.l = g830Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.k = obj;
        this.m |= Level.ALL_INT;
        return g830.g(this.l, null, null, null, null, this);
    }
}
