package defpackage;

import ch.qos.logback.classic.Level;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class gnn extends yk6 {
    public List h;
    public Iterator i;
    public zjn j;
    public nqa k;
    public Object l;
    public Iterator m;
    public Iterator n;
    public int o;
    public int p;
    public int q;
    public int r;
    public long s;
    public long t;
    public long u;
    public /* synthetic */ Object v;
    public final /* synthetic */ jnn w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gnn(jnn jnnVar, yk6 yk6Var) {
        super(yk6Var);
        this.w = jnnVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.v = obj;
        this.x |= Level.ALL_INT;
        return this.w.q(null, this);
    }
}
