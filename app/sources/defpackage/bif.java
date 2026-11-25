package defpackage;

import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class bif implements Executor {
    public final /* synthetic */ byte b;
    public final Object c;

    public bif() {
        this.b = (byte) 3;
        this.c = new jq30(Looper.getMainLooper(), (byte) 0);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((ap30) obj).post(runnable);
                break;
            case 1:
                ((Executor) obj).execute(new kgu(runnable, (byte) 0));
                break;
            case 2:
                ((i930) obj).c.post(runnable);
                break;
            default:
                ((jq30) obj).post(runnable);
                break;
        }
    }

    public /* synthetic */ bif(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    public bif(Looper looper) {
        this.b = (byte) 0;
        this.c = new ap30(looper, (byte) 2);
    }
}
