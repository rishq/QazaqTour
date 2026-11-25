package defpackage;

import ch.qos.logback.classic.Level;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class b1c extends yk6 {
    public long h;
    public mlq i;
    public lqq j;
    public al0 k;
    public ArrayList l;
    public bqq m;
    public /* synthetic */ Object n;
    public final /* synthetic */ q3c o;
    public int p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1c(q3c q3cVar, yk6 yk6Var) {
        super(yk6Var);
        this.o = q3cVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.n = obj;
        this.p |= Level.ALL_INT;
        return this.o.N6(0L, null, null, null, this);
    }
}
