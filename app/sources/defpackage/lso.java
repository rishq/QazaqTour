package defpackage;

import ch.qos.logback.classic.Level;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class lso extends yk6 {
    public Function2 h;
    public nso i;
    public h1j j;
    public Collection k;
    public Iterator l;
    public oo00 m;
    public List n;
    public List o;
    public Iterator p;
    public Object q;
    public Collection r;
    public int s;
    public int t;
    public /* synthetic */ Object u;
    public final /* synthetic */ nso v;
    public int w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lso(nso nsoVar, yk6 yk6Var) {
        super(yk6Var);
        this.v = nsoVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.u = obj;
        this.w |= Level.ALL_INT;
        return this.v.a(null, this);
    }
}
