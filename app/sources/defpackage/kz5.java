package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class kz5 extends yk6 {
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;
    public boolean m;
    public vhl n;
    public Object o;
    public iy5 p;
    public oz5 q;
    public /* synthetic */ Object r;
    public final /* synthetic */ nz5 s;
    public int t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kz5(nz5 nz5Var, yk6 yk6Var) {
        super(yk6Var);
        this.s = nz5Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.r = obj;
        this.t |= Level.ALL_INT;
        return this.s.H6(false, false, this);
    }
}
