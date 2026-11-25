package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ytx implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ bux c;
    public final /* synthetic */ kv2 d;

    public /* synthetic */ ytx(bux buxVar, kv2 kv2Var, byte b) {
        this.b = b;
        this.c = buxVar;
        this.d = kv2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        kv2 kv2Var = this.d;
        bux buxVar = this.c;
        switch (b) {
            case 0:
                buxVar.d(kv2Var);
                break;
            default:
                buxVar.d(kv2Var);
                break;
        }
    }
}
