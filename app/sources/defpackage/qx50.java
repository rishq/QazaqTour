package defpackage;

import com.google.android.gms.tasks.Task;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class qx50 {
    public static int a(int i) {
        return (-(i & 1)) ^ (i >>> 1);
    }

    public static long b(long j) {
        return (-(j & 1)) ^ (j >>> 1);
    }

    public static px50 c(Task task) {
        px50 px50Var = new px50();
        px50Var.i = task;
        task.addOnCompleteListener(y560.zza, new ug10(px50Var, (byte) 19));
        return px50Var;
    }
}
