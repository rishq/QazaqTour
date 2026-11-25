package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class kic implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ o7l c;
    public final /* synthetic */ tfg d;
    public final /* synthetic */ c4e e;

    public /* synthetic */ kic(o7l o7lVar, tfg tfgVar, c4e c4eVar) {
        this.b = (byte) 1;
        this.c = o7lVar;
        this.d = tfgVar;
        this.e = c4eVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        o7l o7lVar = this.c;
        c4e c4eVar = this.e;
        tfg tfgVar = this.d;
        rk5 rk5Var = (rk5) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                num.getClass();
                nn1.j(tfgVar, c4eVar, o7lVar, rk5Var, p45.i0(1));
                break;
            case 1:
                int iIntValue = num.intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    nn1.j(tfgVar, c4eVar, ut3.J0(this.c, 0.0f, 72.0f, 0.0f, 0.0f, 13), wceVar, 0);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                num.getClass();
                ta20.d(tfgVar, c4eVar, o7lVar, rk5Var, p45.i0(385));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ kic(tfg tfgVar, c4e c4eVar, o7l o7lVar, int i, byte b) {
        this.b = b;
        this.d = tfgVar;
        this.e = c4eVar;
        this.c = o7lVar;
    }
}
