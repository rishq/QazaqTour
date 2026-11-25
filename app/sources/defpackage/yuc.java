package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yuc implements Runnable {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ do1 c;

    public /* synthetic */ yuc(do1 do1Var) {
        this.c = do1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        do1 do1Var = this.c;
        switch (b) {
            case 0:
                do1Var.getClass();
                break;
            default:
                do1Var.getClass();
                ehc ehcVar = ehc.a;
                ehc.a(new b31((byte) 19), bhc.AAM);
                ehc.a(new b31((byte) 20), bhc.RestrictiveDataFiltering);
                ehc.a(new b31((byte) 21), bhc.PrivacyProtection);
                ehc.a(new b31((byte) 22), bhc.EventDeactivation);
                ehc.a(new b31((byte) 23), bhc.IapLogging);
                ehc.a(new b31((byte) 24), bhc.CloudBridge);
                break;
        }
    }

    public /* synthetic */ yuc(do1 do1Var, xuc xucVar) {
        this.c = do1Var;
    }
}
