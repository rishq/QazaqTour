package defpackage;

import ch.qos.logback.classic.Level;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class aa20 extends yk6 {
    public wq10 h;
    public /* synthetic */ Object i;
    public final /* synthetic */ ba20 j;
    public int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aa20(ba20 ba20Var, yk6 yk6Var) {
        super(yk6Var);
        this.j = ba20Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.i = obj;
        this.k |= Level.ALL_INT;
        Serializable serializableJ0 = this.j.j0(null, this);
        return serializableJ0 == vo6.COROUTINE_SUSPENDED ? serializableJ0 : new gct(serializableJ0);
    }
}
