package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lbd {
    public final hz0 a;

    public lbd(hz0 hz0Var, byte b) {
        switch (b) {
            case 1:
                this.a = hz0Var;
                break;
            case 2:
                hz0Var.getClass();
                this.a = hz0Var;
                break;
            default:
                hz0Var.getClass();
                this.a = hz0Var;
                break;
        }
    }

    public static ao0 a(tot totVar) {
        int i = rot.a[totVar.ordinal()];
        if (i == 1) {
            return ao0.NoContent;
        }
        if (i == 2) {
            return ao0.NoService;
        }
        if (i == 3) {
            return ao0.GeneralError;
        }
        k530.a();
        return null;
    }
}
