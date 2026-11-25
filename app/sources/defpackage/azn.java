package defpackage;

import ch.qos.logback.classic.Level;
import java.util.List;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes5.dex */
public final class azn extends yk6 {
    public /* synthetic */ Object h;
    public int i;
    public add j;
    public final /* synthetic */ ybk k;
    public List l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public azn(ybk ybkVar, Continuation continuation) {
        super(continuation);
        this.k = ybkVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.i |= Level.ALL_INT;
        return this.k.emit(null, this);
    }
}
