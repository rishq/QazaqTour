package defpackage;

import ch.qos.logback.classic.Level;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bes extends yk6 {
    public Set h;
    public List i;
    public ArrayList j;
    public Iterator k;
    public Object l;
    public int m;
    public /* synthetic */ Object n;
    public final /* synthetic */ o84 o;
    public int p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bes(o84 o84Var, yk6 yk6Var) {
        super(yk6Var);
        this.o = o84Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.n = obj;
        this.p |= Level.ALL_INT;
        return this.o.v(null, this);
    }
}
