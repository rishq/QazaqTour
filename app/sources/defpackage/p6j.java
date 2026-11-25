package defpackage;

import ch.qos.logback.classic.Level;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class p6j extends yk6 {
    public long h;
    public byte i;
    public Object j;
    public Collection k;
    public Iterator l;
    public b7j m;
    public Collection n;
    public /* synthetic */ Object o;
    public final /* synthetic */ b7j p;
    public int q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p6j(b7j b7jVar, yk6 yk6Var) {
        super(yk6Var);
        this.p = b7jVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.o = obj;
        this.q |= Level.ALL_INT;
        return this.p.d(0L, 0, this);
    }
}
