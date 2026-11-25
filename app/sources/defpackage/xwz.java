package defpackage;

import android.content.Context;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xwz implements add {
    public final /* synthetic */ Context b;
    public final /* synthetic */ uhl c;
    public final /* synthetic */ uhl d;
    public final /* synthetic */ uhl e;
    public final /* synthetic */ uhl f;
    public final /* synthetic */ baw g;
    public final /* synthetic */ foj h;

    public xwz(Context context, uhl uhlVar, uhl uhlVar2, uhl uhlVar3, uhl uhlVar4, baw bawVar, foj fojVar) {
        this.b = context;
        this.c = uhlVar;
        this.d = uhlVar2;
        this.e = uhlVar3;
        this.f = uhlVar4;
        this.g = bawVar;
        this.h = fojVar;
    }

    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        rwz rwzVar = (rwz) obj;
        boolean z = rwzVar instanceof gwz;
        uhl uhlVar = this.c;
        if (z) {
            uhlVar.setValue((gwz) rwzVar);
        } else {
            boolean z2 = rwzVar instanceof owz;
            uhl uhlVar2 = this.d;
            if (z2) {
                uhlVar2.setValue((owz) rwzVar);
            } else {
                boolean z3 = rwzVar instanceof lwz;
                uhl uhlVar3 = this.e;
                if (z3) {
                    uhlVar3.setValue((lwz) rwzVar);
                } else if (rwzVar instanceof qwz) {
                    qwz qwzVar = (qwz) rwzVar;
                    this.f.setValue(qwzVar.b);
                    mk1 mk1VarA = p0n.a(this.b);
                    if (mk1VarA != null) {
                        ((car) this.g).c(mk1VarA, qwzVar.a, this.h);
                    }
                } else {
                    if (!Intrinsics.f(rwzVar, dwz.a)) {
                        k530.a();
                        return null;
                    }
                    uhlVar.setValue(ewz.a);
                    uhlVar2.setValue(mwz.a);
                    uhlVar3.setValue(hwz.a);
                }
            }
        }
        return Unit.a;
    }
}
