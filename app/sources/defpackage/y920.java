package defpackage;

import ch.qos.logback.classic.Level;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class y920 extends yk6 {
    public /* synthetic */ Object h;
    public final /* synthetic */ ba20 i;
    public int j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y920(ba20 ba20Var, yk6 yk6Var) {
        super(yk6Var);
        this.i = ba20Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.j |= Level.ALL_INT;
        Serializable serializableB0 = this.i.b0(this);
        return serializableB0 == vo6.COROUTINE_SUSPENDED ? serializableB0 : new gct(serializableB0);
    }
}
