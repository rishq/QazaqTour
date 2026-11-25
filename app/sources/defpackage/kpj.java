package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class kpj extends unh implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ int i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kpj(int i, int i2, byte b) {
        super(2);
        this.h = b;
        this.i = i;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0028  */
    /* JADX WARN: Code duplicated, block: B:19:0x0069  */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.h;
        int i = this.i;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                if ((((Number) obj2).intValue() & 11) == 2) {
                    wce wceVar = (wce) rk5Var;
                    if (wceVar.W()) {
                        wceVar.w0();
                    } else {
                        wmy.c(uq50.d0(rk5Var, i), null, 0L, 0L, grd.k, 0L, 0L, 0, false, 0, null, null, rk5Var, 196608, 65502);
                    }
                } else {
                    wmy.c(uq50.d0(rk5Var, i), null, 0L, 0L, grd.k, 0L, 0L, 0, false, 0, null, null, rk5Var, 196608, 65502);
                }
                break;
            default:
                rk5 rk5Var2 = (rk5) obj;
                if ((((Number) obj2).intValue() & 11) == 2) {
                    wce wceVar2 = (wce) rk5Var2;
                    if (wceVar2.W()) {
                        wceVar2.w0();
                    } else {
                        wmy.c(uq50.d0(rk5Var2, i), null, 0L, 0L, null, 0L, 0L, 0, false, 0, null, null, rk5Var2, 0, 65534);
                    }
                } else {
                    wmy.c(uq50.d0(rk5Var2, i), null, 0L, 0L, null, 0L, 0L, 0, false, 0, null, null, rk5Var2, 0, 65534);
                }
                break;
        }
        return Unit.a;
    }
}
