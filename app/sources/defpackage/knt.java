package defpackage;

import ch.qos.logback.classic.Level;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class knt extends yk6 {
    public qa5 h;
    public Map i;
    public Map j;
    public wf9 k;
    public Map l;
    public Collection m;
    public Iterator n;
    public Collection o;
    public long p;
    public boolean q;
    public boolean r;
    public /* synthetic */ Object s;
    public final /* synthetic */ lnt t;
    public int u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public knt(lnt lntVar, yk6 yk6Var) {
        super(yk6Var);
        this.t = lntVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.s = obj;
        this.u |= Level.ALL_INT;
        return this.t.a(null, null, 0L, null, null, false, null, false, null, this);
    }
}
