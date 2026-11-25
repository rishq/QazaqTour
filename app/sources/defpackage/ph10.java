package defpackage;

import ch.qos.logback.classic.Level;
import java.io.File;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class ph10 extends yk6 {
    public File h;
    public /* synthetic */ Object i;
    public final /* synthetic */ euw j;
    public int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ph10(euw euwVar, yk6 yk6Var) {
        super(yk6Var);
        this.j = euwVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.i = obj;
        this.k |= Level.ALL_INT;
        Serializable serializableB = this.j.B(null, null, this);
        return serializableB == vo6.COROUTINE_SUSPENDED ? serializableB : new gct(serializableB);
    }
}
