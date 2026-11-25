package defpackage;

import android.graphics.Point;
import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class ig30 extends yk6 {
    public tg30 h;
    public Point i;
    public ji30 j;
    public Object k;
    public Object l;
    public bg30 m;
    public /* synthetic */ Object n;
    public final /* synthetic */ tg30 o;
    public int p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ig30(tg30 tg30Var, yk6 yk6Var) {
        super(yk6Var);
        this.o = tg30Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.n = obj;
        this.p |= Level.ALL_INT;
        return this.o.m(null, null, this);
    }
}
