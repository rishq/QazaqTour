package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class eit {
    public final hz0 a;

    public eit(hz0 hz0Var) {
        hz0Var.getClass();
        this.a = hz0Var;
    }

    public final void a(pjt pjtVar, Long l, Long l2, Long l3, String str, Float f, qr0 qr0Var) {
        pjtVar.getClass();
        qr0Var.getClass();
        this.a.b(new qjt(l2, null, str != null ? str.substring(0, Math.min(200, str.length())) : null, null, f != null ? Long.valueOf((long) f.floatValue()) : null, l, qr0Var, l3, pjtVar.toAnalyticsEnum()));
    }

    public final void b(Long l) {
        this.a.b(new ljt(l));
    }

    public final void c(int i, String str, Long l, qr0 qr0Var, Integer num) {
        gr0 gr0Var;
        qr0Var.getClass();
        nit nitVar = new nit(true, fit.a(null), 0L, l);
        hz0 hz0Var = this.a;
        hz0Var.b(nitVar);
        long j = i;
        long jB = fit.b(str);
        int serverValue = xe9.EASY.getServerValue();
        if (num != null && num.intValue() == serverValue) {
            gr0Var = gr0.Easy;
        } else {
            int serverValue2 = xe9.MODERATE.getServerValue();
            if (num != null && num.intValue() == serverValue2) {
                gr0Var = gr0.Moderate;
            } else {
                int serverValue3 = xe9.HARD.getServerValue();
                if (num != null && num.intValue() == serverValue3) {
                    gr0Var = gr0.Hard;
                } else {
                    gr0Var = (num != null && num.intValue() == xe9.STRENUOUS.getServerValue()) ? gr0.Strenuous : gr0.Unknown;
                }
            }
        }
        y9a y9aVar = y9a.b;
        hz0Var.b(new kjt(y9aVar, null, y9aVar, null, gr0Var, null, Boolean.FALSE, null, 0L, null, qr0Var, Long.valueOf(j), y9aVar, null, Long.valueOf(jB), null, l, null, 90794));
    }
}
