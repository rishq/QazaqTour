package defpackage;

import ch.qos.logback.classic.Level;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class a3i extends yk6 {
    public boolean h;
    public boolean i;
    public boolean j;
    public List k;
    public /* synthetic */ Object l;
    public final /* synthetic */ b3i m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a3i(b3i b3iVar, yk6 yk6Var) {
        super(yk6Var);
        this.m = b3iVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.l = obj;
        this.n |= Level.ALL_INT;
        return this.m.a(false, false, false, this);
    }
}
