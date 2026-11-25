package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class h2a extends yk6 {
    public y1a h;
    public qq4 i;
    public e6x j;
    public /* synthetic */ Object k;
    public final /* synthetic */ m2a l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h2a(m2a m2aVar, Continuation continuation) {
        super(continuation);
        this.l = m2aVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.k = obj;
        this.m |= Level.ALL_INT;
        return this.l.c(null, this);
    }
}
