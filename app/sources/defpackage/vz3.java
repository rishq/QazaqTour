package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.util.ArrayMap;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class vz3 {
    public int a;
    public boolean b;
    public boolean c;
    public final Object d;
    public Object e;
    public final Object f;
    public Object g;
    public Object h;

    public vz3(y74 y74Var) {
        HashSet hashSet = new HashSet();
        this.d = hashSet;
        this.e = zgl.j();
        this.a = -1;
        this.b = false;
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.c = false;
        this.g = yhl.a();
        hashSet.addAll(y74Var.a);
        this.e = zgl.k(y74Var.b);
        this.a = y74Var.c;
        arrayList.addAll(y74Var.e);
        this.c = y74Var.f;
        f6y f6yVar = y74Var.g;
        ArrayMap arrayMap = new ArrayMap();
        ArrayMap arrayMap2 = f6yVar.a;
        for (String str : arrayMap2.keySet()) {
            arrayMap.put(str, arrayMap2.get(str));
        }
        this.g = new yhl(arrayMap);
        this.b = y74Var.d;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0052  */
    public static boolean i(TotalCaptureResult totalCaptureResult, boolean z) {
        v14 v14Var;
        t14 t14Var;
        x14 x14Var;
        boolean z2 = false;
        if (totalCaptureResult != null) {
            tb60 tb60Var = new tb60(f6y.b, totalCaptureResult, z2, (byte) 11);
            Set set = fl6.a;
            Integer num = (Integer) ((CaptureResult) tb60Var.d).get(CaptureResult.CONTROL_AF_MODE);
            if (num == null) {
                v14Var = v14.UNKNOWN;
            } else {
                int iIntValue = num.intValue();
                if (iIntValue == 0) {
                    v14Var = v14.OFF;
                } else if (iIntValue == 1 || iIntValue == 2) {
                    v14Var = v14.ON_MANUAL_AUTO;
                } else if (iIntValue == 3 || iIntValue == 4) {
                    v14Var = v14.ON_CONTINUOUS_AUTO;
                } else if (iIntValue != 5) {
                    chj.F("C2CameraCaptureResult", "Undefined af mode: " + num);
                    v14Var = v14.UNKNOWN;
                } else {
                    v14Var = v14.OFF;
                }
            }
            boolean z3 = v14Var == v14.OFF || fl6.a.contains(tb60Var.m());
            Integer num2 = (Integer) ((CaptureResult) tb60Var.d).get(CaptureResult.CONTROL_AE_MODE);
            if (num2 == null) {
                t14Var = t14.UNKNOWN;
            } else {
                int iIntValue2 = num2.intValue();
                if (iIntValue2 == 0) {
                    t14Var = t14.OFF;
                } else if (iIntValue2 == 1) {
                    t14Var = t14.ON;
                } else if (iIntValue2 == 2) {
                    t14Var = t14.ON_AUTO_FLASH;
                } else if (iIntValue2 == 3) {
                    t14Var = t14.ON_ALWAYS_FLASH;
                } else if (iIntValue2 != 4) {
                    t14Var = iIntValue2 != 5 ? t14.UNKNOWN : t14.ON_EXTERNAL_FLASH;
                } else {
                    t14Var = t14.ON_AUTO_FLASH_REDEYE;
                }
            }
            boolean z4 = t14Var == t14.OFF;
            boolean z5 = !z ? !(z4 || fl6.c.contains(tb60Var.w())) : !(z4 || fl6.d.contains(tb60Var.w()));
            Integer num3 = (Integer) ((CaptureResult) tb60Var.d).get(CaptureResult.CONTROL_AWB_MODE);
            if (num3 != null) {
                switch (num3.intValue()) {
                    case 0:
                        x14Var = x14.OFF;
                        break;
                    case 1:
                        x14Var = x14.AUTO;
                        break;
                    case 2:
                        x14Var = x14.INCANDESCENT;
                        break;
                    case 3:
                        x14Var = x14.FLUORESCENT;
                        break;
                    case 4:
                        x14Var = x14.WARM_FLUORESCENT;
                        break;
                    case 5:
                        x14Var = x14.DAYLIGHT;
                        break;
                    case 6:
                        x14Var = x14.CLOUDY_DAYLIGHT;
                        break;
                    case 7:
                        x14Var = x14.TWILIGHT;
                        break;
                    case 8:
                        x14Var = x14.SHADE;
                        break;
                    default:
                        x14Var = x14.UNKNOWN;
                        break;
                }
            } else {
                x14Var = x14.UNKNOWN;
            }
            boolean z6 = x14Var == x14.OFF || fl6.b.contains(tb60Var.r());
            chj.D("ConvergenceUtils", "checkCaptureResult, AE=" + tb60Var.w() + " AF =" + tb60Var.m() + " AWB=" + tb60Var.r());
            if (z3 && z5 && z6) {
                return true;
            }
        }
        return false;
    }

    public static boolean j(int i, TotalCaptureResult totalCaptureResult) {
        chj.D("Camera2CapturePipeline", "isFlashRequired: flashMode = " + i);
        if (i == 0) {
            Integer num = totalCaptureResult != null ? (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AE_STATE) : null;
            chj.D("Camera2CapturePipeline", "isFlashRequired: aeState = " + num);
            return num != null && num.intValue() == 4;
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    r82.g(i);
                }
            }
            return false;
        }
        return true;
    }

    public void a(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            b((p14) it.next());
        }
    }

    public void b(p14 p14Var) {
        ArrayList arrayList = (ArrayList) this.f;
        if (arrayList.contains(p14Var)) {
            return;
        }
        arrayList.add(p14Var);
    }

    public void c(lq5 lq5Var) {
        for (er2 er2Var : lq5Var.c()) {
            ((zgl) this.e).b(er2Var, null);
            ((zgl) this.e).l(er2Var, lq5Var.f(er2Var), lq5Var.g(er2Var));
        }
    }

    public void d(bt8 bt8Var) {
        ((HashSet) this.d).add(bt8Var);
    }

    public y74 e() {
        ArrayList arrayList = new ArrayList((HashSet) this.d);
        ebo eboVarI = ebo.i((zgl) this.e);
        int i = this.a;
        boolean z = this.b;
        ArrayList arrayList2 = new ArrayList((ArrayList) this.f);
        boolean z2 = this.c;
        yhl yhlVar = (yhl) this.g;
        f6y f6yVar = f6y.b;
        ArrayMap arrayMap = new ArrayMap();
        for (String str : yhlVar.a.keySet()) {
            arrayMap.put(str, yhlVar.a.get(str));
        }
        return new y74(arrayList, eboVarI, i, z, arrayList2, z2, new f6y(arrayMap), (b24) this.h);
    }

    public void f() {
        ArrayDeque arrayDeque = (ArrayDeque) this.g;
        arrayDeque.getClass();
        arrayDeque.clear();
        cnw cnwVar = (cnw) this.h;
        cnwVar.getClass();
        cnwVar.clear();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0081  */
    public nz3 g(int i, int i2, int i3) {
        boolean z;
        int i4;
        ky3 ky3Var = (ky3) this.d;
        jkh jkhVar = (jkh) this.f;
        qop qopVar = new qop(jkhVar, (byte) 4);
        int i5 = this.a;
        dmv dmvVar = (dmv) this.g;
        dif difVar = (dif) this.h;
        nz3 nz3Var = new nz3(i5, dmvVar, difVar, ky3Var, this.c, qopVar);
        ArrayList arrayList = nz3Var.a;
        if (i == 0) {
            arrayList.add(new iz3(ky3Var));
        }
        if (i2 != 3) {
            if (this.b) {
                boolean z2 = ((eig) this.e).c;
                if (z2 || this.a == 3 || i3 == 1) {
                    if (!z2) {
                        int i6 = ((AtomicInteger) ky3Var.p.c).get();
                        chj.D("Camera2CameraControlImp", "isInVideoUsage: mVideoUsageControl value = " + i6);
                        z = i6 <= 0;
                    }
                    i4 = i2;
                    arrayList.add(new uz3(ky3Var, i4, dmvVar, difVar, z));
                } else {
                    arrayList.add(new hz3(ky3Var, i2, qopVar));
                }
            }
            StringBuilder sbS = d6e.s(i, i4, "createPipeline: captureMode = ", ", flashMode = ", ", flashType = ");
            sbS.append(i3);
            sbS.append(", pipeline tasks = ");
            sbS.append(arrayList);
            chj.D("Camera2CapturePipeline", sbS.toString());
            return nz3Var;
        }
        arrayList.add(new sz3(ky3Var, dmvVar, difVar, new vwh(jkhVar)));
        i4 = i2;
        StringBuilder sbS2 = d6e.s(i, i4, "createPipeline: captureMode = ", ", flashMode = ", ", flashType = ");
        sbS2.append(i3);
        sbS2.append(", pipeline tasks = ");
        sbS2.append(arrayList);
        chj.D("Camera2CapturePipeline", sbS2.toString());
        return nz3Var;
    }

    public void h() {
        if (((ArrayDeque) this.g) == null) {
            this.g = new ArrayDeque(4);
        }
        if (((cnw) this.h) == null) {
            this.h = new cnw();
        }
    }

    public zmh k(zmh zmhVar) {
        zmhVar.getClass();
        return ((yg8) this.e).T(zmhVar);
    }

    public vz3(ky3 ky3Var, g24 g24Var, jkh jkhVar, dmv dmvVar, dif difVar) {
        this.a = 1;
        this.d = ky3Var;
        Integer num = (Integer) g24Var.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        this.c = num != null && num.intValue() == 2;
        this.g = dmvVar;
        this.h = difVar;
        this.f = jkhVar;
        this.e = new eig(jkhVar, (byte) 11);
        this.b = o2o.C(new pe(g24Var, (byte) 27));
    }

    public vz3() {
        this.d = new HashSet();
        this.e = zgl.j();
        this.a = -1;
        this.b = false;
        this.f = new ArrayList();
        this.c = false;
        this.g = yhl.a();
    }

    public vz3(boolean z, boolean z2, boolean z3, n410 n410Var, yg8 yg8Var, isg isgVar) {
        n410Var.getClass();
        yg8Var.getClass();
        isgVar.getClass();
        this.b = z;
        this.c = z2;
        this.d = n410Var;
        this.e = yg8Var;
        this.f = isgVar;
    }
}
