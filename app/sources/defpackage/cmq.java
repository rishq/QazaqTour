package defpackage;

import ch.qos.logback.classic.Level;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class cmq extends yk6 {
    public long h;
    public Collection i;
    public Iterator j;
    public g8h k;
    public Collection l;
    public /* synthetic */ Object m;
    public final /* synthetic */ hmq n;
    public int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cmq(hmq hmqVar, yk6 yk6Var) {
        super(yk6Var);
        this.n = hmqVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.m = obj;
        this.o |= Level.ALL_INT;
        return this.n.d(0L, this);
    }
}
