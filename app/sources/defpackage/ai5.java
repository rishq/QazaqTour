package defpackage;

import java.util.Locale;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ai5 extends unh implements y3e {
    public final /* synthetic */ byte h = 1;
    public final /* synthetic */ int i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ai5(int i) {
        super(3);
        gh5 gh5Var = di5.a;
        this.i = i;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0052  */
    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.h;
        int i = this.i;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj2;
                int iIntValue = ((Number) obj3).intValue();
                ((jdu) obj).getClass();
                if ((iIntValue & 81) == 16) {
                    wce wceVar = (wce) rk5Var;
                    if (wceVar.W()) {
                        wceVar.w0();
                    } else {
                        String upperCase = uq50.d0(rk5Var, i).toUpperCase(Locale.ROOT);
                        upperCase.getClass();
                        wmy.c(upperCase, null, 0L, 0L, null, 0L, 0L, 0, false, 0, null, null, rk5Var, 0, 65534);
                    }
                } else {
                    String upperCase2 = uq50.d0(rk5Var, i).toUpperCase(Locale.ROOT);
                    upperCase2.getClass();
                    wmy.c(upperCase2, null, 0L, 0L, null, 0L, 0L, 0, false, 0, null, null, rk5Var, 0, 65534);
                }
                break;
            default:
                ((Number) obj3).intValue();
                ((od1) obj).getClass();
                di5.a.invoke((rk5) obj2, Integer.valueOf((i >> 15) & 14));
                break;
        }
        return Unit.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ai5(int i, int i2) {
        super(3);
        this.i = i;
    }
}
