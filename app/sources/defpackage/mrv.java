package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class mrv extends yk6 {
    public /* synthetic */ Object h;
    public int i;
    public final /* synthetic */ inu j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mrv(inu inuVar, Continuation continuation) {
        super(continuation);
        this.j = inuVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.i |= Level.ALL_INT;
        return this.j.emit(null, this);
    }
}
