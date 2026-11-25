package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class okk implements y3e {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ okk(int i, int i2, Function0 function0) {
        this.c = i;
        this.d = i2;
        this.e = function0;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.b;
        Object obj4 = this.e;
        switch (b) {
            case 0:
                ook ookVar = (ook) obj;
                znk znkVar = (znk) obj2;
                ookVar.getClass();
                znkVar.getClass();
                jdq jdqVarS = znkVar.S(((b96) obj3).a);
                return ook.w0(ookVar, jdqVarS.b, jdqVarS.c, new gl4((guh) obj4, this.c, jdqVarS, this.d));
            default:
                Function0 function0 = (Function0) obj4;
                rk5 rk5Var = (rk5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((od1) obj).getClass();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                    k220.c(this.c, this.d, function0, null, wceVar, 0);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
        }
    }

    public /* synthetic */ okk(guh guhVar, int i, int i2) {
        this.e = guhVar;
        this.c = i;
        this.d = i2;
    }
}
