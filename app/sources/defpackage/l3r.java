package defpackage;

import android.net.Uri;
import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class l3r extends yk6 {
    public Uri h;
    public String i;
    public /* synthetic */ Object j;
    public final /* synthetic */ m3r k;
    public int l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l3r(m3r m3rVar, yk6 yk6Var) {
        super(yk6Var);
        this.k = m3rVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.j = obj;
        this.l |= Level.ALL_INT;
        Object objC = this.k.c(null, null, this);
        return objC == vo6.COROUTINE_SUSPENDED ? objC : new gct(objC);
    }
}
