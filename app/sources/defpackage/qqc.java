package defpackage;

import ch.qos.logback.classic.Level;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qqc extends yk6 {
    public List h;
    public List i;
    public Object j;
    public Iterator k;
    public sqc l;
    public /* synthetic */ Object m;
    public final /* synthetic */ sqc n;
    public int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qqc(sqc sqcVar, yk6 yk6Var) {
        super(yk6Var);
        this.n = sqcVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.m = obj;
        this.o |= Level.ALL_INT;
        return this.n.d(null, this);
    }
}
