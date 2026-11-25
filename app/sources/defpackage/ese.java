package defpackage;

import ch.qos.logback.classic.Level;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ese extends yk6 {
    public Map h;
    public Set i;
    public Map j;
    public i1r k;
    public Map l;
    public Iterator m;
    public Map n;
    public Object o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public /* synthetic */ Object v;
    public final /* synthetic */ fse w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ese(fse fseVar, yk6 yk6Var) {
        super(yk6Var);
        this.w = fseVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.v = obj;
        this.x |= Level.ALL_INT;
        return this.w.a(null, false, this);
    }
}
