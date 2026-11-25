package defpackage;

import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraDevice;
import android.os.Handler;
import android.util.ArrayMap;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class uy3 extends CameraDevice.StateCallback {
    public final /* synthetic */ tw3 a;
    public final /* synthetic */ bz3 b;

    public uy3(bz3 bz3Var, tw3 tw3Var) {
        this.b = bz3Var;
        this.a = tw3Var;
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onClosed(CameraDevice cameraDevice) {
        this.b.u("openCameraConfigAndClose camera closed", null);
        this.a.a(null);
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onDisconnected(CameraDevice cameraDevice) {
        this.b.u("openCameraConfigAndClose camera disconnected", null);
        this.a.a(null);
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onError(CameraDevice cameraDevice, int i) {
        this.b.u("openCameraConfigAndClose camera error " + i, null);
        this.a.a(null);
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onOpened(CameraDevice cameraDevice) {
        bz3 bz3Var = this.b;
        dmv dmvVar = bz3Var.d;
        bz3Var.u("openCameraConfigAndClose camera opened", null);
        o84 o84Var = new o84(bz3Var.K, new jkh(Collections.EMPTY_LIST, (byte) 2), false);
        SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        surfaceTexture.setDefaultBufferSize(640, 480);
        Surface surface = new Surface(surfaceTexture);
        ffg ffgVar = new ffg(surface);
        k4q.U(ffgVar.e).k(new s41(surface, surfaceTexture, (byte) 17), pg9.b());
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        HashSet hashSet = new HashSet();
        zgl zglVarJ = zgl.j();
        ArrayList arrayList = new ArrayList();
        yhl yhlVarA = yhl.a();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        xs4 xs4VarA = vu2.a(ffgVar);
        xs4VarA.c = cx9.d;
        linkedHashSet.add(xs4VarA.e());
        bz3Var.u("Start configAndClose.", null);
        ArrayList arrayList5 = new ArrayList(linkedHashSet);
        ArrayList arrayList6 = new ArrayList(arrayList2);
        ArrayList arrayList7 = new ArrayList(arrayList3);
        ArrayList arrayList8 = new ArrayList(arrayList4);
        ArrayList arrayList9 = new ArrayList(hashSet);
        ebo eboVarI = ebo.i(zglVarJ);
        ArrayList arrayList10 = new ArrayList(arrayList);
        f6y f6yVar = f6y.b;
        ArrayMap arrayMap = new ArrayMap();
        ArrayMap arrayMap2 = yhlVarA.a;
        for (String str : arrayMap2.keySet()) {
            arrayMap.put(str, arrayMap2.get(str));
            arrayList5 = arrayList5;
        }
        gqv gqvVar = new gqv(arrayList5, arrayList6, arrayList7, arrayList8, new y74(arrayList9, eboVarI, 1, false, arrayList10, false, new f6y(arrayMap), null), null, null, 0, null);
        sb60 sb60Var = bz3Var.E;
        ed4 ed4VarC0 = k4q.c0(u5e.a(dl5.G(new v5e(o84Var.t(gqvVar, cameraDevice, new u2y((jkh) sb60Var.g, (jkh) sb60Var.h, (ftg) sb60Var.f, (dmv) sb60Var.c, (dif) sb60Var.d, (Handler) sb60Var.e)), (byte) 0))), new e30(o84Var, ffgVar, (byte) 3), dmvVar);
        Objects.requireNonNull(cameraDevice);
        ed4VarC0.k(new a7(cameraDevice, (byte) 16), dmvVar);
    }
}
