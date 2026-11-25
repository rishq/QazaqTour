package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class m370 {
    public Object a;
    public final Object b;

    public m370(CopyOnWriteArrayList copyOnWriteArrayList, z270 z270Var) {
        this.b = copyOnWriteArrayList;
        this.a = z270Var;
    }

    public void a(u350 u350Var) {
        for (l370 l370Var : (CopyOnWriteArrayList) this.b) {
            n370 n370Var = l370Var.b;
            Handler handler = l370Var.a;
            z250 z250Var = new z250(u350Var, n370Var, (byte) 19);
            int i = vi50.a;
            if (handler.getLooper().getThread().isAlive()) {
                if (handler.getLooper() == Looper.myLooper()) {
                    z250Var.run();
                } else {
                    handler.post(z250Var);
                }
            }
        }
    }
}
