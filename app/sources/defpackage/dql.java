package defpackage;

import ch.qos.logback.classic.Level;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class dql extends yk6 {
    public vie h;
    public Set i;
    public Iterator j;
    public Object k;
    public lam l;
    public boolean m;
    public /* synthetic */ Object n;
    public final /* synthetic */ eql o;
    public int p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dql(eql eqlVar, yk6 yk6Var) {
        super(yk6Var);
        this.o = eqlVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.n = obj;
        this.p |= Level.ALL_INT;
        return this.o.g(null, null, this);
    }
}
