package defpackage;

import ch.qos.logback.classic.Level;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class p3c extends yk6 {
    public ArrayList h;
    public vrb i;
    public wrb j;
    public nsb k;
    public wc5 l;
    public lxm m;
    public Object n;
    public boolean o;
    public boolean p;
    public /* synthetic */ Object q;
    public final /* synthetic */ q3c r;
    public int s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p3c(q3c q3cVar, yk6 yk6Var) {
        super(yk6Var);
        this.r = q3cVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.q = obj;
        this.s |= Level.ALL_INT;
        return this.r.j7(null, null, null, false, false, null, null, null, this);
    }
}
