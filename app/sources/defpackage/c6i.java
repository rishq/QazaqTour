package defpackage;

import ch.qos.logback.classic.Level;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class c6i extends yk6 {
    public lvw h;
    public String i;
    public lvw j;
    public lvw k;
    public List l;
    public Iterator m;
    public /* synthetic */ Object n;
    public final /* synthetic */ e6i o;
    public int p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c6i(e6i e6iVar, yk6 yk6Var) {
        super(yk6Var);
        this.o = e6iVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.n = obj;
        this.p |= Level.ALL_INT;
        return this.o.b(null, this);
    }
}
