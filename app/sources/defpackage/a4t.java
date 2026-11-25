package defpackage;

import ch.qos.logback.classic.Level;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class a4t extends yk6 {
    public /* synthetic */ Object h;
    public final /* synthetic */ k4t i;
    public int j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a4t(k4t k4tVar, yk6 yk6Var) {
        super(yk6Var);
        this.i = k4tVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.j |= Level.ALL_INT;
        Serializable serializableA = this.i.a(null, this);
        return serializableA == vo6.COROUTINE_SUSPENDED ? serializableA : new gct(serializableA);
    }
}
