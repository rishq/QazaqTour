package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes5.dex */
public final class xdp extends yk6 {
    public /* synthetic */ Object h;
    public int i;
    public final /* synthetic */ ybk j;
    public add k;
    public tfg l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xdp(ybk ybkVar, Continuation continuation) {
        super(continuation);
        this.j = ybkVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.i |= Level.ALL_INT;
        return this.j.emit(null, this);
    }
}
