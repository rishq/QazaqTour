package defpackage;

import ch.qos.logback.classic.Level;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class oi00 extends yk6 {
    public lvw h;
    public Set i;
    public Iterator j;
    public ki00 k;
    public Iterator l;
    public /* synthetic */ Object m;
    public final /* synthetic */ f2w n;
    public int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oi00(f2w f2wVar, yk6 yk6Var) {
        super(yk6Var);
        this.n = f2wVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.m = obj;
        this.o |= Level.ALL_INT;
        return this.n.G(null, null, this);
    }
}
