package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ycz extends yk6 {
    public dez h;
    public odz i;
    public odz j;
    public boolean k;
    public /* synthetic */ Object l;
    public final /* synthetic */ zcz m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ycz(zcz zczVar, Continuation continuation) {
        super(continuation);
        this.m = zczVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.l = obj;
        this.n |= Level.ALL_INT;
        return this.m.d(null, this);
    }
}
