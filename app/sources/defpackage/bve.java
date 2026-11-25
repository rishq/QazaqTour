package defpackage;

import ch.qos.logback.classic.Level;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bve extends yk6 {
    public pau h;
    public List i;
    public Collection j;
    public Iterator k;
    public Collection l;
    public int m;
    public int n;
    public /* synthetic */ Object o;
    public final /* synthetic */ mpd p;
    public int q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bve(mpd mpdVar, yk6 yk6Var) {
        super(yk6Var);
        this.p = mpdVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.o = obj;
        this.q |= Level.ALL_INT;
        return this.p.t(0, this, null, null);
    }
}
