package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes2.dex */
public final class bed extends yk6 {
    public /* synthetic */ Object h;
    public int i;
    public final /* synthetic */ ced j;
    public add k;
    public xfu l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bed(ced cedVar, Continuation continuation) {
        super(continuation);
        this.j = cedVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.i |= Level.ALL_INT;
        return this.j.collect(null, this);
    }
}
