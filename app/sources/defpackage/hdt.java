package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class hdt extends yk6 {
    public add h;
    public Function1 i;
    public add j;
    public short k;
    public double l;
    public int m;
    public /* synthetic */ Object n;
    public final /* synthetic */ ir5 o;
    public int p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hdt(ir5 ir5Var, yk6 yk6Var) {
        super(yk6Var);
        this.o = ir5Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.n = obj;
        this.p |= Level.ALL_INT;
        return this.o.o(null, 0L, 0.0d, null, this);
    }
}
