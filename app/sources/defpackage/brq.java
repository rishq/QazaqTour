package defpackage;

import ch.qos.logback.classic.Level;
import java.util.List;
import java.util.Set;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class brq extends yk6 {
    public pqq h;
    public Set i;
    public rie j;
    public List k;
    public rie l;
    public int m;
    public int n;
    public /* synthetic */ Object o;
    public final /* synthetic */ erq p;
    public int q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public brq(erq erqVar, Continuation continuation) {
        super(continuation);
        this.p = erqVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.o = obj;
        this.q |= Level.ALL_INT;
        return this.p.I6(null, this);
    }
}
