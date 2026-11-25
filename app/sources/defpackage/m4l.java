package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class m4l extends yk6 {
    public y20 h;
    public nnx i;
    public xk10 j;
    public vei k;
    public vei l;
    public boolean m;
    public /* synthetic */ Object n;
    public final /* synthetic */ o4l o;
    public int p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m4l(o4l o4lVar, yk6 yk6Var) {
        super(yk6Var);
        this.o = o4lVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.n = obj;
        this.p |= Level.ALL_INT;
        return this.o.b(null, null, this);
    }
}
