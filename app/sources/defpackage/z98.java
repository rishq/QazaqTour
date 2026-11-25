package defpackage;

import ch.qos.logback.classic.Level;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class z98 extends yk6 {
    public boolean h;
    public Object i;
    public els j;
    public Serializable k;
    public int l;
    public /* synthetic */ Object m;
    public final /* synthetic */ ca8 n;
    public int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z98(ca8 ca8Var, yk6 yk6Var) {
        super(yk6Var);
        this.n = ca8Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.m = obj;
        this.o |= Level.ALL_INT;
        return this.n.h(false, this);
    }
}
