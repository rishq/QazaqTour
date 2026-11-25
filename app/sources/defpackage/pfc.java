package defpackage;

import ch.qos.logback.classic.Level;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class pfc extends yk6 {
    public Function2 h;
    public List i;
    public List j;
    public List k;
    public Iterator l;
    public bge m;
    public /* synthetic */ Object n;
    public final /* synthetic */ evg o;
    public int p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pfc(evg evgVar, yk6 yk6Var) {
        super(yk6Var);
        this.o = evgVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.n = obj;
        this.p |= Level.ALL_INT;
        return this.o.F(null, null, this);
    }
}
