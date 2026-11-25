package defpackage;

import ch.qos.logback.classic.Level;
import java.text.SimpleDateFormat;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class kh10 extends yk6 {
    public long h;
    public long i;
    public String j;
    public String k;
    public ch10 l;
    public SimpleDateFormat m;
    public dls n;
    public dls o;
    public /* synthetic */ Object p;
    public final /* synthetic */ igu q;
    public int r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kh10(igu iguVar, yk6 yk6Var) {
        super(yk6Var);
        this.q = iguVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.p = obj;
        this.r |= Level.ALL_INT;
        return this.q.d(0L, null, 0L, null, 0L, null, this);
    }
}
