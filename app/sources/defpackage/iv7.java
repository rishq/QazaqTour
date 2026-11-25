package defpackage;

import ch.qos.logback.classic.Level;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class iv7 extends yk6 {
    public long h;
    public long i;
    public z67 j;
    public b40 k;
    public List l;
    public Collection m;
    public Collection n;
    public Set o;
    public Iterator p;
    public xwt q;
    public int r;
    public int s;
    public /* synthetic */ Object t;
    public final /* synthetic */ jv7 u;
    public int v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iv7(jv7 jv7Var, yk6 yk6Var) {
        super(yk6Var);
        this.u = jv7Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.t = obj;
        this.v |= Level.ALL_INT;
        return this.u.m(0L, null, this);
    }
}
