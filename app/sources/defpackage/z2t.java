package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class z2t implements f8i {
    public final /* synthetic */ j7i b;
    public final /* synthetic */ els c;
    public final /* synthetic */ to6 d;
    public final /* synthetic */ j7i e;
    public final /* synthetic */ d74 f;
    public final /* synthetic */ oil g;
    public final /* synthetic */ Function2 h;

    public z2t(j7i j7iVar, els elsVar, to6 to6Var, j7i j7iVar2, d74 d74Var, oil oilVar, Function2 function2) {
        this.b = j7iVar;
        this.c = elsVar;
        this.d = to6Var;
        this.e = j7iVar2;
        this.f = d74Var;
        this.g = oilVar;
        this.h = function2;
    }

    @Override // defpackage.f8i
    public final void z4(l8i l8iVar, j7i j7iVar) {
        j7i j7iVar2 = this.b;
        els elsVar = this.c;
        if (j7iVar == j7iVar2) {
            elsVar.b = ln1.f0(this.d, null, null, new ffd(this.g, this.h, (Continuation) null), 3);
            return;
        }
        if (j7iVar == this.e) {
            m7h m7hVar = (m7h) elsVar.b;
            if (m7hVar != null) {
                m7hVar.a(null);
            }
            elsVar.b = null;
        }
        if (j7iVar == j7i.ON_DESTROY) {
            ect ectVar = gct.c;
            this.f.resumeWith(Unit.a);
        }
    }
}
