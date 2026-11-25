package defpackage;

import ch.qos.logback.classic.Level;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class xj30 extends yk6 {
    public sb60 h;
    public File i;
    public String[] j;
    public String k;
    public int l;
    public int m;
    public /* synthetic */ Object n;
    public final /* synthetic */ sb60 o;
    public int p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xj30(sb60 sb60Var, yk6 yk6Var) {
        super(yk6Var);
        this.o = sb60Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.n = obj;
        this.p |= Level.ALL_INT;
        return this.o.z(0L, 0L, this);
    }
}
