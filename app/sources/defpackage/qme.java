package defpackage;

import ch.qos.logback.classic.Level;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class qme extends yk6 {
    public b40 h;
    public t4i i;
    public List j;
    public List k;
    public List l;
    public Object m;
    public List n;
    public List o;
    public /* synthetic */ Object p;
    public final /* synthetic */ m45 q;
    public int r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qme(m45 m45Var, yk6 yk6Var) {
        super(yk6Var);
        this.q = m45Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.p = obj;
        this.r |= Level.ALL_INT;
        return this.q.f(null, null, null, this);
    }
}
