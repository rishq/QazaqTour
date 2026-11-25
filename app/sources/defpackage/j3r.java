package defpackage;

import android.net.Uri;
import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class j3r extends yk6 {
    public Uri h;
    public String i;
    public wh20 j;
    public /* synthetic */ Object k;
    public final /* synthetic */ m3r l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j3r(m3r m3rVar, yk6 yk6Var) {
        super(yk6Var);
        this.l = m3rVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.k = obj;
        this.m |= Level.ALL_INT;
        Object objA = this.l.a(null, null, null, this);
        return objA == vo6.COROUTINE_SUSPENDED ? objA : new gct(objA);
    }
}
