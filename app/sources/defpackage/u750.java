package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class u750 extends ot50 {
    private static final u750 zzb;
    private fw50 zzd = ot50.l();

    static {
        u750 u750Var = new u750();
        zzb = u750Var;
        ot50.q(u750.class, u750Var);
    }

    public static i750 t() {
        return (i750) zzb.h();
    }

    public static /* synthetic */ void v(u750 u750Var, ArrayList arrayList) {
        kc50 kc50Var = (kc50) u750Var.zzd;
        if (!kc50Var.d()) {
            int size = kc50Var.size();
            u750Var.zzd = kc50Var.m(size + size);
        }
        lb50.c(arrayList, u750Var.zzd);
    }

    @Override // defpackage.ot50
    public final Object e(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return ot50.n(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", v650.class});
        }
        if (i2 == 3) {
            return new u750();
        }
        if (i2 == 4) {
            return new i750();
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
