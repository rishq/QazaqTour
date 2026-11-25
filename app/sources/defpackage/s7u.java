package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class s7u extends yk6 {
    public pau h;
    public vie i;
    public zdi j;
    public n7u k;
    public int l;
    public int m;
    public /* synthetic */ Object n;
    public final /* synthetic */ ov9 o;
    public int p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s7u(ov9 ov9Var, yk6 yk6Var) {
        super(yk6Var);
        this.o = ov9Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.n = obj;
        this.p |= Level.ALL_INT;
        return this.o.j(null, 0, null, null, 0, null, this);
    }
}
