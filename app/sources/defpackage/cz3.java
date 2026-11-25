package defpackage;

import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.Build;
import android.util.Pair;
import android.util.Size;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class cz3 implements i34 {
    public final String a;
    public final g24 b;
    public final z340 c;
    public ky3 e;
    public final vks f;
    public final jkh h;
    public final Object d = new Object();
    public ArrayList g = null;

    public cz3(r34 r34Var, String str) {
        str.getClass();
        this.a = str;
        g24 g24VarB = r34Var.b(str);
        this.b = g24VarB;
        z340 z340Var = new z340((byte) 10, false);
        z340Var.c = this;
        this.c = z340Var;
        this.h = yqk.u(g24VarB);
        new HashMap();
        try {
            Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            chj.c0("Camera2EncoderProfilesProvider", "Camera id is not an integer: " + str + ", unable to create Camera2EncoderProfilesProvider");
        }
        this.f = new vks(new yq2(u44.CLOSED, null));
    }

    @Override // defpackage.i34
    public final Set a() {
        return ((gx9) hx9.d(this.b).a).a();
    }

    @Override // defpackage.i34
    public final int b() {
        return p(0);
    }

    @Override // defpackage.i34
    public final String c() {
        return this.a;
    }

    @Override // defpackage.i34
    public final Rect e() {
        Rect rect = (Rect) this.b.a(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
        if ("robolectric".equals(Build.FINGERPRINT) && rect == null) {
            return new Rect(0, 0, 4000, 3000);
        }
        rect.getClass();
        return rect;
    }

    @Override // defpackage.i34
    public final int f() {
        Integer num = (Integer) this.b.a(CameraCharacteristics.LENS_FACING);
        oo3.w("Unable to get the lens facing of the camera.", num != null);
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            return 0;
        }
        if (iIntValue == 1) {
            return 1;
        }
        if (iIntValue == 2) {
            return 2;
        }
        chj.c0("LensFacingUtil", "The given lens facing integer: " + iIntValue + " can not be recognized.");
        return -1;
    }

    @Override // defpackage.i34
    public final List g(int i) {
        euw euwVarC = this.b.c();
        HashMap map = (HashMap) euwVarC.f;
        Size[] sizeArr = null;
        if (!map.containsKey(Integer.valueOf(i))) {
            Size[] highResolutionOutputSizes = ((StreamConfigurationMap) ((yuf) euwVarC.c).c).getHighResolutionOutputSizes(i);
            if (highResolutionOutputSizes != null && highResolutionOutputSizes.length > 0) {
                highResolutionOutputSizes = ((phm) euwVarC.d).s(highResolutionOutputSizes, i);
            }
            map.put(Integer.valueOf(i), highResolutionOutputSizes);
            if (highResolutionOutputSizes != null) {
                sizeArr = (Size[]) highResolutionOutputSizes.clone();
            }
        } else if (((Size[]) map.get(Integer.valueOf(i))) != null) {
            sizeArr = (Size[]) ((Size[]) map.get(Integer.valueOf(i))).clone();
        }
        return sizeArr != null ? Arrays.asList(sizeArr) : Collections.EMPTY_LIST;
    }

    @Override // defpackage.i34
    public final xqi getCameraState() {
        return this.f;
    }

    @Override // defpackage.i34
    public final Object h() {
        return (CameraCharacteristics) this.b.b.c;
    }

    @Override // defpackage.i34
    public final jkh i() {
        return this.h;
    }

    @Override // defpackage.i34
    public final List j(int i) {
        Size[] sizeArrJ = this.b.c().j(i);
        return sizeArrJ != null ? Arrays.asList(sizeArrJ) : Collections.EMPTY_LIST;
    }

    @Override // defpackage.i34
    public final Set k() {
        HashSet hashSet = new HashSet();
        int[] iArr = (int[]) this.b.a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
        if (iArr != null) {
            for (int i : iArr) {
                hashSet.add(Integer.valueOf(i));
            }
        }
        return hashSet;
    }

    @Override // defpackage.i34
    public final void l(p14 p14Var) {
        synchronized (this.d) {
            try {
                ky3 ky3Var = this.e;
                if (ky3Var != null) {
                    ky3Var.c.execute(new s41(ky3Var, p14Var, (byte) 15));
                    return;
                }
                ArrayList arrayList = this.g;
                if (arrayList == null) {
                    return;
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (((Pair) it.next()).first == p14Var) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.i34
    public final void m(Executor executor, hy3 hy3Var) {
        synchronized (this.d) {
            try {
                ky3 ky3Var = this.e;
                if (ky3Var != null) {
                    ky3Var.c.execute(new h1(ky3Var, executor, hy3Var, (byte) 6));
                    return;
                }
                ArrayList arrayList = this.g;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    this.g = arrayList;
                }
                arrayList.add(new Pair(hy3Var, executor));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.i34
    public final String o() {
        Integer num = (Integer) this.b.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        num.getClass();
        return num.intValue() == 2 ? "androidx.camera.camera2.legacy" : "androidx.camera.camera2";
    }

    @Override // defpackage.i34
    public final int p(int i) {
        Integer num = (Integer) this.b.a(CameraCharacteristics.SENSOR_ORIENTATION);
        num.getClass();
        return doj.F(doj.P(i), num.intValue(), 1 == f());
    }

    @Override // defpackage.i34
    public final Set q() {
        int[] outputFormats;
        try {
            outputFormats = ((StreamConfigurationMap) ((yuf) this.b.c().c).c).getOutputFormats();
        } catch (IllegalArgumentException | NullPointerException e) {
            chj.d0("StreamConfigurationMapCompatBaseImpl", "Failed to get output formats from StreamConfigurationMap", e);
            outputFormats = null;
        }
        int[] iArr = outputFormats != null ? (int[]) outputFormats.clone() : null;
        if (iArr == null) {
            return new HashSet();
        }
        HashSet hashSet = new HashSet();
        for (int i : iArr) {
            hashSet.add(Integer.valueOf(i));
        }
        return hashSet;
    }

    public final void r(ky3 ky3Var) {
        String strF;
        synchronized (this.d) {
            try {
                this.e = ky3Var;
                ArrayList<Pair> arrayList = this.g;
                if (arrayList != null) {
                    for (Pair pair : arrayList) {
                        ky3 ky3Var2 = this.e;
                        ky3Var2.c.execute(new h1(ky3Var2, (Executor) pair.second, (p14) pair.first, (byte) 6));
                    }
                    this.g = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Integer num = (Integer) this.b.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        num.getClass();
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            strF = "INFO_SUPPORTED_HARDWARE_LEVEL_LIMITED";
        } else if (iIntValue == 1) {
            strF = "INFO_SUPPORTED_HARDWARE_LEVEL_FULL";
        } else if (iIntValue == 2) {
            strF = "INFO_SUPPORTED_HARDWARE_LEVEL_LEGACY";
        } else if (iIntValue != 3) {
            strF = iIntValue != 4 ? fbu.f(iIntValue, "Unknown value: ") : "INFO_SUPPORTED_HARDWARE_LEVEL_EXTERNAL";
        } else {
            strF = "INFO_SUPPORTED_HARDWARE_LEVEL_3";
        }
        chj.K("Camera2CameraInfo", "Device Level: ".concat(strF));
    }
}
