package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class peb implements Function2 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ eoh c;
    public final /* synthetic */ Function0 d;

    public /* synthetic */ peb(eoh eohVar, Function0 function0) {
        this.c = eohVar;
        this.d = function0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        Function0 function0 = this.d;
        eoh eohVar = this.c;
        rk5 rk5Var = (rk5) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                int iIntValue = num.intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    coj.m((doh) eohVar, function0, null, wceVar, 0);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                num.getClass();
                wv7.q(eohVar, function0, rk5Var, p45.i0(1));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ peb(eoh eohVar, Function0 function0, int i) {
        this.c = eohVar;
        this.d = function0;
    }
}
