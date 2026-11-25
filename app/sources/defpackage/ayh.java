package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.util.Log;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ayh {
    public final boolean a;
    public final List b;

    public ayh(boolean z) {
        this.b = Collections.synchronizedList(new ArrayList());
        this.a = z;
    }

    public CameraCaptureSession.CaptureCallback a(CameraCaptureSession.CaptureCallback captureCallback) {
        if (!this.a) {
            return captureCallback;
        }
        iy3 iy3Var = new iy3((byte) 2);
        ww3 ww3Var = (ww3) iy3Var.b;
        this.b.add(ww3Var);
        Log.d("RequestMonitor", "RequestListener " + iy3Var + " monitoring " + this);
        ww3Var.c.k(new h1(this, iy3Var, ww3Var, (byte) 27), pg9.b());
        return new dz3(Arrays.asList(iy3Var, captureCallback));
    }

    public List b() {
        return this.b;
    }

    public boolean c() {
        return this.a;
    }

    public lpi d() {
        List list = this.b;
        if (list.isEmpty()) {
            return dfg.d;
        }
        wgi wgiVar = new wgi(new ArrayList(new ArrayList(list)), false, pg9.b());
        p7t p7tVar = new p7t((byte) 0);
        return k4q.U(k4q.c0(wgiVar, new ox50((Object) p7tVar, (byte) 26), pg9.b()));
    }

    public void e() {
        LinkedList linkedList = new LinkedList(this.b);
        while (!linkedList.isEmpty()) {
            lpi lpiVar = (lpi) linkedList.poll();
            Objects.requireNonNull(lpiVar);
            lpiVar.cancel(true);
        }
    }

    public ayh(List list, boolean z) {
        list.getClass();
        this.b = list;
        this.a = z;
    }
}
