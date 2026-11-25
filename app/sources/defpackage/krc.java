package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class krc extends yk6 {
    public long h;
    public long i;
    public mrc j;
    public et8 k;
    public dt8 l;
    public dt8 m;
    public dt8 n;
    public dt8 o;
    public dt8 p;
    public nfa.a q;
    public Object r;
    public Object s;
    public Object t;
    public Object u;
    public ofa.a v;
    public /* synthetic */ Object w;
    public final /* synthetic */ mrc x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public krc(mrc mrcVar, yk6 yk6Var) {
        super(yk6Var);
        this.x = mrcVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.w = obj;
        this.y |= Level.ALL_INT;
        Object objH = this.x.h(0L, this);
        return objH == vo6.COROUTINE_SUSPENDED ? objH : new gct(objH);
    }
}
