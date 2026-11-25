package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.collections.IndexedValue;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class o6d extends yk6 {
    public IndexedValue h;
    public oil i;
    public /* synthetic */ Object j;
    public final /* synthetic */ t040 k;
    public int l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o6d(t040 t040Var, yk6 yk6Var) {
        super(yk6Var);
        this.k = t040Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.j = obj;
        this.l |= Level.ALL_INT;
        return this.k.r(null, this);
    }
}
