package defpackage;

import android.util.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class us60 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ws60 c;
    public final /* synthetic */ Pair d;
    public final /* synthetic */ r270 e;
    public final /* synthetic */ w270 f;

    public /* synthetic */ us60(ws60 ws60Var, Pair pair, r270 r270Var, w270 w270Var, byte b) {
        this.b = b;
        this.c = ws60Var;
        this.d = pair;
        this.e = r270Var;
        this.f = w270Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        w270 w270Var = this.f;
        r270 r270Var = this.e;
        ws60 ws60Var = this.c;
        Pair pair = this.d;
        switch (b) {
            case 0:
                ((ow60) ws60Var.b.i).d(((Integer) pair.first).intValue(), (z270) pair.second, r270Var, w270Var);
                break;
            default:
                ((ow60) ws60Var.b.i).b(((Integer) pair.first).intValue(), (z270) pair.second, r270Var, w270Var);
                break;
        }
    }
}
