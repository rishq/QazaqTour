package defpackage;

import ch.qos.logback.classic.Level;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class kqi extends yk6 {
    public long h;
    public boolean i;
    public List j;
    public h220 k;
    public List l;
    public /* synthetic */ Object m;
    public final /* synthetic */ ov9 n;
    public int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kqi(ov9 ov9Var, yk6 yk6Var) {
        super(yk6Var);
        this.n = ov9Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.m = obj;
        this.o |= Level.ALL_INT;
        return this.n.p0(0L, false, this);
    }
}
