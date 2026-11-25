package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class us7 extends yk6 {
    public br7 h;
    public jg7 i;
    public /* synthetic */ Object j;
    public final /* synthetic */ at7 k;
    public int l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public us7(at7 at7Var, yk6 yk6Var) {
        super(yk6Var);
        this.k = at7Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.j = obj;
        this.l |= Level.ALL_INT;
        return this.k.p(null, null, null, null, null, null, this);
    }
}
