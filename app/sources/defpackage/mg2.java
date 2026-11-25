package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class mg2 implements a4e {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ Function1 c;
    public final /* synthetic */ dk2 d;
    public final /* synthetic */ o7l e;

    public /* synthetic */ mg2(dk2 dk2Var, o7l o7lVar, Function1 function1) {
        this.d = dk2Var;
        this.e = o7lVar;
        this.c = function1;
    }

    @Override // defpackage.a4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.b;
        Function1 function1 = this.c;
        o7l o7lVar = this.e;
        dk2 dk2Var = this.d;
        rk5 rk5Var = (rk5) obj3;
        sh5.v((Integer) obj4, (ic1) obj, (nml) obj2);
        switch (b) {
            case 0:
                wce wceVar = (wce) rk5Var;
                boolean zH = wceVar.h(function1);
                Object objO0 = wceVar.o0();
                if (zH || objO0 == qk5.a) {
                    objO0 = new qq(function1, (byte) 11);
                    wceVar.R0(objO0);
                }
                e250.j(0, dk2Var, wceVar, o7lVar, (Function1) objO0);
                break;
            case 1:
                cd2.l(0, dk2Var, rk5Var, o7lVar, function1);
                break;
            default:
                mri.c(0, dk2Var, rk5Var, o7lVar, function1);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ mg2(dk2 dk2Var, Function1 function1, o7l o7lVar) {
        this.d = dk2Var;
        this.c = function1;
        this.e = o7lVar;
    }

    public /* synthetic */ mg2(Function1 function1, dk2 dk2Var, o7l o7lVar) {
        this.c = function1;
        this.d = dk2Var;
        this.e = o7lVar;
    }
}
