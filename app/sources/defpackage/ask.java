package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ask extends yk6 {
    public String h;
    public String i;
    public boolean j;
    public double k;
    public double l;
    public int m;
    public /* synthetic */ Object n;
    public final /* synthetic */ ry7 o;
    public int p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ask(ry7 ry7Var, yk6 yk6Var) {
        super(yk6Var);
        this.o = ry7Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.n = obj;
        this.p |= Level.ALL_INT;
        return this.o.a(null, false, this);
    }
}
