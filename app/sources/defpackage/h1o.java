package defpackage;

import ch.qos.logback.classic.Level;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class h1o extends yk6 {
    public Collection h;
    public Iterator i;
    public Long j;
    public Long k;
    public String l;
    public long m;
    public /* synthetic */ Object n;
    public final /* synthetic */ j1o o;
    public int p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1o(j1o j1oVar, yk6 yk6Var) {
        super(yk6Var);
        this.o = j1oVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.n = obj;
        this.p |= Level.ALL_INT;
        return this.o.d(null, this);
    }
}
