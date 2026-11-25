package defpackage;

import ch.qos.logback.classic.Level;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class btc extends yk6 {
    public String h;
    public List i;
    public ctc j;
    public /* synthetic */ Object k;
    public final /* synthetic */ ctc l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public btc(ctc ctcVar, yk6 yk6Var) {
        super(yk6Var);
        this.l = ctcVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.k = obj;
        this.m |= Level.ALL_INT;
        Serializable serializableA = this.l.a(this, null, null);
        return serializableA == vo6.COROUTINE_SUSPENDED ? serializableA : new gct(serializableA);
    }
}
