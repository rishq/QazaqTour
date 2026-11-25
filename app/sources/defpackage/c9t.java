package defpackage;

import ch.qos.logback.classic.Level;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class c9t extends yk6 {
    public a6f h;
    public Object i;
    public Object j;
    public Object k;
    public Map l;
    public Function1 m;
    public Iterator n;
    public Map o;
    public Iterator p;
    public Map q;
    public Object r;
    public /* synthetic */ Object s;
    public final /* synthetic */ d9t t;
    public int u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c9t(d9t d9tVar, yk6 yk6Var) {
        super(yk6Var);
        this.t = d9tVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.s = obj;
        this.u |= Level.ALL_INT;
        return this.t.a(null, this);
    }
}
