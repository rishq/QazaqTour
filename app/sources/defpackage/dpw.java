package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class dpw extends yk6 {
    public Function1 h;
    public /* synthetic */ Object i;
    public final /* synthetic */ hpw j;
    public int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dpw(hpw hpwVar, yk6 yk6Var) {
        super(yk6Var);
        this.j = hpwVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.i = obj;
        this.k |= Level.ALL_INT;
        return this.j.a(null, 0.0f, null, this);
    }
}
