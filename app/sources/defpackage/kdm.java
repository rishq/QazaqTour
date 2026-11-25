package defpackage;

import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.ui.navigator.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class kdm extends yk6 {
    public h40 h;
    public /* synthetic */ Object i;
    public final /* synthetic */ a j;
    public int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kdm(a aVar, yk6 yk6Var) {
        super(yk6Var);
        this.j = aVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.i = obj;
        this.k |= Level.ALL_INT;
        return this.j.K6(this);
    }
}
