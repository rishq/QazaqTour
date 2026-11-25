package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ds implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ks c;

    public /* synthetic */ ds(ks ksVar, int i) {
        this.b = (byte) 2;
        this.c = ksVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        ks ksVar = this.c;
        switch (b) {
            case 0:
                float fFloatValue = ((Float) obj).floatValue();
                ((Float) obj2).getClass();
                ksVar.i.h(fFloatValue);
                break;
            case 1:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    s2l s2lVar = s2l.d;
                    mx8 mx8Var = zfx.a;
                    x19 x19Var = x19.d;
                    boolean zH = wceVar.h(ksVar);
                    Object objO0 = wceVar.o0();
                    if (zH || objO0 == qk5.a) {
                        objO0 = new uq(ksVar, (byte) 8);
                        wceVar.R0(objO0);
                    }
                    s2lVar.y(384, 0, wceVar, ln1.Z(l7l.b, (Function1) objO0), x19Var);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                pgj.q(ksVar, (rk5) obj, p45.i0(1));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ ds(ks ksVar, byte b) {
        this.b = b;
        this.c = ksVar;
    }
}
