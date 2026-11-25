package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e8k implements r96 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ lvw c;
    public final /* synthetic */ ihn d;
    public final /* synthetic */ v63 e;

    public /* synthetic */ e8k(v63 v63Var, lvw lvwVar, ihn ihnVar, byte b) {
        this.b = b;
        this.e = v63Var;
        this.c = lvwVar;
        this.d = ihnVar;
    }

    @Override // defpackage.r96
    public final void accept(Object obj) {
        byte b = this.b;
        ihn ihnVar = this.d;
        lvw lvwVar = this.c;
        v63 v63Var = this.e;
        switch (b) {
            case 0:
                g8k g8kVar = (g8k) v63Var;
                Throwable th = (Throwable) obj;
                kvw kvwVar = lvwVar.d;
                h8k.e.getClass();
                String str = e3o.k;
                tfj.k(kvwVar, "NoFile-MapPhotoSyncTask", "Error in sync", th, null, null, 24);
                if (th != null) {
                    g8kVar.A(th);
                }
                th.getClass();
                ihnVar.b(th);
                break;
            case 1:
                Throwable th2 = (Throwable) obj;
                th2.getClass();
                kvw kvwVar2 = lvwVar.d;
                k8k.f.getClass();
                String str2 = ss4.o;
                tfj.k(kvwVar2, "NoFile-MapPhotoUpdateSyncTask", "Error in sync", th2, null, null, 24);
                ((j8k) v63Var).A(th2);
                ihnVar.b(th2);
                break;
            default:
                Throwable th3 = (Throwable) obj;
                String str3 = ke00.a;
                th3.getClass();
                tfj.k(lvwVar.d, ke00.a, "Error in sync", th3, null, null, 24);
                ((je00) v63Var).A(th3);
                ihnVar.b(th3);
                break;
        }
    }
}
