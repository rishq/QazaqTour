package defpackage;

import ch.qos.logback.classic.Level;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class rve extends yk6 {
    public pau h;
    public List i;
    public List j;
    public List k;
    public Iterator l;
    public /* synthetic */ Object m;
    public final /* synthetic */ pxm n;
    public int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rve(pxm pxmVar, yk6 yk6Var) {
        super(yk6Var);
        this.n = pxmVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.m = obj;
        this.o |= Level.ALL_INT;
        return this.n.y(this, null, null);
    }
}
