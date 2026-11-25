package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h71 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ zhl c;
    public final /* synthetic */ uhl d;
    public final /* synthetic */ zyu e;
    public final /* synthetic */ o7l f;
    public final /* synthetic */ gh5 g;

    public /* synthetic */ h71(zhl zhlVar, uhl uhlVar, zyu zyuVar, o7l o7lVar, gh5 gh5Var, int i) {
        this.b = (byte) 2;
        this.c = zhlVar;
        this.d = uhlVar;
        this.e = zyuVar;
        this.f = o7lVar;
        this.g = gh5Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    zti.d(this.c, this.d, this.e, this.f, this.g, wceVar, 48);
                } else {
                    wceVar.w0();
                }
                break;
            case 1:
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    s2l.n.q(this.c, this.d, this.e, this.f, this.g, wceVar2, 196656);
                } else {
                    wceVar2.w0();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                zti.d(this.c, this.d, this.e, this.f, this.g, (rk5) obj, p45.i0(49));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ h71(zhl zhlVar, uhl uhlVar, zyu zyuVar, o7l o7lVar, gh5 gh5Var, byte b) {
        this.b = b;
        this.c = zhlVar;
        this.d = uhlVar;
        this.e = zyuVar;
        this.f = o7lVar;
        this.g = gh5Var;
    }
}
