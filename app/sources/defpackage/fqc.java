package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class fqc extends yk6 {
    public ov9 h;
    public coc i;
    public String j;
    public /* synthetic */ Object k;
    public final /* synthetic */ ov9 l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fqc(ov9 ov9Var, yk6 yk6Var) {
        super(yk6Var);
        this.l = ov9Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.k = obj;
        this.m |= Level.ALL_INT;
        return this.l.M(null, this);
    }
}
