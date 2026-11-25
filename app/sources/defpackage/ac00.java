package defpackage;

import ch.qos.logback.classic.Level;
import java.time.ZonedDateTime;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ac00 extends yk6 {
    public long h;
    public ZonedDateTime i;
    public qlo j;
    public r78 k;
    public /* synthetic */ Object l;
    public final /* synthetic */ cc00 m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ac00(cc00 cc00Var, yk6 yk6Var) {
        super(yk6Var);
        this.m = cc00Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.l = obj;
        this.n |= Level.ALL_INT;
        return this.m.a(0L, null, null, null, false, this);
    }
}
