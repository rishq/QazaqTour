package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class xwi extends yk6 {
    public lvw h;
    public String i;
    public lvw j;
    public /* synthetic */ Object k;
    public final /* synthetic */ wwi l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xwi(wwi wwiVar, yk6 yk6Var) {
        super(yk6Var);
        this.l = wwiVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.k = obj;
        this.m |= Level.ALL_INT;
        return zwi.e(this.l, null, null, this);
    }
}
