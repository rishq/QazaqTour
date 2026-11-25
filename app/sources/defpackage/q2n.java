package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class q2n extends yk6 {
    public add h;
    public o2n i;
    public String j;
    public Function1 k;
    public /* synthetic */ Object l;
    public final /* synthetic */ r2n m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q2n(r2n r2nVar, yk6 yk6Var) {
        super(yk6Var);
        this.m = r2nVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.l = obj;
        this.n |= Level.ALL_INT;
        return this.m.a(null, null, null, null, null, this);
    }
}
