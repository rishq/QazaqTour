package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class nfd implements ycd {
    public final /* synthetic */ ycd b;
    public final /* synthetic */ ycd c;
    public final /* synthetic */ y3e d;

    public nfd(ycd ycdVar, ycd ycdVar2, y3e y3eVar) {
        this.b = ycdVar;
        this.c = ycdVar2;
        this.d = y3eVar;
    }

    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) {
        Object objH = ln1.H(addVar, new ted((b4e) this.d, (Continuation) null, (byte) 4), continuation, va6.e, new ycd[]{this.b, this.c});
        return objH == vo6.COROUTINE_SUSPENDED ? objH : Unit.a;
    }
}
