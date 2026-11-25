package defpackage;

import ch.qos.logback.classic.Level;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class f1o extends yk6 {
    public ArrayList h;
    public List i;
    public Map j;
    public Map k;
    public Map l;
    public /* synthetic */ Object m;
    public final /* synthetic */ j1o n;
    public int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1o(j1o j1oVar, yk6 yk6Var) {
        super(yk6Var);
        this.n = j1oVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.m = obj;
        this.o |= Level.ALL_INT;
        return this.n.a(null, null, this);
    }
}
