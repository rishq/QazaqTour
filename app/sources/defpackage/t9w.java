package defpackage;

import android.content.Context;
import ch.qos.logback.classic.Level;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class t9w extends yk6 {
    public Context h;
    public d50 i;
    public Function0 j;
    public sgm k;
    public long l;
    public /* synthetic */ Object m;
    public final /* synthetic */ ykg n;
    public int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t9w(ykg ykgVar, yk6 yk6Var) {
        super(yk6Var);
        this.n = ykgVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.m = obj;
        this.o |= Level.ALL_INT;
        return this.n.L(null, 0L, null, null, null, this);
    }
}
