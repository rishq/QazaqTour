package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mn {
    public static Float a(ng20 ng20Var) {
        if (ng20Var != null) {
            if (ng20Var instanceof lg20) {
                return Float.valueOf(0.0f);
            }
            if (ng20Var instanceof kg20) {
                kg20 kg20Var = (kg20) ng20Var;
                long j = kg20Var.c;
                return Float.valueOf(j > 0 ? ixr.c(kg20Var.b / j, 0.0f, 1.0f) : 0.0f);
            }
            if ((ng20Var instanceof mg20) || (ng20Var instanceof jg20) || (ng20Var instanceof ig20)) {
                return null;
            }
        }
        k530.a();
        return null;
    }
}
