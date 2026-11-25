package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class p1q extends yk6 {
    public long h;
    public Pair i;
    public /* synthetic */ Object j;
    public final /* synthetic */ y1q k;
    public int l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1q(y1q y1qVar, yk6 yk6Var) {
        super(yk6Var);
        this.k = y1qVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.j = obj;
        this.l |= Level.ALL_INT;
        Object objC = this.k.c(0L, this);
        return objC == vo6.COROUTINE_SUSPENDED ? objC : new gct(objC);
    }
}
