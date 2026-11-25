package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lc2 extends yk6 {
    public lvw h;
    public String i;
    public lvw j;
    public /* synthetic */ Object k;
    public final /* synthetic */ mpd l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lc2(mpd mpdVar, yk6 yk6Var) {
        super(yk6Var);
        this.l = mpdVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.k = obj;
        this.m |= Level.ALL_INT;
        return this.l.z(null, null, null, this);
    }
}
