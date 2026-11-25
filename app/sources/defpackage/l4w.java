package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class l4w extends yk6 {
    public m4w h;
    public add i;
    public n4w j;
    public m7h k;
    public /* synthetic */ Object l;
    public final /* synthetic */ m4w m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l4w(m4w m4wVar, Continuation continuation) {
        super(continuation);
        this.m = m4wVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.l = obj;
        this.n |= Level.ALL_INT;
        return m4w.m(this.m, null, this);
    }
}
