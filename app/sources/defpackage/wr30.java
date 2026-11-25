package defpackage;

import android.util.Log;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class wr30 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ hey c;

    public /* synthetic */ wr30(hey heyVar, byte b) {
        this.b = b;
        this.c = heyVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        hey heyVar = this.c;
        switch (b) {
            case 0:
                if (heyVar.c(new IOException("TIMEOUT"))) {
                    Log.w("Rpc", "No response");
                }
                break;
            default:
                qw50 qw50Var = new qw50();
                Log.d("GASS", "Clearcut logging disabled");
                heyVar.b(new nw50(qw50Var));
                break;
        }
    }
}
