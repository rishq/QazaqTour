package defpackage;

import ch.qos.logback.classic.Level;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class cag extends yk6 {
    public Object h;
    public els i;
    public els j;
    public List k;
    public Iterator l;
    public String m;
    public /* synthetic */ Object n;
    public final /* synthetic */ q3y o;
    public int p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cag(q3y q3yVar, yk6 yk6Var) {
        super(yk6Var);
        this.o = q3yVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.n = obj;
        this.p |= Level.ALL_INT;
        return this.o.D(this);
    }
}
