package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xib {
    public final hz0 a;

    public xib(hz0 hz0Var, byte b) {
        switch (b) {
            case 1:
                hz0Var.getClass();
                this.a = hz0Var;
                break;
            case 2:
                hz0Var.getClass();
                this.a = hz0Var;
                break;
            case 3:
                hz0Var.getClass();
                this.a = hz0Var;
                break;
            case 4:
                hz0Var.getClass();
                this.a = hz0Var;
                break;
            default:
                this.a = hz0Var;
                break;
        }
    }

    public static qm0 b(ta00 ta00Var) {
        int i = lrm.a[ta00Var.ordinal()];
        if (i == 1 || i == 2) {
            return null;
        }
        if (i == 3) {
            return qm0.Rain;
        }
        if (i == 4) {
            return qm0.Snow;
        }
        k530.a();
        return null;
    }

    public static sm0 c(ta00 ta00Var) {
        int i = lrm.a[ta00Var.ordinal()];
        if (i == 1) {
            return sm0.SpottyService;
        }
        if (i == 2) {
            return sm0.WrongTurnAlerts;
        }
        if (i == 3 || i == 4) {
            return sm0.Conditions;
        }
        k530.a();
        return null;
    }

    public void a(long j, gh0 gh0Var) {
        this.a.b(new knp(gh0Var, String.valueOf(j)));
    }
}
