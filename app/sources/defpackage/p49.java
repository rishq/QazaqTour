package defpackage;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class p49 implements Function2 {
    public final /* synthetic */ byte b;
    public final Object c;
    public final Object d;

    public /* synthetic */ p49(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0027  */
    /* JADX WARN: Code duplicated, block: B:25:0x009f  */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        boolean z = false;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                cw3 cw3Var = (cw3) obj3;
                eh8 eh8Var = (eh8) obj2;
                if (Intrinsics.f((eh8) obj, (cw3) obj4) && Intrinsics.f(eh8Var, cw3Var)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1:
                rk5 rk5Var = (rk5) obj;
                if ((((Number) obj2).intValue() & 3) == 2) {
                    wce wceVar = (wce) rk5Var;
                    if (wceVar.W()) {
                        wceVar.w0();
                    } else {
                        ((od9) obj4).i.invoke((nml) obj3, rk5Var, 0);
                    }
                } else {
                    ((od9) obj4).i.invoke((nml) obj3, rk5Var, 0);
                }
                return Unit.a;
            case 2:
                return (d5f) ((iqc) obj4).invoke((twh) obj, ((tfg) obj3).b.get(((Number) obj2).intValue()));
            case 3:
                return (d5f) ((iqc) obj4).invoke((twh) obj, ((tfg) obj3).b.get(((Number) obj2).intValue()));
            case 4:
                return (d5f) ((hpg) obj4).invoke((twh) obj, ((List) obj3).get(((Number) obj2).intValue()));
            default:
                rk5 rk5Var2 = (rk5) obj;
                nml nmlVar = (nml) obj4;
                if ((((Number) obj2).intValue() & 3) == 2) {
                    wce wceVar2 = (wce) rk5Var2;
                    if (wceVar2.W()) {
                        wceVar2.w0();
                    } else {
                        enl enlVar = nmlVar.c;
                        enlVar.getClass();
                        ((pj5) enlVar).h.invoke((ic1) obj3, nmlVar, rk5Var2, 0);
                    }
                } else {
                    enl enlVar2 = nmlVar.c;
                    enlVar2.getClass();
                    ((pj5) enlVar2).h.invoke((ic1) obj3, nmlVar, rk5Var2, 0);
                }
                return Unit.a;
        }
    }
}
