package defpackage;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraConstrainedHighSpeedCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.DynamicRangeProfiles;
import android.hardware.camera2.params.OutputConfiguration;
import android.net.Uri;
import android.os.Build;
import android.view.Surface;
import androidx.camera.camera2.internal.compat.quirk.CaptureNoResponseQuirk;
import androidx.camera.core.impl.utils.SurfaceUtil;
import ch.qos.logback.classic.Level;
import com.qazaqtour.infra.video.upload.android.worker.CreateVideoUploadWorker;
import com.qazaqtour.infra.video.upload.android.worker.VideoUploadWorker;
import java.io.File;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class o84 {
    public boolean a;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;
    public Object f;
    public Object g;
    public final Object h;
    public Object i;
    public Object j;
    public Object k;
    public Object l;
    public Object m;
    public Object n;
    public final Object o;
    public Object p;
    public final Object q;
    public final Object r;
    public final Object s;

    public o84(dz2 dz2Var, hze hzeVar, k3h k3hVar, m3r m3rVar, qoa qoaVar, zqe zqeVar, ir5 ir5Var, u64 u64Var, i89 i89Var, xil xilVar, mn mnVar, ids idsVar, ofy ofyVar) {
        hzeVar.getClass();
        m3rVar.getClass();
        qoaVar.getClass();
        zqeVar.getClass();
        u64Var.getClass();
        i89Var.getClass();
        xilVar.getClass();
        mnVar.getClass();
        idsVar.getClass();
        ofyVar.getClass();
        this.b = dz2Var;
        this.c = hzeVar;
        this.d = m3rVar;
        this.e = qoaVar;
        this.f = zqeVar;
        this.g = u64Var;
        this.h = i89Var;
        this.i = xilVar;
        this.j = mnVar;
        this.k = idsVar;
        this.l = ofyVar;
        y9a y9aVar = y9a.b;
        e6x e6xVarO = al6.O(new kds(false, false, y9aVar, y9aVar, y9aVar, y9aVar, false, false, false, null));
        this.n = e6xVarO;
        this.o = e6xVarO;
        this.q = al6.O(null);
        this.r = al6.O(null);
        this.s = al6.O(Boolean.FALSE);
    }

    public static dz3 d(List list, CameraCaptureSession.CaptureCallback... captureCallbackArr) {
        CameraCaptureSession.CaptureCallback dz3Var;
        ArrayList arrayList = new ArrayList(list.size() + captureCallbackArr.length);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            p14 p14Var = (p14) it.next();
            if (p14Var == null) {
                dz3Var = null;
            } else {
                ArrayList arrayList2 = new ArrayList();
                p9q.P(p14Var, arrayList2);
                dz3Var = arrayList2.size() == 1 ? (CameraCaptureSession.CaptureCallback) arrayList2.get(0) : new dz3(arrayList2);
            }
            arrayList.add(dz3Var);
        }
        Collections.addAll(arrayList, captureCallbackArr);
        return new dz3(arrayList);
    }

    public static HashMap e(HashMap map, HashMap map2) {
        HashMap map3 = new HashMap();
        for (Integer num : map.keySet()) {
            num.getClass();
            ArrayList arrayList = new ArrayList();
            Iterator it = ((List) map.get(num)).iterator();
            if (it.hasNext()) {
                SurfaceUtil.a((Surface) map2.get(((vu2) it.next()).a));
                r41.g();
                throw null;
            }
            chj.F("CaptureSession", "Skips to create instances for multi-resolution output. imageFormat: 0, streamInfos size: " + arrayList.size());
        }
        return map3;
    }

    public static HashMap j(ArrayList arrayList) {
        HashMap map = new HashMap();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            vu2 vu2Var = (vu2) it.next();
            int i = vu2Var.d;
            if (i > 0 && vu2Var.b.isEmpty()) {
                List arrayList2 = (List) map.get(Integer.valueOf(i));
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    map.put(Integer.valueOf(i), arrayList2);
                }
                arrayList2.add(vu2Var);
            }
        }
        HashMap map2 = new HashMap();
        for (Integer num : map.keySet()) {
            num.getClass();
            if (((List) map.get(num)).size() >= 2) {
                map2.put(num, (List) map.get(num));
            }
        }
        return map2;
    }

    public int a(ArrayList arrayList, iy3 iy3Var) throws CameraAccessException {
        iy3 iy3Var2 = new iy3((byte) 1);
        Iterator it = arrayList.iterator();
        int iCaptureBurstRequests = -1;
        while (it.hasNext()) {
            CaptureRequest captureRequest = (CaptureRequest) it.next();
            u2y u2yVar = (u2y) this.f;
            Objects.requireNonNull(u2yVar);
            ox50 ox50Var = u2yVar.f;
            ox50Var.getClass();
            CameraCaptureSession cameraCaptureSession = (CameraCaptureSession) ((mpd) ox50Var.c).c;
            List<CaptureRequest> listCreateHighSpeedRequestList = cameraCaptureSession instanceof CameraConstrainedHighSpeedCaptureSession ? ((CameraConstrainedHighSpeedCaptureSession) cameraCaptureSession).createHighSpeedRequestList(captureRequest) : Collections.EMPTY_LIST;
            Iterator<CaptureRequest> it2 = listCreateHighSpeedRequestList.iterator();
            while (it2.hasNext()) {
                iy3Var2.a(it2.next(), Collections.singletonList(new f7t(captureRequest, iy3Var)));
            }
            u2y u2yVar2 = (u2y) this.f;
            CameraCaptureSession.CaptureCallback captureCallbackA = u2yVar2.t.a(iy3Var2);
            oo3.C(u2yVar2.f, "Need to call openCaptureSession before using this API.");
            iCaptureBurstRequests = ((CameraCaptureSession) ((mpd) u2yVar2.f.c).c).captureBurstRequests(listCreateHighSpeedRequestList, u2yVar2.c, captureCallbackA);
        }
        return iCaptureBurstRequests;
    }

    public void b() {
        synchronized (this.b) {
            try {
                int iOrdinal = ((m84) this.l).ordinal();
                if (iOrdinal == 0) {
                    throw new IllegalStateException("close() should not be possible in state: " + ((m84) this.l));
                }
                if (iOrdinal == 2) {
                    z(m84.RELEASED);
                } else if (iOrdinal == 3) {
                    oo3.C((u2y) this.e, "The Opener shouldn't null in state:" + ((m84) this.l));
                    ((u2y) this.e).q();
                    z(m84.RELEASED);
                } else if (iOrdinal == 6 || iOrdinal == 7) {
                    oo3.C((u2y) this.e, "The Opener shouldn't null in state:" + ((m84) this.l));
                    ((u2y) this.e).q();
                    z(m84.CLOSED);
                    ((ayh) this.q).e();
                    this.g = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x008c  */
    /* JADX WARN: Code duplicated, block: B:31:0x0099  */
    /* JADX WARN: Code duplicated, block: B:33:0x009c  */
    /* JADX WARN: Code duplicated, block: B:50:0x00db  */
    /* JADX WARN: Code duplicated, block: B:51:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x006f, code lost:
    
        if (r5 == r4) goto L43;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object c(long r24, boolean r26, kotlin.coroutines.Continuation r27) {
        /*
            Method dump skipped, instruction units count: 250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o84.c(long, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:34:0x009c  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Instruction removed from duplicated block: B:35:0x00a6, please report this as an issue */
    public Object f(String str, yk6 yk6Var) {
        mds mdsVar;
        Object objR;
        long j;
        String str2;
        Object fctVar;
        long j2;
        String str3;
        Throwable thB;
        String str4 = str;
        if (yk6Var instanceof mds) {
            mdsVar = (mds) yk6Var;
            int i = mdsVar.l;
            if ((i & Level.ALL_INT) != 0) {
                mdsVar.l = i - Level.ALL_INT;
            } else {
                mdsVar = new mds(this, yk6Var);
            }
        } else {
            mdsVar = new mds(this, yk6Var);
        }
        mds mdsVar2 = mdsVar;
        Object obj = mdsVar2.j;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = mdsVar2.l;
        if (i2 == 0) {
            hzg.W(obj);
            e92 e92Var = (e92) ((e6x) this.q).getValue();
            if (e92Var != null) {
                long j3 = e92Var.a;
                mdsVar2.h = str4;
                mdsVar2.i = j3;
                mdsVar2.l = 1;
                objR = r(j3, mdsVar2, str4);
                if (objR != obj2) {
                    j = j3;
                }
                return obj2;
            }
            return Unit.a;
        }
        if (i2 == 1) {
            long j4 = mdsVar2.i;
            str4 = mdsVar2.h;
            hzg.W(obj);
            objR = ((gct) obj).b;
            j = j4;
        } else {
            if (i2 != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j2 = mdsVar2.i;
            str3 = mdsVar2.h;
            hzg.W(obj);
            fctVar = ((gct) obj).b;
        }
        str2 = str3;
        j = j2;
        thB = gct.b(fctVar);
        if (thB == null) {
            ((e6x) this.r).l((List) fctVar);
        } else {
            str2.getClass();
            tfj.h(((ofy) this.l).a(), "RecordingDetailVideo", "Failed to detach video " + str2 + " from map " + j, thB, null, null, 24);
        }
        return Unit.a;
        str2 = str4;
        Throwable thB2 = gct.b(objR);
        if (thB2 == null) {
            i89 i89Var = (i89) this.h;
            mdsVar2.h = str2;
            mdsVar2.i = j;
            mdsVar2.l = 2;
            long j5 = j;
            fctVar = i89Var.a(j5, str2, (List) objR, mdsVar2);
            if (fctVar != obj2) {
                j2 = j5;
                str3 = str2;
                str2 = str3;
                j = j2;
            }
            return obj2;
        }
        fctVar = new fct(thB2);
        thB = gct.b(fctVar);
        if (thB == null) {
            ((e6x) this.r).l((List) fctVar);
        } else {
            str2.getClass();
            tfj.h(((ofy) this.l).a(), "RecordingDetailVideo", "Failed to detach video " + str2 + " from map " + j, thB, null, null, 24);
        }
        return Unit.a;
    }

    public void g() {
        Object value;
        e6x e6xVar = (e6x) this.n;
        do {
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, kds.a((kds) value, false, false, null, null, null, null, false, false, false, null, 511)));
    }

    public void h() {
        m84 m84Var = (m84) this.l;
        m84 m84Var2 = m84.RELEASED;
        if (m84Var == m84Var2) {
            chj.D("CaptureSession", "Skipping finishClose due to being state RELEASED.");
            return;
        }
        z(m84Var2);
        this.f = null;
        tw3 tw3Var = (tw3) this.n;
        if (tw3Var != null) {
            tw3Var.a(null);
            this.n = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00b0  */
    public ueo i(vu2 vu2Var, HashMap map, String str) {
        long jLongValue;
        bt8 bt8Var = vu2Var.a;
        List list = vu2Var.b;
        Surface surface = (Surface) map.get(bt8Var);
        oo3.C(surface, "Surface in OutputConfig not found in configuredSurfaceMap.");
        ueo ueoVar = new ueo(vu2Var.d, surface);
        weo weoVar = ueoVar.a;
        if (str != null) {
            ((OutputConfiguration) weoVar.a()).setPhysicalCameraId(str);
        } else {
            ((OutputConfiguration) weoVar.a()).setPhysicalCameraId(null);
        }
        int i = vu2Var.c;
        if (i == 0) {
            weoVar.c(1);
        } else if (i == 1) {
            weoVar.c(2);
        }
        if (!list.isEmpty()) {
            ((OutputConfiguration) weoVar.a()).enableSurfaceSharing();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Surface surface2 = (Surface) map.get((bt8) it.next());
                oo3.C(surface2, "Surface in OutputConfig not found in configuredSurfaceMap.");
                ((OutputConfiguration) weoVar.a()).addSurface(surface2);
            }
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 33) {
            hx9 hx9Var = (hx9) this.r;
            hx9Var.getClass();
            oo3.D("DynamicRangesCompat can only be converted to DynamicRangeProfiles on API 33 or higher.", i2 >= 33);
            DynamicRangeProfiles dynamicRangeProfilesB = ((gx9) hx9Var.a).b();
            if (dynamicRangeProfilesB == null) {
                jLongValue = 1;
            } else {
                cx9 cx9Var = vu2Var.e;
                Long lA = ex9.a(cx9Var, dynamicRangeProfilesB);
                if (lA == null) {
                    chj.F("CaptureSession", "Requested dynamic range is not supported. Defaulting to STANDARD dynamic range profile.\nRequested dynamic range:\n  " + cx9Var);
                    jLongValue = 1;
                } else {
                    jLongValue = lA.longValue();
                }
            }
        } else {
            jLongValue = 1;
        }
        weoVar.b(jLongValue);
        return ueoVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object k(Uri uri, yk6 yk6Var) {
        nds ndsVar;
        Object objA;
        if (yk6Var instanceof nds) {
            ndsVar = (nds) yk6Var;
            int i = ndsVar.j;
            if ((i & Level.ALL_INT) != 0) {
                ndsVar.j = i - Level.ALL_INT;
            } else {
                ndsVar = new nds(this, yk6Var);
            }
        } else {
            ndsVar = new nds(this, yk6Var);
        }
        Object obj = ndsVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = ndsVar.j;
        boolean z = true;
        if (i2 == 0) {
            hzg.W(obj);
            hze hzeVar = (hze) this.c;
            ndsVar.j = 1;
            objA = hzeVar.a(uri, ndsVar);
            if (objA == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            objA = ((gct) obj).b;
        }
        ect ectVar = gct.c;
        wh20 wh20Var = (wh20) (objA instanceof fct ? null : objA);
        if (wh20Var != null && wu9.c(wh20Var.a, k3h.a) > 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public boolean l() {
        boolean z;
        synchronized (this.b) {
            try {
                m84 m84Var = (m84) this.l;
                z = m84Var == m84.OPENED || m84Var == m84.OPENING;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void m(ArrayList arrayList) {
        b24 b24Var;
        synchronized (this.b) {
            try {
                if (((m84) this.l) != m84.OPENED) {
                    chj.D("CaptureSession", "Skipping issueBurstCaptureRequest due to session closed");
                    return;
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                try {
                    iy3 iy3Var = new iy3((byte) 1);
                    ArrayList arrayList2 = new ArrayList();
                    chj.D("CaptureSession", "Issuing capture request.");
                    Iterator it = arrayList.iterator();
                    boolean z = false;
                    while (it.hasNext()) {
                        y74 y74Var = (y74) it.next();
                        if (!Collections.unmodifiableList(y74Var.a).isEmpty()) {
                            Iterator it2 = Collections.unmodifiableList(y74Var.a).iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    if (y74Var.c == 2) {
                                        z = true;
                                    }
                                    vz3 vz3Var = new vz3(y74Var);
                                    if (y74Var.c == 5 && (b24Var = y74Var.h) != null) {
                                        vz3Var.h = b24Var;
                                    }
                                    gqv gqvVar = (gqv) this.g;
                                    if (gqvVar != null) {
                                        vz3Var.c(gqvVar.g.b);
                                    }
                                    vz3Var.c(y74Var.b);
                                    y74 y74VarE = vz3Var.e();
                                    u2y u2yVar = (u2y) this.f;
                                    u2yVar.f.getClass();
                                    CaptureRequest captureRequestX = ml6.x(y74VarE, ((CameraCaptureSession) ((mpd) u2yVar.f.c).c).getDevice(), (HashMap) this.h, false, (qop) this.s);
                                    if (captureRequestX != null) {
                                        ArrayList arrayList3 = new ArrayList();
                                        Iterator it3 = y74Var.e.iterator();
                                        while (it3.hasNext()) {
                                            p9q.P((p14) it3.next(), arrayList3);
                                        }
                                        iy3Var.a(captureRequestX, arrayList3);
                                        arrayList2.add(captureRequestX);
                                        break;
                                    }
                                    chj.D("CaptureSession", "Skipping issuing request without surface.");
                                    return;
                                }
                                bt8 bt8Var = (bt8) it2.next();
                                if (!((HashMap) this.h).containsKey(bt8Var)) {
                                    chj.D("CaptureSession", "Skipping capture request with invalid surface: " + bt8Var);
                                    break;
                                }
                            }
                        } else {
                            chj.D("CaptureSession", "Skipping issuing empty capture request.");
                        }
                    }
                    if (arrayList2.isEmpty()) {
                        chj.D("CaptureSession", "Skipping issuing burst request due to no valid request elements");
                        return;
                    }
                    if (((eig) this.o).g(arrayList2, z)) {
                        u2y u2yVar2 = (u2y) this.f;
                        oo3.C(u2yVar2.f, "Need to call openCaptureSession before using this API.");
                        ((CameraCaptureSession) ((mpd) u2yVar2.f.c).c).stopRepeating();
                        iy3Var.c = new l84(this);
                    }
                    if (((eig) this.p).e(arrayList2, z)) {
                        iy3Var.a((CaptureRequest) arrayList2.get(arrayList2.size() - 1), Collections.singletonList(new dz3(this)));
                    }
                    gqv gqvVar2 = (gqv) this.g;
                    if (gqvVar2 != null && gqvVar2.h == 1) {
                        a(arrayList2, iy3Var);
                        return;
                    }
                    u2y u2yVar3 = (u2y) this.f;
                    CameraCaptureSession.CaptureCallback captureCallbackA = u2yVar3.t.a(iy3Var);
                    oo3.C(u2yVar3.f, "Need to call openCaptureSession before using this API.");
                    ((CameraCaptureSession) ((mpd) u2yVar3.f.c).c).captureBurstRequests(arrayList2, u2yVar3.c, captureCallbackA);
                } catch (CameraAccessException e) {
                    chj.F("CaptureSession", "Unable to access camera: " + e.getMessage());
                    Thread.dumpStack();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void n(List list) {
        synchronized (this.b) {
            try {
                switch (((m84) this.l).ordinal()) {
                    case 0:
                        throw new IllegalStateException("issueCaptureRequests() should not be possible in state: " + ((m84) this.l));
                    case 1:
                    case 4:
                    case 5:
                        throw new IllegalStateException("Cannot issue capture request on a closed/released session.");
                    case 2:
                    case 3:
                    case 6:
                        ((ArrayList) this.c).addAll(list);
                        break;
                    case 7:
                        ((ArrayList) this.c).addAll(list);
                        ((ayh) this.q).d().k(new a7(this, (byte) 24), pg9.b());
                        break;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void o(gqv gqvVar) {
        synchronized (this.b) {
            try {
                if (gqvVar == null) {
                    chj.D("CaptureSession", "Skipping issueRepeatingCaptureRequests for no configuration case.");
                    return;
                }
                if (((m84) this.l) != m84.OPENED) {
                    chj.D("CaptureSession", "Skipping issueRepeatingCaptureRequests due to session closed");
                    return;
                }
                y74 y74Var = gqvVar.g;
                if (Collections.unmodifiableList(y74Var.a).isEmpty()) {
                    chj.D("CaptureSession", "Skipping issueRepeatingCaptureRequests for no surface.");
                    try {
                        u2y u2yVar = (u2y) this.f;
                        oo3.C(u2yVar.f, "Need to call openCaptureSession before using this API.");
                        ((CameraCaptureSession) ((mpd) u2yVar.f.c).c).stopRepeating();
                    } catch (CameraAccessException e) {
                        chj.F("CaptureSession", "Unable to access camera: " + e.getMessage());
                        Thread.dumpStack();
                    }
                    return;
                }
                try {
                    chj.D("CaptureSession", "Issuing request for session.");
                    u2y u2yVar2 = (u2y) this.f;
                    u2yVar2.f.getClass();
                    CaptureRequest captureRequestX = ml6.x(y74Var, ((CameraCaptureSession) ((mpd) u2yVar2.f.c).c).getDevice(), (HashMap) this.h, true, (qop) this.s);
                    if (captureRequestX == null) {
                        chj.D("CaptureSession", "Skipping issuing empty request for session.");
                        return;
                    }
                    CameraCaptureSession.CaptureCallback captureCallbackA = ((ayh) this.q).a(d(y74Var.e, new CameraCaptureSession.CaptureCallback[0]));
                    int i = gqvVar.h;
                    u2y u2yVar3 = (u2y) this.f;
                    if (i != 1) {
                        u2yVar3.o(captureRequestX, captureCallbackA);
                        return;
                    }
                    ox50 ox50Var = u2yVar3.f;
                    ox50Var.getClass();
                    CameraCaptureSession cameraCaptureSession = (CameraCaptureSession) ((mpd) ox50Var.c).c;
                    ((u2y) this.f).n(cameraCaptureSession instanceof CameraConstrainedHighSpeedCaptureSession ? ((CameraConstrainedHighSpeedCaptureSession) cameraCaptureSession).createHighSpeedRequestList(captureRequestX) : Collections.EMPTY_LIST, captureCallbackA);
                    return;
                } catch (CameraAccessException e2) {
                    chj.F("CaptureSession", "Unable to access camera: " + e2.getMessage());
                    Thread.dumpStack();
                    return;
                }
                throw th;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object p(long j, yk6 yk6Var) {
        ods odsVar;
        Object objA;
        if (yk6Var instanceof ods) {
            odsVar = (ods) yk6Var;
            int i = odsVar.k;
            if ((i & Level.ALL_INT) != 0) {
                odsVar.k = i - Level.ALL_INT;
            } else {
                odsVar = new ods(this, yk6Var);
            }
        } else {
            odsVar = new ods(this, yk6Var);
        }
        Object obj = odsVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = odsVar.k;
        if (i2 == 0) {
            hzg.W(obj);
            zqe zqeVar = (zqe) this.f;
            odsVar.h = j;
            odsVar.k = 1;
            objA = zqeVar.a(j, odsVar);
            if (objA == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = odsVar.h;
            hzg.W(obj);
            objA = ((gct) obj).b;
        }
        Throwable thB = gct.b(objA);
        if (thB == null) {
            ((e6x) this.r).l((List) objA);
        } else {
            tfj.h(((ofy) this.l).a(), "RecordingDetailVideo", d6e.i(j, "Failed to load videos for map "), thB, null, null, 24);
        }
        ((e6x) this.s).m(null, Boolean.TRUE);
        return Unit.a;
    }

    public w8b q() {
        return new w8b(j740.v(new nfd((e6x) this.q, new olm((e6x) this.n, (byte) 2), new v61(3, (Continuation) null, (byte) 15))), (byte) 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object r(long j, yk6 yk6Var, String str) {
        rds rdsVar;
        if (yk6Var instanceof rds) {
            rdsVar = (rds) yk6Var;
            int i = rdsVar.j;
            if ((i & Level.ALL_INT) != 0) {
                rdsVar.j = i - Level.ALL_INT;
            } else {
                rdsVar = new rds(this, yk6Var);
            }
        } else {
            rdsVar = new rds(this, yk6Var);
        }
        Object obj = rdsVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = rdsVar.j;
        List list = null;
        if (i2 != 0) {
            if (i2 == 1) {
                hzg.W(obj);
                return ((gct) obj).b;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(obj);
        List list2 = (List) ((e6x) this.r).getValue();
        if (list2 != null) {
            List list3 = list2;
            if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                Iterator it = list3.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.f(((aek) it.next()).c.b, str)) {
                        list = list2;
                        break;
                    }
                }
            }
            if (list != null) {
                ect ectVar = gct.c;
                return list;
            }
        }
        zqe zqeVar = (zqe) this.f;
        rdsVar.j = 1;
        Object objA = zqeVar.a(j, rdsVar);
        return objA == vo6Var ? vo6Var : objA;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    public Object s(xm6 xm6Var, n3r n3rVar, yk6 yk6Var) {
        wds wdsVar;
        Object value;
        kds kdsVarW;
        String str;
        e6x e6xVar = (e6x) this.n;
        if (yk6Var instanceof wds) {
            wdsVar = (wds) yk6Var;
            int i = wdsVar.j;
            if ((i & Level.ALL_INT) != 0) {
                wdsVar.j = i - Level.ALL_INT;
            } else {
                wdsVar = new wds(this, yk6Var);
            }
        } else {
            wdsVar = new wds(this, yk6Var);
        }
        Object obj = wdsVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = wdsVar.j;
        Object objB = null;
        if (i2 == 0) {
            hzg.W(obj);
            if (((kds) e6xVar.getValue()).c.contains(xm6Var)) {
                n3rVar.getClass();
                File file = n3rVar.c;
                wh20 wh20Var = n3rVar.d;
                String str2 = wh20Var.c + "x" + wh20Var.d + " @" + wh20Var.e + "deg";
                tfj tfjVarA = ((ofy) this.l).a();
                String str3 = n3rVar.a;
                Uri uri = n3rVar.b;
                String path = file.getPath();
                long j = wh20Var.b;
                String strR = wu9.r(wh20Var.a);
                boolean z = wh20Var.f;
                vie vieVar = wh20Var.g;
                StringBuilder sb = new StringBuilder("Prepared video ");
                sb.append(str3);
                sb.append(" from ");
                sb.append(uri);
                sb.append(": file=");
                sh5.t(j, path, ", bytes=", sb);
                rr4.B(sb, ", duration=", strR, ", ", str2);
                sb.append(", hasVideoTrack=");
                sb.append(z);
                sb.append(", location=");
                sb.append(vieVar);
                sb.append(", ");
                tfj.i(tfjVarA, "RecordingDetailVideo", sb.toString(), null, 12);
                do {
                    value = e6xVar.getValue();
                    kdsVarW = q2j.W((kds) value, xm6Var);
                } while (!e6xVar.k(value, kds.a(kdsVarW, false, false, null, CollectionsKt.t0(kdsVarW.d, n3rVar), null, null, false, false, false, null, 1015)));
                e92 e92Var = (e92) ((e6x) this.q).getValue();
                if (e92Var != null) {
                    long j2 = e92Var.a;
                    qoa qoaVar = (qoa) this.e;
                    ji20 ji20Var = ji20.Map;
                    qoaVar.getClass();
                    ji20Var.getClass();
                    String str4 = n3rVar.a;
                    String path2 = file.getPath();
                    path2.getClass();
                    vie vieVar2 = wh20Var.g;
                    Instant instant = wh20Var.h;
                    wi20 wi20Var = new wi20(str4, path2, ji20Var, j2, vieVar2, instant);
                    Object obj2 = qoaVar.a.get();
                    obj2.getClass();
                    y830 y830Var = (y830) obj2;
                    v1b v1bVar = v1b.KEEP;
                    oh9 oh9Var = new oh9(CreateVideoUploadWorker.class);
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    l0n l0nVar = l0n.CONNECTED;
                    l0nVar.getClass();
                    ((t930) oh9Var.b).j = new a96(l0nVar, false, false, false, false, -1L, -1L, CollectionsKt.Q0(linkedHashSet));
                    yy2 yy2Var = yy2.EXPONENTIAL;
                    TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                    oh9Var.h(yy2Var, 10000L, timeUnit);
                    an1 an1Var = new an1((byte) 1);
                    an1Var.f(wi20Var.a().a);
                    an1Var.a.put("WORKER_CLASS_KEY", "CreateVideoUploadWorker");
                    ((t930) oh9Var.b).e = an1Var.b();
                    ((Set) oh9Var.d).add("CreateVideoUploadWorker");
                    List listSingletonList = Collections.singletonList(oh9Var.b());
                    if (listSingletonList.isEmpty()) {
                        k530.l("beginUniqueWork needs at least one OneTimeWorkRequest.");
                        return null;
                    }
                    l830 l830Var = new l830(y830Var, str4, v1bVar, listSingletonList, null);
                    oh9 oh9Var2 = new oh9(VideoUploadWorker.class);
                    ((t930) oh9Var2.b).j = new a96(l0nVar, false, false, false, false, -1L, -1L, CollectionsKt.Q0(new LinkedHashSet()));
                    oh9Var2.h(yy2Var, 10000L, timeUnit);
                    an1 an1Var2 = new an1((byte) 1);
                    an1Var2.f(wi20Var.a().a);
                    an1Var2.a.put("WORKER_CLASS_KEY", "VideoUploadWorker");
                    ((t930) oh9Var2.b).e = an1Var2.b();
                    ((Set) oh9Var2.d).add("VideoUploadWorker");
                    List listSingletonList2 = Collections.singletonList(oh9Var2.b());
                    if (listSingletonList2.isEmpty()) {
                        str = str4;
                    } else {
                        str = str4;
                        l830Var = new l830(y830Var, str, v1bVar, listSingletonList2, Collections.singletonList(l830Var));
                    }
                    l830Var.a();
                    tfj tfjVarA2 = qoaVar.b.a();
                    StringBuilder sbT = u.t(j2, "Enqueued video ", str, " for map ");
                    sbT.append(" as ");
                    sbT.append(ji20Var);
                    sbT.append(": file=");
                    sbT.append(path2);
                    sbT.append(", location=");
                    sbT.append(vieVar2);
                    sbT.append(", recordedAt=");
                    sbT.append(instant);
                    tfj.i(tfjVarA2, "VideoUpload", sbT.toString(), null, 12);
                }
                return Unit.a;
            }
            u64 u64Var = (u64) this.g;
            File file2 = n3rVar.c;
            wdsVar.j = 1;
            objB = u64Var.b(wdsVar, file2, null);
            if (objB == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            vi20 vi20Var = (vi20) obj;
            if (vi20Var != null) {
                objB = vi20Var.a;
            }
        }
        return Unit.a;
    }

    public lpi t(gqv gqvVar, CameraDevice cameraDevice, u2y u2yVar) {
        lpi lpiVarP;
        synchronized (this.b) {
            try {
                byte b = 2;
                if (((m84) this.l).ordinal() != 2) {
                    chj.F("CaptureSession", "Open not allowed in state: " + ((m84) this.l));
                    return new dfg(new IllegalStateException("open() should not allow the state: " + ((m84) this.l)), (byte) 1);
                }
                z(m84.GET_SURFACE);
                ArrayList arrayList = new ArrayList(gqvVar.b());
                this.j = arrayList;
                this.e = u2yVar;
                synchronized (u2yVar.o) {
                    u2yVar.p = arrayList;
                    lpiVarP = u2yVar.p(arrayList);
                }
                ed4 ed4VarC0 = k4q.c0(u5e.a(lpiVarP), new v90(this, gqvVar, cameraDevice, b), ((u2y) this.e).c);
                ed4VarC0.k(new b6e(ed4VarC0, new pxm(this), (byte) 0), ((u2y) this.e).c);
                return k4q.U(ed4VarC0);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0068, code lost:
    
        if (s(r1, (defpackage.n3r) r2, r3) == r4) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object u(defpackage.xm6 r25, defpackage.yk6 r26) {
        /*
            Method dump skipped, instruction units count: 256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o84.u(xm6, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0084  */
    /* JADX WARN: Code duplicated, block: B:22:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:25:0x00af  */
    /* JADX WARN: Code duplicated, block: B:26:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x00a2 -> B:23:0x00a7). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public java.lang.Object v(java.util.Set r36, kotlin.coroutines.Continuation r37) {
        /*
            Method dump skipped, instruction units count: 512
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o84.v(java.util.Set, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:15:0x0051 A[Catch: all -> 0x0021, TryCatch #0 {all -> 0x0021, blocks: (B:4:0x0009, B:6:0x0013, B:23:0x008b, B:8:0x0017, B:10:0x001d, B:13:0x0024, B:15:0x0051, B:16:0x0055, B:18:0x005b, B:19:0x0066, B:21:0x0068, B:22:0x0086, B:26:0x008f, B:27:0x00a4), top: B:30:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:18:0x005b A[Catch: all -> 0x0021, TryCatch #0 {all -> 0x0021, blocks: (B:4:0x0009, B:6:0x0013, B:23:0x008b, B:8:0x0017, B:10:0x001d, B:13:0x0024, B:15:0x0051, B:16:0x0055, B:18:0x005b, B:19:0x0066, B:21:0x0068, B:22:0x0086, B:26:0x008f, B:27:0x00a4), top: B:30:0x0009 }] */
    public lpi w() {
        ww3 ww3VarG;
        synchronized (this.b) {
            try {
                int iOrdinal = ((m84) this.l).ordinal();
                if (iOrdinal == 0) {
                    throw new IllegalStateException("release() should not be possible in state: " + ((m84) this.l));
                }
                switch (iOrdinal) {
                    case 2:
                        z(m84.RELEASED);
                        return dfg.d;
                    case 3:
                        oo3.C((u2y) this.e, "The Opener shouldn't null in state:" + ((m84) this.l));
                        ((u2y) this.e).q();
                        z(m84.RELEASED);
                        return dfg.d;
                    case 4:
                        ww3VarG = (ww3) this.m;
                        if (ww3VarG == null) {
                            ww3VarG = dl5.G(new l84(this));
                            this.m = ww3VarG;
                        }
                        return ww3VarG;
                    case 5:
                    case 7:
                        u2y u2yVar = (u2y) this.f;
                        if (u2yVar != null) {
                            u2yVar.i();
                        }
                        z(m84.RELEASING);
                        ((ayh) this.q).e();
                        oo3.C((u2y) this.e, "The Opener shouldn't null in state:" + ((m84) this.l));
                        if (((u2y) this.e).q()) {
                            h();
                            return dfg.d;
                        }
                        ww3VarG = (ww3) this.m;
                        if (ww3VarG == null) {
                            ww3VarG = dl5.G(new l84(this));
                            this.m = ww3VarG;
                        }
                        return ww3VarG;
                    case 6:
                        z(m84.RELEASING);
                        ((ayh) this.q).e();
                        oo3.C((u2y) this.e, "The Opener shouldn't null in state:" + ((m84) this.l));
                        if (((u2y) this.e).q()) {
                            h();
                            return dfg.d;
                        }
                        ww3VarG = (ww3) this.m;
                        if (ww3VarG == null) {
                            ww3VarG = dl5.G(new l84(this));
                            this.m = ww3VarG;
                        }
                        return ww3VarG;
                    default:
                        return dfg.d;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:70:0x019b  */
    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x01a7, code lost:
    
        if (f(r10, r4) == r5) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01e2, code lost:
    
        if (f(r3, r4) == r5) goto L84;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object x(defpackage.rn r27, defpackage.yk6 r28) {
        /*
            Method dump skipped, instruction units count: 488
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o84.x(rn, yk6):java.lang.Object");
    }

    public void y(gqv gqvVar) {
        synchronized (this.b) {
            try {
                switch (((m84) this.l).ordinal()) {
                    case 0:
                        throw new IllegalStateException("setSessionConfig() should not be possible in state: " + ((m84) this.l));
                    case 1:
                    case 4:
                    case 5:
                        throw new IllegalStateException("Session configuration cannot be set on a closed/released session.");
                    case 2:
                    case 3:
                    case 6:
                        this.g = gqvVar;
                        break;
                    case 7:
                        this.g = gqvVar;
                        if (gqvVar == null) {
                            return;
                        }
                        if (!((HashMap) this.h).keySet().containsAll(gqvVar.b())) {
                            chj.F("CaptureSession", "Does not have the proper configured lists");
                            return;
                        } else {
                            chj.D("CaptureSession", "Attempting to submit CaptureRequest after setting");
                            o((gqv) this.g);
                        }
                        break;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void z(m84 m84Var) {
        if (m84Var.ordinal() > ((m84) this.k).ordinal()) {
            this.k = m84Var;
        }
        this.l = m84Var;
        if (!u9z.d() || ((m84) this.k).ordinal() < m84.GET_SURFACE.ordinal()) {
            return;
        }
        u9z.e(m84Var.ordinal(), "CX:C2State[" + String.format("CaptureSession@%x", Integer.valueOf(hashCode())) + "]");
    }

    public o84(hx9 hx9Var, jkh jkhVar, boolean z) {
        this.b = new Object();
        this.c = new ArrayList();
        this.h = new HashMap();
        this.j = Collections.EMPTY_LIST;
        m84 m84Var = m84.UNINITIALIZED;
        this.k = m84Var;
        this.l = m84Var;
        this.i = new HashMap();
        this.o = new eig((byte) 7);
        this.p = new eig((byte) 10);
        z(m84.INITIALIZED);
        this.r = hx9Var;
        this.d = new n84(this);
        this.q = new ayh(jkhVar.c(CaptureNoResponseQuirk.class));
        this.s = new qop(jkhVar, (byte) 6);
        this.a = z;
    }
}
