package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes3.dex */
public final class x8w extends yk6 {
    public /* synthetic */ Object h;
    public int i;
    public final /* synthetic */ w8w j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x8w(w8w w8wVar, Continuation continuation) {
        super(continuation);
        this.j = w8wVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.i |= Level.ALL_INT;
        return this.j.collect(null, this);
    }
}
