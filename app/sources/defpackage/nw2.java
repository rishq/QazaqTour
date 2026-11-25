package defpackage;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class nw2 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ nw2(tfg tfgVar, int i, int i2, hb1 hb1Var, jai jaiVar) {
        this.b = (byte) 8;
        this.f = tfgVar;
        this.c = i;
        this.e = i2;
        this.g = hb1Var;
        this.d = jaiVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.e;
        Object obj3 = this.d;
        Object obj4 = this.g;
        Object obj5 = this.f;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                wv7.b((qw2) obj5, this.c, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(i | 1));
                return Unit.a;
            case 1:
                ((Integer) obj2).getClass();
                oo3.c((nf5) obj5, (SnapshotStateList) obj4, this.c, (o7l) obj3, (rk5) obj, p45.i0(i | 1));
                return Unit.a;
            case 2:
                ((Integer) obj2).getClass();
                gn1.c((String) obj5, (riy) obj4, (xfx) obj3, this.c, (rk5) obj, p45.i0(i | 1));
                return Unit.a;
            case 3:
                ((Integer) obj2).getClass();
                hj30.o((h0p) obj5, this.c, (String) obj4, (String) obj3, (rk5) obj, p45.i0(1 | i));
                return Unit.a;
            case 4:
                ((Integer) obj2).getClass();
                xfj.b((List) obj5, this.c, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(1 | i));
                return Unit.a;
            case 5:
                ((Integer) obj2).getClass();
                nel.a((e7v) obj5, (b9f) obj4, this.c, (o7l) obj3, (rk5) obj, p45.i0(1 | i));
                return Unit.a;
            case 6:
                ((Integer) obj2).getClass();
                ((e0t) obj5).u(this.c, this.e, (o7l) obj3, (ufx) obj4, (rk5) obj, p45.i0(55));
                return Unit.a;
            case 7:
                List list = (List) obj4;
                id20 id20Var = (id20) obj3;
                int iIntValue = ((Integer) obj).intValue();
                double dDoubleValue = ((Double) obj2).doubleValue();
                if (((id20) obj5).l(iIntValue) == 0.0d) {
                    return Double.valueOf(0.0d);
                }
                yar yarVar = (yar) list.get(iIntValue);
                yar yarVar2 = yar.Decreasing;
                int i2 = this.c;
                if (yarVar == yarVar2) {
                    return Double.valueOf(Math.pow(1.0d - (((double) i2) / ((double) Math.max(1, i - 1))), 2.0d) * id20Var.l(iIntValue));
                }
                double dMax = i > 4 ? Math.max(0.15d, Math.min(0.75d, dDoubleValue)) : 0.15d;
                double d = i <= 4 ? 0.5d : 0.25d;
                int i3 = i - 1;
                double dAbs = ((double) Math.abs(i2 - gmk.a(((double) i3) * dMax))) / ((double) Math.max(1, i3));
                return Double.valueOf(Math.pow(1.0d - dAbs, 2.0d) * id20Var.l(iIntValue) * Math.max(0.0d, 1.0d - (dAbs / d)) * dMax);
            default:
                tfg tfgVar = (tfg) obj5;
                hb1 hb1Var = (hb1) obj4;
                jai jaiVar = (jai) obj3;
                rk5 rk5Var = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    w2l.p.M0(tfgVar, this.c, this.e, ((Number) hb1Var.e()).floatValue(), ln1.G0(jaiVar.e, wceVar), jaiVar.f, jaiVar.a.a(wceVar, 0).a, jaiVar.b.a(wceVar, 0).a, wceVar, 100663296);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
        }
    }

    public /* synthetic */ nw2(byte b, int i, int i2, Object obj, Object obj2, Object obj3) {
        this.b = b;
        this.f = obj;
        this.c = i;
        this.g = obj2;
        this.d = obj3;
        this.e = i2;
    }

    public /* synthetic */ nw2(byte b, int i, int i2, o7l o7lVar, Object obj, Object obj2) {
        this.b = b;
        this.f = obj;
        this.g = obj2;
        this.c = i;
        this.d = o7lVar;
        this.e = i2;
    }

    public /* synthetic */ nw2(e0t e0tVar, int i, int i2, o7l o7lVar, ufx ufxVar, int i3) {
        this.b = (byte) 6;
        this.f = e0tVar;
        this.c = i;
        this.e = i2;
        this.d = o7lVar;
        this.g = ufxVar;
    }

    public /* synthetic */ nw2(id20 id20Var, List list, int i, int i2, id20 id20Var2) {
        this.b = (byte) 7;
        this.f = id20Var;
        this.g = list;
        this.c = i;
        this.e = i2;
        this.d = id20Var2;
    }

    public /* synthetic */ nw2(String str, riy riyVar, xfx xfxVar, int i, int i2) {
        this.b = (byte) 2;
        this.f = str;
        this.g = riyVar;
        this.d = xfxVar;
        this.c = i;
        this.e = i2;
    }
}
