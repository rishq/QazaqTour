package defpackage;

import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.ui.parks.b;
import java.util.List;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lmp extends yk6 {
    public cgp h;
    public lxm i;
    public i1r j;
    public mr5 k;
    public List l;
    public zcp m;
    public long n;
    public /* synthetic */ Object o;
    public final /* synthetic */ b p;
    public int q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lmp(b bVar, Continuation continuation) {
        super(continuation);
        this.p = bVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.o = obj;
        this.q |= Level.ALL_INT;
        return this.p.M6(null, this);
    }
}
