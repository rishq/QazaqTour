package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class evq extends yk6 {
    public long h;
    public Function0 i;
    public els j;
    public /* synthetic */ Object k;
    public final /* synthetic */ fvq l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public evq(fvq fvqVar, yk6 yk6Var) {
        super(yk6Var);
        this.l = fvqVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.k = obj;
        this.m |= Level.ALL_INT;
        return this.l.b(0L, null, this);
    }
}
