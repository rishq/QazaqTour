package defpackage;

import ch.qos.logback.classic.Level;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hmi extends yk6 {
    public List h;
    public ArrayList i;
    public mli j;
    public nli k;
    public long l;
    public /* synthetic */ Object m;
    public final /* synthetic */ imi n;
    public int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hmi(imi imiVar, yk6 yk6Var) {
        super(yk6Var);
        this.n = imiVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.m = obj;
        this.o |= Level.ALL_INT;
        return this.n.F6(null, 0L, null, this);
    }
}
