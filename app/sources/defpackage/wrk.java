package defpackage;

import ch.qos.logback.classic.Level;
import com.facebook.AccessToken;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wrk extends yk6 {
    public to6 h;
    public String i;
    public AccessToken j;
    public String k;
    public Boolean l;
    public double m;
    public double n;
    public boolean o;
    public /* synthetic */ Object p;
    public final /* synthetic */ ry7 q;
    public int r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wrk(ry7 ry7Var, yk6 yk6Var) {
        super(yk6Var);
        this.q = ry7Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.p = obj;
        this.r |= Level.ALL_INT;
        return this.q.b(null, null, null, null, 0.0d, 0.0d, null, false, this);
    }
}
