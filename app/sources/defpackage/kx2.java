package defpackage;

import ch.qos.logback.classic.Level;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class kx2 extends yk6 {
    public Iterator h;
    public int i;
    public /* synthetic */ Object j;
    public int k;

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.j = obj;
        this.k |= Level.ALL_INT;
        return gn1.K(null, this);
    }
}
