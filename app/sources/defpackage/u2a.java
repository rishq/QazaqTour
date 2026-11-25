package defpackage;

import ch.qos.logback.classic.Level;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class u2a extends yk6 {
    public ConcurrentHashMap h;
    public Long i;
    public /* synthetic */ Object j;
    public final /* synthetic */ v2a k;
    public int l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u2a(v2a v2aVar, yk6 yk6Var) {
        super(yk6Var);
        this.k = v2aVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.j = obj;
        this.l |= Level.ALL_INT;
        return this.k.a(null, this);
    }
}
