package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class pq9 extends yk6 {
    public swx h;
    public Function1 i;
    public /* synthetic */ Object j;
    public int k;

    public pq9(x23 x23Var) {
        super(x23Var);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.j = obj;
        this.k |= Level.ALL_INT;
        return tq9.j(null, 0L, null, this);
    }
}
