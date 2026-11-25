package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class f4b implements Function2 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ i4b c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ f4b(i4b i4bVar, boolean z, int i) {
        this.c = i4bVar;
        this.d = z;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ufx ufxVar;
        byte b = this.b;
        boolean z = this.d;
        i4b i4bVar = this.c;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (!wceVar.t0(1 & iIntValue, (iIntValue & 3) != 2)) {
                    wceVar.w0();
                } else if (z) {
                    wceVar.F0(-385073758);
                    hct hctVar = hct.k;
                    mx8 mx8Var = zfx.a;
                    hctVar.g(0, 2, wceVar, null, l29.d);
                    wceVar.w(false);
                } else if (i4bVar == null) {
                    wceVar.F0(-384935653);
                    vlf vlfVar = vlf.u;
                    apy apyVar = new apy("Details unavailable");
                    mx8 mx8Var2 = zfx.a;
                    vlfVar.I(apyVar, null, null, o29.d, null, 0, 0, null, null, null, wceVar, 0, 0, 1014);
                    wceVar.w(false);
                } else {
                    boolean z2 = i4bVar.d;
                    String str = i4bVar.b;
                    syi.m(jg3.d(wceVar, -384680523, "Name"), dpy.f(i4bVar.a), null, null, wceVar, 0, 12);
                    if (StringsKt.T(str)) {
                        wceVar.F0(-384312150);
                        wceVar.w(false);
                    } else {
                        syi.m(jg3.d(wceVar, -384504350, "Description"), dpy.f(str), null, null, wceVar, 0, 12);
                        wceVar.w(false);
                    }
                    syi.m(new apy("State"), dpy.f(i4bVar.e), null, null, wceVar, 0, 12);
                    apy apyVar2 = new apy("Enabled");
                    apy apyVarF = dpy.f(String.valueOf(z2));
                    if (z2) {
                        mx8 mx8Var3 = zfx.a;
                        ufxVar = q29.d;
                    } else {
                        mx8 mx8Var4 = zfx.a;
                        ufxVar = d29.d;
                    }
                    syi.m(apyVar2, apyVarF, null, ufxVar, wceVar, 0, 4);
                    syi.m(new apy("Rollout"), new apy(rr4.h(i4bVar.c, "%")), null, null, wceVar, 0, 12);
                    wceVar.w(false);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                p510.c(i4bVar, z, (rk5) obj, p45.i0(1));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ f4b(boolean z, i4b i4bVar) {
        this.d = z;
        this.c = i4bVar;
    }
}
