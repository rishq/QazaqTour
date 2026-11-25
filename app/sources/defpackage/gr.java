package defpackage;

import kotlin.Pair;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class gr implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ks c;

    public /* synthetic */ gr(ks ksVar, byte b) {
        this.b = b;
        this.c = ksVar;
    }

    /* JADX WARN: Code duplicated, block: B:63:0x012e  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean z;
        byte b = this.b;
        ks ksVar = this.c;
        switch (b) {
            case 0:
                return ksVar.g();
            case 1:
                return Boolean.valueOf(ksVar.a.e() > ksVar.a.d().d());
            case 2:
                return Boolean.valueOf(ksVar.f() > 0.0f);
            case 3:
                return Integer.valueOf(ksVar.k.g());
            case 4:
                return (Integer) ksVar.h().get(ksVar.g());
            case 5:
                if (((Boolean) ((nqw) ksVar.p).getValue()).booleanValue()) {
                    e21 e21Var = ksVar.a;
                    float fE = e21Var.d().e(((nqw) e21Var.h).getValue());
                    z = !Float.isNaN(fE) && Math.abs(ksVar.i() - fE) < 0.5f;
                }
                return Boolean.valueOf(z);
            case 6:
                return new Pair((es) ((nqw) ksVar.q).getValue(), Integer.valueOf(ksVar.r.g()));
            case 7:
                return Boolean.valueOf(ksVar.g() == f7w.Expanded && ksVar.m.g() > 0.0f);
            case 8:
                return ksVar.g();
            case 9:
                f7w f7wVar = f7w.Collapsed;
                f7wVar.getClass();
                Integer num = (Integer) ksVar.h().get(f7wVar);
                return Boolean.valueOf(ksVar.l() > ((float) (num != null ? num.intValue() : 0)) + 0.5f);
            case 10:
                return Float.valueOf(ksVar.e(f7w.Collapsed, f7w.MidExpanded));
            case 11:
                return Float.valueOf(ksVar.e(f7w.MidExpanded, f7w.Expanded));
            case 12:
                return Float.valueOf(ksVar.e(f7w.Collapsed, f7w.MidExpanded));
            case 13:
                return Float.valueOf(ksVar.e(f7w.MidExpanded, f7w.Expanded));
            case 14:
                return ksVar.g();
            case 15:
                return Integer.valueOf(gmk.b(ksVar.l()));
            case 16:
                return ksVar.g();
            case 17:
                return ksVar.g();
            case 18:
                return new Pair(ksVar.k(), ksVar.g());
            case 19:
                return ksVar.g();
            case 20:
                return Float.valueOf(ksVar.e(f7w.Collapsed, f7w.MidExpanded));
            case 21:
                return Float.valueOf(ksVar.e(f7w.MidExpanded, f7w.Expanded));
            default:
                float fI = ksVar.i();
                return Float.valueOf(fI >= 0.0f ? fI : 0.0f);
        }
    }
}
