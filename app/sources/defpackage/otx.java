package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import androidx.camera.core.impl.DeferrableSurface$SurfaceClosedException;
import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class otx {
    public final int a;
    public final Matrix b;
    public final boolean c;
    public final Rect d;
    public final boolean e;
    public final int f;
    public final ev2 g;
    public int h;
    public int i;
    public cux k;
    public ntx l;
    public boolean j = false;
    public final HashSet m = new HashSet();
    public boolean n = false;
    public final ArrayList o = new ArrayList();

    public otx(int i, int i2, ev2 ev2Var, Matrix matrix, boolean z, Rect rect, int i3, int i4, boolean z2) {
        this.f = i;
        this.a = i2;
        this.g = ev2Var;
        this.b = matrix;
        this.c = z;
        this.d = rect;
        this.i = i3;
        this.h = i4;
        this.e = z2;
        this.l = new ntx(ev2Var.a, i2);
    }

    public final void a() {
        oo3.D("Edge is already closed.", !this.n);
    }

    public final void b() {
        egj.R();
        this.l.a();
        this.n = true;
        this.o.clear();
        this.m.clear();
    }

    public final cux c(k34 k34Var, boolean z) {
        egj.R();
        a();
        ev2 ev2Var = this.g;
        cux cuxVar = new cux(ev2Var.a, k34Var, z, ev2Var.c, new ktx(this, (byte) 0));
        try {
            ffg ffgVar = cuxVar.k;
            ntx ntxVar = this.l;
            if (ntxVar.g(ffgVar, new jtx(ntxVar, (byte) 1))) {
                k4q.U(ntxVar.e).k(new ltx(ffgVar, (byte) 0), pg9.b());
            }
            this.k = cuxVar;
            e();
            return cuxVar;
        } catch (DeferrableSurface$SurfaceClosedException e) {
            throw new AssertionError("Surface is somehow already closed", e);
        } catch (RuntimeException e2) {
            cuxVar.c();
            throw e2;
        }
    }

    public final void d() {
        boolean z;
        egj.R();
        a();
        ntx ntxVar = this.l;
        egj.R();
        if (ntxVar.q == null) {
            synchronized (ntxVar.a) {
                z = ntxVar.c;
            }
            if (!z) {
                return;
            }
        }
        this.j = false;
        this.l.a();
        this.l = new ntx(this.g.a, this.a);
        Iterator it = this.m.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }

    public final void e() {
        bux buxVar;
        Executor executor;
        egj.R();
        kv2 kv2Var = new kv2(this.d, this.i, this.h, this.c, this.b, this.e);
        cux cuxVar = this.k;
        if (cuxVar != null) {
            synchronized (cuxVar.a) {
                cuxVar.l = kv2Var;
                buxVar = cuxVar.m;
                executor = cuxVar.n;
            }
            if (buxVar != null && executor != null) {
                executor.execute(new ytx(buxVar, kv2Var, (byte) 1));
            }
        }
        Iterator it = this.o.iterator();
        while (it.hasNext()) {
            ((s96) it.next()).accept(kv2Var);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SurfaceEdge{targets=");
        sb.append(this.f);
        sb.append(", format=");
        sb.append(this.a);
        sb.append(", resolution=");
        sb.append(this.g.a);
        sb.append(", cropRect=");
        sb.append(this.d);
        sb.append(", rotationDegrees=");
        sb.append(this.i);
        sb.append(", mirroring=");
        sb.append(this.e);
        sb.append(", sensorToBufferTransform= ");
        Matrix matrix = this.b;
        sb.append(matrix);
        sb.append(", rotationInTransform= ");
        sb.append(io00.b(matrix));
        sb.append(", isMirrorInTransform= ");
        sb.append(io00.e(matrix));
        sb.append(", isClosed=");
        return fbu.n(sb, this.n, CoreConstants.CURLY_RIGHT);
    }
}
