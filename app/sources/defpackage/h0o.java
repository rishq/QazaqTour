package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class h0o extends yk6 {
    public long h;
    public h40 i;
    public vie j;
    public /* synthetic */ Object k;
    public final /* synthetic */ i0o l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0o(i0o i0oVar, Continuation continuation) {
        super(continuation);
        this.l = i0oVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.k = obj;
        this.m |= Level.ALL_INT;
        return this.l.c(0L, null, null, this);
    }
}
