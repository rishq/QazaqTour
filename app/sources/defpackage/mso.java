package defpackage;

import ch.qos.logback.classic.Level;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class mso extends yk6 {
    public Function2 h;
    public nso i;
    public h1j j;
    public Collection k;
    public Iterator l;
    public oo00 m;
    public int[] n;
    public Collection o;
    public Iterator p;
    public Collection q;
    public Collection r;
    public /* synthetic */ Object s;
    public final /* synthetic */ nso t;
    public int u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mso(nso nsoVar, yk6 yk6Var) {
        super(yk6Var);
        this.t = nsoVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.s = obj;
        this.u |= Level.ALL_INT;
        return this.t.b(null, this);
    }
}
