package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class r040 {
    public static final boolean c = s040.a;
    public final ArrayList a = new ArrayList();
    public boolean b = false;

    public final synchronized void a(long j, String str) {
        if (this.b) {
            throw new IllegalStateException("Marker added to finished log");
        }
        this.a.add(new m040(str, j, SystemClock.elapsedRealtime()));
    }

    public final synchronized void b(String str) {
        long j;
        this.b = true;
        if (this.a.size() == 0) {
            j = 0;
        } else {
            long j2 = ((m040) this.a.get(0)).c;
            ArrayList arrayList = this.a;
            j = ((m040) arrayList.get(arrayList.size() - 1)).c - j2;
        }
        if (j > 0) {
            long j3 = ((m040) this.a.get(0)).c;
            s040.a("(%-4d ms) %s", Long.valueOf(j), str);
            for (m040 m040Var : this.a) {
                long j4 = m040Var.c;
                s040.a("(+%-4d) [%2d] %s", Long.valueOf(j4 - j3), Long.valueOf(m040Var.b), m040Var.a);
                j3 = j4;
            }
        }
    }

    public final void finalize() {
        if (this.b) {
            return;
        }
        b("Request on the loose");
        s040.b("Marker log finalized without finish() - uncaught exit point for request", new Object[0]);
    }
}
