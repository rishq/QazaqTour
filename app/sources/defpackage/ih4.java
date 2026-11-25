package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ih4 extends yk6 {
    public CoroutineContext h;
    public Object i;
    public CoroutineContext j;
    public Object k;
    public /* synthetic */ Object l;
    public int m;

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.l = obj;
        this.m |= Level.ALL_INT;
        return si3.T(null, null, null, null, this);
    }
}
