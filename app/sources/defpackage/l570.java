package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class l570 extends mu40 {
    private static final l570 zzb;
    private byte zze = 2;
    private ay40 zzd = fd50.e;

    static {
        l570 l570Var = new l570();
        zzb = l570Var;
        mu40.i(l570.class, l570Var);
    }

    public static nv60 l() {
        return (nv60) ((xs40) zzb.c(5, null));
    }

    public static void m(l570 l570Var, ArrayList arrayList) {
        ay40 ay40VarF = l570Var.zzd;
        if (!((l240) ay40VarF).b) {
            ay40VarF = mu40.f(ay40VarF);
            l570Var.zzd = ay40VarF;
        }
        v140.b(arrayList, ay40VarF);
    }

    @Override // defpackage.mu40
    public final Object c(int i, mu40 mu40Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zze);
        }
        if (i2 == 2) {
            return new ud50(zzb, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001Л", new Object[]{"zzd", t470.class});
        }
        if (i2 == 3) {
            return new l570();
        }
        if (i2 == 4) {
            return new nv60(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zze = mu40Var == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
