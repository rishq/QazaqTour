package defpackage;

import ch.qos.logback.classic.Level;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class mqc extends yk6 {
    public ArrayList h;
    public ofy i;
    public caz j;
    public laz k;
    public laz l;
    public ArrayList m;
    public ArrayList n;
    public /* synthetic */ Object o;
    public final /* synthetic */ gw7 p;
    public int q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mqc(gw7 gw7Var, yk6 yk6Var) {
        super(yk6Var);
        this.p = gw7Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.o = obj;
        this.q |= Level.ALL_INT;
        return this.p.f(null, this);
    }
}
