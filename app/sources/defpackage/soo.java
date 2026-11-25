package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes4.dex */
public final class soo extends yk6 {
    public /* synthetic */ Object h;
    public int i;
    public add j;
    public final /* synthetic */ yno k;
    public ygy l;
    public b40 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public soo(yno ynoVar, Continuation continuation) {
        super(continuation);
        this.k = ynoVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.i |= Level.ALL_INT;
        return this.k.emit(null, this);
    }
}
