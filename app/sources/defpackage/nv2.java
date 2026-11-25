package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import androidx.camera.core.internal.compat.quirk.CaptureFailedRetryQuirk;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class nv2 {
    public int a;
    public final HashMap b;
    public final Executor c;
    public final bbg d;
    public final Rect e;
    public final Matrix f;
    public final int g;
    public final int h;
    public final int i;
    public final boolean j;
    public final List k;

    public nv2(Executor executor, bbg bbgVar, Rect rect, Matrix matrix, int i, int i2, int i3, boolean z, List list) {
        this.a = ((CaptureFailedRetryQuirk) jb9.a.d(CaptureFailedRetryQuirk.class)) == null ? 0 : 1;
        this.b = new HashMap();
        if (executor == null) {
            k530.j("Null appExecutor");
            throw null;
        }
        this.c = executor;
        this.d = bbgVar;
        this.e = rect;
        this.f = matrix;
        this.g = i;
        this.h = i2;
        this.i = i3;
        this.j = z;
        if (list != null) {
            this.k = list;
        } else {
            k530.j("Null sessionConfigCameraCaptureCallbacks");
            throw null;
        }
    }

    public final boolean a() {
        Iterator it = this.b.entrySet().iterator();
        while (it.hasNext()) {
            if (!((Boolean) ((Map.Entry) it.next()).getValue()).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public final void b(int i) {
        Integer numValueOf = Integer.valueOf(i);
        HashMap map = this.b;
        if (map.containsKey(numValueOf)) {
            map.put(Integer.valueOf(i), Boolean.TRUE);
        } else {
            chj.F("TakePictureRequest", "The format is not supported in simultaneous capture");
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof nv2)) {
            return false;
        }
        nv2 nv2Var = (nv2) obj;
        if (!this.c.equals(nv2Var.c)) {
            return false;
        }
        bbg bbgVar = nv2Var.d;
        bbg bbgVar2 = this.d;
        if (bbgVar2 == null) {
            if (bbgVar != null) {
                return false;
            }
        } else if (!bbgVar2.equals(bbgVar)) {
            return false;
        }
        return this.e.equals(nv2Var.e) && this.f.equals(nv2Var.f) && this.g == nv2Var.g && this.h == nv2Var.h && this.i == nv2Var.i && this.j == nv2Var.j && this.k.equals(nv2Var.k);
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() ^ 1000003) * 1000003;
        bbg bbgVar = this.d;
        return this.k.hashCode() ^ ((((((((((((((iHashCode ^ (bbgVar == null ? 0 : bbgVar.hashCode())) * 1525764945) ^ this.e.hashCode()) * 1000003) ^ this.f.hashCode()) * 1000003) ^ this.g) * 1000003) ^ this.h) * 1000003) ^ this.i) * 1000003) ^ (this.j ? 1231 : 1237)) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TakePictureRequest{appExecutor=");
        sb.append(this.c);
        sb.append(", inMemoryCallback=");
        sb.append(this.d);
        sb.append(", onDiskCallback=null, outputFileOptions=null, secondaryOutputFileOptions=null, cropRect=");
        sb.append(this.e);
        sb.append(", sensorToBufferTransform=");
        sb.append(this.f);
        sb.append(", rotationDegrees=");
        sb.append(this.g);
        sb.append(", jpegQuality=");
        sb.append(this.h);
        sb.append(", captureMode=");
        sb.append(this.i);
        sb.append(", simultaneousCapture=");
        sb.append(this.j);
        sb.append(", sessionConfigCameraCaptureCallbacks=");
        return u.l("}", sb, this.k);
    }
}
