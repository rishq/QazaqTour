package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class xrp extends yk6 {
    public Function1 h;
    public /* synthetic */ Object i;
    public final /* synthetic */ yrp j;
    public int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xrp(yrp yrpVar, Continuation continuation) {
        super(continuation);
        this.j = yrpVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.i = obj;
        this.k |= Level.ALL_INT;
        return this.j.j(null, this);
    }
}
