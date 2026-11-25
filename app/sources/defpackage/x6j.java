package defpackage;

import ch.qos.logback.classic.Level;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class x6j extends yk6 {
    public long h;
    public Collection i;
    public Iterator j;
    public Collection k;
    public /* synthetic */ Object l;
    public final /* synthetic */ b7j m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x6j(b7j b7jVar, yk6 yk6Var) {
        super(yk6Var);
        this.m = b7jVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.l = obj;
        this.n |= Level.ALL_INT;
        return this.m.h(0L, this);
    }
}
