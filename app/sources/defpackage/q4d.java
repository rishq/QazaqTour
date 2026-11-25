package defpackage;

import ch.qos.logback.classic.Level;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class q4d extends yk6 {
    public Map h;
    public Iterator i;
    public ftv j;
    public oil k;
    public Map l;
    public Object m;
    public /* synthetic */ Object n;
    public final /* synthetic */ r4d o;
    public int p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q4d(r4d r4dVar, yk6 yk6Var) {
        super(yk6Var);
        this.o = r4dVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.n = obj;
        this.p |= Level.ALL_INT;
        return this.o.b(this);
    }
}
