package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class grn extends yk6 {
    public h1j h;
    public x1p i;
    public csn j;
    public /* synthetic */ Object k;
    public final /* synthetic */ swf l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public grn(swf swfVar, yk6 yk6Var) {
        super(yk6Var);
        this.l = swfVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.k = obj;
        this.m |= Level.ALL_INT;
        return this.l.E(null, null, this);
    }
}
