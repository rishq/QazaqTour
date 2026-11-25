package defpackage;

import ch.qos.logback.classic.Level;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class wjp extends yk6 {
    public bgp h;
    public d4y i;
    public om9 j;
    public to6 k;
    public List l;
    public List m;
    public Collection n;
    public Iterator o;
    public Collection p;
    public tfg q;
    public String r;
    public boolean s;
    public /* synthetic */ Object t;
    public final /* synthetic */ akp u;
    public int v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wjp(akp akpVar, yk6 yk6Var) {
        super(yk6Var);
        this.u = akpVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.t = obj;
        this.v |= Level.ALL_INT;
        return this.u.a(null, null, null, false, null, this);
    }
}
