package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ah8 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ah8(x8g x8gVar, int i, int i2) {
        this.b = (byte) 3;
        this.d = x8gVar;
        this.c = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        boolean z = this.c;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                cb60.e((gf30) obj3, z, l7l.b, (rk5) obj, p45.i0(7));
                break;
            case 1:
                ((Integer) obj2).getClass();
                j61.p((agj) obj3, z, (rk5) obj, p45.i0(1));
                break;
            case 2:
                sxq sxqVar = (sxq) obj3;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    evg.i.C(((qxq) sxqVar).a.g, m8g.Medium, null, Boolean.valueOf(z), wceVar, 24624, 4);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                zti.g((x8g) obj3, (rk5) obj, p45.i0(1), z ? 1 : 0);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ ah8(sxq sxqVar, boolean z) {
        this.b = (byte) 2;
        this.d = sxqVar;
        this.c = z;
    }

    public /* synthetic */ ah8(Object obj, boolean z, int i, byte b) {
        this.b = b;
        this.d = obj;
        this.c = z;
    }
}
