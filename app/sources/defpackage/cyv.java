package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class cyv implements Function2 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ bpy c;
    public final /* synthetic */ bpy d;
    public final /* synthetic */ Function0 e;

    public /* synthetic */ cyv(bpy bpyVar, bpy bpyVar2, Function0 function0) {
        this.c = bpyVar;
        this.d = bpyVar2;
        this.e = function0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        rk5 rk5Var = (rk5) obj;
        Integer num = (Integer) obj2;
        switch (this.b) {
            case 0:
                int iIntValue = num.intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    Object objO0 = wceVar.o0();
                    pk5 pk5Var = qk5.a;
                    Object obj3 = objO0;
                    if (objO0 == pk5Var) {
                        zhl zhlVar = new zhl(Boolean.FALSE);
                        zhlVar.q0(Boolean.TRUE);
                        wceVar.R0(zhlVar);
                        obj3 = zhlVar;
                    }
                    zhl zhlVar2 = (zhl) obj3;
                    Object objO1 = wceVar.o0();
                    if (objO1 == pk5Var) {
                        objO1 = new qhv((byte) 11);
                        wceVar.R0(objO1);
                    }
                    ipa ipaVarA = bpa.p(1, (Function1) objO1).a(bpa.f(null, 3));
                    Object objO2 = wceVar.o0();
                    if (objO2 == pk5Var) {
                        objO2 = new qhv((byte) 12);
                        wceVar.R0(objO2);
                    }
                    j740.d(zhlVar2, null, ipaVarA, bpa.t(1, (Function1) objO2).a(bpa.g(null, 3)), null, szr.K(-1602278275, wceVar, new kzh((Object) this.c, (Object) zhlVar2, (Object) this.d, (Object) this.e, (byte) 29)), wceVar, 200064, 18);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                num.getClass();
                p2j.s(this.c, this.d, this.e, rk5Var, p45.i0(1));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ cyv(bpy bpyVar, bpy bpyVar2, Function0 function0, int i) {
        this.c = bpyVar;
        this.d = bpyVar2;
        this.e = function0;
    }
}
