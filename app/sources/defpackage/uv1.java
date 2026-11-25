package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class uv1 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ x8g c;

    public /* synthetic */ uv1(x8g x8gVar, byte b) {
        this.b = b;
        this.c = x8gVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        x8g x8gVar = this.c;
        rk5 rk5Var = (rk5) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                num.getClass();
                zi3.i(x8gVar, rk5Var, p45.i0(1));
                break;
            case 1:
                num.getClass();
                coj.l(x8gVar, rk5Var, p45.i0(1));
                break;
            case 2:
                int iIntValue = num.intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ofj ofjVar = ofj.p;
                    mx8 mx8Var = zfx.a;
                    ofjVar.o(this.c, null, null, null, c29.d, wceVar, 48, 12);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                int iIntValue2 = num.intValue();
                wce wceVar2 = (wce) rk5Var;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    ofj ofjVar2 = ofj.p;
                    mx8 mx8Var2 = zfx.a;
                    ofjVar2.a(this.c, a9g.b, null, null, m8g.ExtraLarge, f29.d, wceVar2, 25008, 8);
                } else {
                    wceVar2.w0();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ uv1(x8g x8gVar, int i, byte b) {
        this.b = b;
        this.c = x8gVar;
    }
}
