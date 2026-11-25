package defpackage;

import ch.qos.logback.classic.Level;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class tme extends yk6 {
    public List h;
    public List i;
    public Map j;
    public Iterator k;
    public Map l;
    public Object m;
    public /* synthetic */ Object n;
    public final /* synthetic */ ume o;
    public int p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tme(ume umeVar, yk6 yk6Var) {
        super(yk6Var);
        this.o = umeVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.n = obj;
        this.p |= Level.ALL_INT;
        return this.o.a(null, this);
    }
}
