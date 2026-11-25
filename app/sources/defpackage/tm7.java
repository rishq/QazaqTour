package defpackage;

import ch.qos.logback.classic.Level;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class tm7 extends yk6 {
    public yq7 h;
    public kb7 i;
    public Iterator j;
    public /* synthetic */ Object k;
    public final /* synthetic */ yq7 l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tm7(yq7 yq7Var, yk6 yk6Var) {
        super(yk6Var);
        this.l = yq7Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.k = obj;
        this.m |= Level.ALL_INT;
        Object objL6 = this.l.L6(this);
        return objL6 == vo6.COROUTINE_SUSPENDED ? objL6 : new gct(objL6);
    }
}
