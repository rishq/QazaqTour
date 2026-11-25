package defpackage;

import ch.qos.logback.classic.Level;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qm9 extends yk6 {
    public qzi h;
    public fy10 i;
    public h220 j;
    public l8i k;
    public Iterator l;
    public /* synthetic */ Object m;
    public final /* synthetic */ o38 n;
    public int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qm9(o38 o38Var, yk6 yk6Var) {
        super(yk6Var);
        this.n = o38Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.m = obj;
        this.o |= Level.ALL_INT;
        return this.n.d(null, null, null, null, this);
    }
}
