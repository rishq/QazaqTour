package defpackage;

import ch.qos.logback.classic.Level;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class thu extends yk6 {
    public ArrayList h;
    public Object i;
    public j020 j;
    public Iterator k;
    public /* synthetic */ Object l;
    public final /* synthetic */ unm m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public thu(unm unmVar, yk6 yk6Var) {
        super(yk6Var);
        this.m = unmVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.l = obj;
        this.n |= Level.ALL_INT;
        Object objK0 = this.m.K0(null, this);
        return objK0 == vo6.COROUTINE_SUSPENDED ? objK0 : new gct(objK0);
    }
}
