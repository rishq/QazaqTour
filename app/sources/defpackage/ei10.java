package defpackage;

import android.content.Context;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ei10 implements eor {
    public final ew6 a;
    public final eor b;
    public final eor c;
    public final cwu d;
    public final eor e;
    public final eor f;
    public final eor g;

    public ei10(ew6 ew6Var, eor eorVar, eor eorVar2, cwu cwuVar, eor eorVar3, eor eorVar4, eor eorVar5) {
        this.a = ew6Var;
        this.b = eorVar;
        this.c = eorVar2;
        this.d = cwuVar;
        this.e = eorVar3;
        this.f = eorVar4;
        this.g = eorVar5;
    }

    @Override // defpackage.eor
    public final Object get() {
        Context context = (Context) this.a.b;
        m2l m2lVar = (m2l) this.b.get();
        tfu tfuVar = (tfu) this.c.get();
        rt60 rt60Var = (rt60) this.d.get();
        Executor executor = (Executor) this.e.get();
        tfu tfuVar2 = (tfu) this.f.get();
        qyx qyxVar = new qyx((byte) 5);
        qyx qyxVar2 = new qyx((byte) 4);
        tfu tfuVar3 = (tfu) this.g.get();
        iu iuVar = new iu();
        iuVar.a = context;
        iuVar.b = m2lVar;
        iuVar.c = tfuVar;
        iuVar.d = rt60Var;
        iuVar.e = executor;
        iuVar.f = tfuVar2;
        iuVar.g = qyxVar;
        iuVar.h = qyxVar2;
        iuVar.i = tfuVar3;
        return iuVar;
    }
}
