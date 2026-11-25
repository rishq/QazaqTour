package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes4.dex */
public final class idl extends yk6 {
    public /* synthetic */ Object h;
    public int i;
    public final /* synthetic */ vog j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public idl(vog vogVar, Continuation continuation) {
        super(continuation);
        this.j = vogVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.i |= Level.ALL_INT;
        return this.j.collect(null, this);
    }
}
