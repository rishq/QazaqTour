package defpackage;

import ch.qos.logback.classic.Level;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class oqc extends yk6 {
    public sqc h;
    public List i;
    public i020 j;
    public LinkedHashMap k;
    public /* synthetic */ Object l;
    public final /* synthetic */ sqc m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oqc(sqc sqcVar, yk6 yk6Var) {
        super(yk6Var);
        this.m = sqcVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.l = obj;
        this.n |= Level.ALL_INT;
        Object objB = this.m.b(null, this);
        return objB == vo6.COROUTINE_SUSPENDED ? objB : new gct(objB);
    }
}
