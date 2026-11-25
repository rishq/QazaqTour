package defpackage;

import ch.qos.logback.classic.Level;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ule extends yk6 {
    public lvw h;
    public List i;
    public kpc j;
    public oxe k;
    public lvw l;
    public String m;
    public lvw n;
    public lvw o;
    public Collection p;
    public Iterator q;
    public boolean r;
    public /* synthetic */ Object s;
    public final /* synthetic */ zt9 t;
    public int u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ule(zt9 zt9Var, yk6 yk6Var) {
        super(yk6Var);
        this.t = zt9Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.s = obj;
        this.u |= Level.ALL_INT;
        return this.t.g(null, null, null, null, this);
    }
}
