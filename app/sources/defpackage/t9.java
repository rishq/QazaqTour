package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class t9 implements lzq {
    public final /* synthetic */ byte b;
    public final String c;

    public t9(s9 s9Var, byte b) {
        this.b = b;
        switch (b) {
            case 2:
                ws10 ws10Var = s9Var.a.k;
                ws10Var.getClass();
                this.c = "HAS_SHOWN_THANKS_FOR_JOINING_DIALOG" + ws10Var.p();
                break;
            default:
                ws10 ws10Var2 = s9Var.a.k;
                ws10Var2.getClass();
                this.c = "USER_LOGIN_COMPLETED_REFERRAL" + ws10Var2.p();
                break;
        }
    }

    @Override // defpackage.lzq
    public final String getName() {
        byte b = this.b;
        return this.c;
    }

    public t9(String str, byte b) {
        this.b = b;
        switch (b) {
            case 3:
                this.c = str;
                break;
            default:
                str.getClass();
                this.c = str;
                break;
        }
    }
}
