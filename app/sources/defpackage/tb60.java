package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.database.SQLException;
import android.hardware.camera2.CaptureResult;
import android.os.Handler;
import android.os.Looper;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.view.Menu;
import android.view.MenuItem;
import android.view.ViewGroup;
import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.community.localfeed.search.ui.LocalFeedSearchFragment;
import com.alltrails.alltrails.ui.contentlist.collablists.invite.InviteInformationModalDialog;
import com.alltrails.alltrails.ui.navigator.overflowmenu.settings.SettingsFragment;
import com.alltrails.infra.wear.datalayer.AllTrailsWearableListenerService;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.time.Instant;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;
import java.util.logging.Logger;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public class tb60 implements vb60, qc, b24, ih8, p61, tl6, t5e {
    public static final tb60 e;
    public final /* synthetic */ byte b;
    public final Object c;
    public Object d;

    static {
        Float fValueOf = Float.valueOf(1.0f);
        Float fValueOf2 = Float.valueOf(0.0f);
        e = new tb60(new e2p(fValueOf2, fValueOf2), new e2p(fValueOf, fValueOf), false, (byte) 1);
    }

    public tb60(byte b) {
        this.b = b;
        switch (b) {
            case 15:
                e6x e6xVarO = al6.O(new Pair(Integer.valueOf(Level.ALL_INT), null));
                this.c = e6xVarO;
                this.d = new ku5(e6xVarO, (byte) 0);
                break;
            case 19:
                e6x e6xVarO2 = al6.O(kl7.h);
                this.c = e6xVarO2;
                this.d = oo3.s(e6xVarO2);
                break;
            default:
                this.c = ByteBuffer.allocateDirect(500);
                break;
        }
    }

    public static void B(SQLException sQLException) {
        String message = sQLException.getMessage();
        if (message == null) {
            throw sQLException;
        }
        if (!StringsKt.L(message, "unique", true) && !StringsKt.L(message, "2067", false) && !StringsKt.L(message, "1555", false)) {
            throw sQLException;
        }
    }

    public static tb60 U(we60 we60Var) {
        return new tb60((Object) we60Var, (Object) zb60.b(we60Var.E()), (byte) 0);
    }

    public xr3 A() {
        if (((ks4) this.c).B() == 0) {
            return new xr3((byte[]) this.d);
        }
        k530.f("Did not write as much data as expected.");
        return null;
    }

    public boolean C(int i) {
        return ((i6d) this.c).a.get(i);
    }

    public f63[] D(Handler handler, g2b g2bVar, g2b g2bVar2, g2b g2bVar3, g2b g2bVar4) {
        ArrayList arrayList = new ArrayList();
        Object obj = this.c;
        Context context = (Context) obj;
        upk upkVar = new upk(context);
        hn3 hn3Var = (hn3) this.d;
        upkVar.c = hn3Var;
        upkVar.d = (short) 5000;
        upkVar.e = handler;
        upkVar.f = g2bVar;
        upkVar.g = (byte) 50;
        ln1.F(!upkVar.b);
        Handler handler2 = upkVar.e;
        ln1.F((handler2 == null && upkVar.f == null) || !(handler2 == null || upkVar.f == null));
        upkVar.b = true;
        arrayList.add(new wpk(upkVar));
        x46 x46Var = new x46(context);
        ln1.F(!x46Var.b);
        x46Var.b = true;
        if (((pl40) x46Var.e) == null) {
            x46Var.e = new pl40(new nd2[0]);
        }
        ie2 ie2Var = (ie2) x46Var.g;
        el8 el8Var = (el8) x46Var.h;
        if (ie2Var == null) {
            if (el8Var == null) {
                x46Var.h = new el8(context);
            }
            if (((a0t) x46Var.f) == null) {
                x46Var.f = a0t.f;
            }
            n640 n640Var = new n640(context);
            tc2 tc2Var = context != null ? null : (tc2) x46Var.d;
            Context context2 = (Context) n640Var.c;
            if (context2 == null) {
                n640Var.f = tc2Var;
            }
            el8 el8Var2 = (el8) x46Var.h;
            n640Var.d = el8Var2;
            n640Var.e = (a0t) x46Var.f;
            if (el8Var2 == null) {
                n640Var.d = new el8(context2);
            }
            x46Var.g = new ie2(n640Var);
        } else {
            ln1.F(el8Var == null);
            ln1.F(((a0t) x46Var.f) == null);
        }
        arrayList.add(new ipk((Context) obj, hn3Var, handler, g2bVar2, new ll8(x46Var)));
        arrayList.add(new xny(g2bVar3, handler.getLooper()));
        Looper looper = handler.getLooper();
        for (int i = 0; i < 4; i++) {
            arrayList.add(new x2l(g2bVar4, looper));
        }
        arrayList.add(new v34());
        arrayList.add(new ocg(new nu50(context, (byte) 1)));
        return (f63[]) arrayList.toArray(new f63[0]);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public Object E(gl7 gl7Var, yk6 yk6Var) {
        hl7 hl7Var;
        Object value;
        LinkedHashMap linkedHashMap;
        Object value2;
        LinkedHashMap linkedHashMap2;
        Object value3;
        kl7 kl7Var;
        ArrayList arrayList;
        e6x e6xVar = (e6x) this.c;
        if (yk6Var instanceof hl7) {
            hl7Var = (hl7) yk6Var;
            int i = hl7Var.k;
            if ((i & Level.ALL_INT) != 0) {
                hl7Var.k = i - Level.ALL_INT;
            } else {
                hl7Var = new hl7(this, yk6Var);
            }
        } else {
            hl7Var = new hl7(this, yk6Var);
        }
        Object obj = hl7Var.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = hl7Var.k;
        if (i2 == 0) {
            hzg.W(obj);
            String str = gl7Var.a;
            do {
                value = e6xVar.getValue();
                linkedHashMap = new LinkedHashMap(((kl7) e6xVar.getValue()).b);
                linkedHashMap.put(str, Boolean.FALSE);
                Unit unit = Unit.a;
            } while (!e6xVar.k(value, kl7.a((kl7) value, null, linkedHashMap, null, false, null, 29)));
            hl7Var.h = gl7Var;
            hl7Var.k = 1;
            if (cn1.I(400L, hl7Var) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            gl7Var = hl7Var.h;
            hzg.W(obj);
        }
        gl7 gl7Var2 = gl7Var;
        String str2 = gl7Var2.a;
        do {
            value2 = e6xVar.getValue();
            linkedHashMap2 = new LinkedHashMap(((kl7) e6xVar.getValue()).b);
            linkedHashMap2.remove(str2);
            Unit unit2 = Unit.a;
        } while (!e6xVar.k(value2, kl7.a((kl7) value2, null, linkedHashMap2, null, false, null, 29)));
        do {
            value3 = e6xVar.getValue();
            kl7Var = (kl7) value3;
            tfg tfgVar = kl7Var.a;
            arrayList = new ArrayList();
            for (Object obj2 : tfgVar.b) {
                if (!Intrinsics.f(((gl7) obj2).a, gl7Var2.a)) {
                    arrayList.add(obj2);
                }
            }
        } while (!e6xVar.k(value3, kl7.a(kl7Var, isg.c0(arrayList), null, null, false, null, 30)));
        return Unit.a;
    }

    public Object F(oue oueVar, lwx lwxVar) {
        Object yk7Var;
        x8g x8gVar;
        if (oueVar != null) {
            if (oueVar instanceof lue) {
                yk7Var = zk7.f;
            } else if (oueVar instanceof mue) {
                mue mueVar = (mue) oueVar;
                String str = mueVar.c;
                String str2 = mueVar.b;
                if (Intrinsics.f(str, "close-circle")) {
                    mx8 mx8Var = mx8.a;
                    x8gVar = ax8.D;
                } else {
                    mx8 mx8Var2 = mx8.a;
                    x8gVar = bx8.I;
                }
                yk7Var = new yk7(x8gVar, str2 != null ? new apy(str2) : new bpy(R.string.custom_routes_default_error_handling_message));
            } else if (oueVar instanceof nue) {
                yk7Var = fl7.f;
            }
            Object objP = P(a.c(yk7Var), lwxVar);
            return objP == vo6.COROUTINE_SUSPENDED ? objP : Unit.a;
        }
        k530.a();
        return null;
    }

    public ks4 G() {
        return (ks4) this.c;
    }

    public hvo H() {
        y9 y9Var = y9.l;
        s9 s9Var = (s9) this.d;
        hm2 hm2Var = s9Var.a;
        hm2 hm2Var2 = s9Var.a;
        ws10 ws10Var = hm2Var.k;
        ws10Var.getClass();
        if (ws10Var.t()) {
            ws10 ws10Var2 = hm2Var2.k;
            ws10Var2.getClass();
            String strA = ws10Var2.a();
            ws10 ws10Var3 = hm2Var2.k;
            ws10Var3.getClass();
            String strD = ws10Var3.d();
            long jE = ws10Var3.e();
            apv apvVar = null;
            if (strD != null) {
                Instant instantOfEpochSecond = Instant.ofEpochSecond(jE);
                instantOfEpochSecond.getClass();
                apv apvVar2 = new apv(strD, instantOfEpochSecond);
                if (!StringsKt.T(apvVar2.a)) {
                    apvVar = apvVar2;
                }
            }
            boolean z = false;
            boolean z2 = strA != null;
            boolean z3 = apvVar != null;
            boolean z4 = ((i2h) this.c).e;
            boolean z5 = z3 && z4;
            if (z2 && z4) {
                z = true;
            }
            if (!z2 || z4) {
                if (z5) {
                    if (apvVar != null) {
                        return new w9(apvVar);
                    }
                } else if (z && strA != null) {
                    return new x9(strA);
                }
            } else if (strA != null) {
                return new x9(strA);
            }
        }
        return y9Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object I(yk6 yk6Var) {
        b64 b64Var;
        if (yk6Var instanceof b64) {
            b64Var = (b64) yk6Var;
            int i = b64Var.j;
            if ((i & Level.ALL_INT) != 0) {
                b64Var.j = i - Level.ALL_INT;
            } else {
                b64Var = new b64(this, yk6Var);
            }
        } else {
            b64Var = new b64(this, yk6Var);
        }
        Object objValueOf = b64Var.h;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i2 = b64Var.j;
        if (i2 == 0) {
            hzg.W(objValueOf);
            acc accVar = (acc) this.c;
            b64Var.j = 1;
            objValueOf = Boolean.valueOf(!((Boolean) accVar.a.getValue(accVar, acc.b[0])).booleanValue());
            if (objValueOf != obj) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                hzg.W(objValueOf);
                return objValueOf;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(objValueOf);
        if (!((Boolean) objValueOf).booleanValue()) {
            return Boolean.FALSE;
        }
        wv wvVar = (wv) this.d;
        b64Var.j = 2;
        Object objB = wvVar.a.b(ggc.FeatureBenefitsSubManagement, b64Var);
        return objB == obj ? obj : objB;
    }

    public void J(Boolean bool, String str, nm2 nm2Var) {
        sy0 dqyVar;
        if (Intrinsics.f(bool, Boolean.TRUE)) {
            nm2.Companion.getClass();
            dqyVar = new xaw(im2.b(nm2Var), str);
        } else if (Intrinsics.f(bool, Boolean.FALSE)) {
            nm2.Companion.getClass();
            dqyVar = new ndj(im2.b(nm2Var), str, cp0.Manual);
        } else {
            nm2.Companion.getClass();
            dqyVar = new dqy(im2.b(nm2Var), str);
        }
        ((hz0) this.c).b(dqyVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public Object K(int i, yk6 yk6Var) {
        g02 g02Var;
        h02 h02Var = (h02) this.c;
        if (yk6Var instanceof g02) {
            g02Var = (g02) yk6Var;
            int i2 = g02Var.k;
            if ((i2 & Level.ALL_INT) != 0) {
                g02Var.k = i2 - Level.ALL_INT;
            } else {
                g02Var = new g02(this, yk6Var);
            }
        } else {
            g02Var = new g02(this, yk6Var);
        }
        Object obj = g02Var.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = g02Var.k;
        if (i3 == 0) {
            hzg.W(obj);
            uc50 uc50Var = (uc50) h02Var.c.c;
            Integer num = new Integer(((i12) this.d).a.b.size());
            g02Var.h = i;
            g02Var.k = 1;
            if (uc50Var.l(i, num, g02Var) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i3 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = g02Var.h;
            hzg.W(obj);
        }
        tfj.b(h02Var.e.a(), "AreaDownloadWorker", d6e.h(i, "Downloaded ", " trails"), null, 12);
        h02Var.d.c();
        return Unit.a;
    }

    public void L(Object obj) {
        obj.getClass();
        e6x e6xVar = (e6x) this.c;
        e6xVar.m(null, new Pair(Integer.valueOf(((Number) ((Pair) e6xVar.getValue()).b).intValue() + 1), obj));
    }

    public y82 M() throws IOException {
        File file = (File) this.d;
        File file2 = (File) this.c;
        if (file2.exists()) {
            if (file.exists()) {
                file2.delete();
            } else if (!file2.renameTo(file)) {
                sm30.I("AtomicFile", "Couldn't rename file " + file2 + " to backup file " + file);
            }
        }
        try {
            return new y82(file2);
        } catch (FileNotFoundException e2) {
            File parentFile = file2.getParentFile();
            if (parentFile == null || !parentFile.mkdirs()) {
                throw new IOException(rr4.i(file2, "Couldn't create "), e2);
            }
            try {
                return new y82(file2);
            } catch (FileNotFoundException e3) {
                throw new IOException(rr4.i(file2, "Couldn't create "), e3);
            }
        }
    }

    public void N(ArrayList arrayList) {
        uzn uznVar;
        for (int i = 0; i < arrayList.size(); i++) {
            if (((tzn) arrayList.get(i)).a == 1) {
                try {
                    uznVar = new uzn((tzn) arrayList.get(i));
                } catch (szn unused) {
                    uznVar = null;
                }
                this.d = uznVar;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public Object O(gl7 gl7Var, yk6 yk6Var) {
        il7 il7Var;
        Object value;
        Object value2;
        e6x e6xVar = (e6x) this.c;
        if (yk6Var instanceof il7) {
            il7Var = (il7) yk6Var;
            int i = il7Var.k;
            if ((i & Level.ALL_INT) != 0) {
                il7Var.k = i - Level.ALL_INT;
            } else {
                il7Var = new il7(this, yk6Var);
            }
        } else {
            il7Var = new il7(this, yk6Var);
        }
        Object obj = il7Var.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = il7Var.k;
        if (i2 == 0) {
            hzg.W(obj);
            if (Intrinsics.f(gl7Var, bl7.f)) {
                do {
                    value = e6xVar.getValue();
                } while (!e6xVar.k(value, kl7.a((kl7) value, null, null, null, false, null, 23)));
                il7Var.h = gl7Var;
                il7Var.k = 1;
                if (cn1.I(400L, il7Var) == vo6Var) {
                    return vo6Var;
                }
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            gl7Var = il7Var.h;
            hzg.W(obj);
        }
        gl7 gl7Var2 = gl7Var;
        do {
            value2 = e6xVar.getValue();
        } while (!e6xVar.k(value2, kl7.a((kl7) value2, null, null, gl7Var2, !Intrinsics.f(gl7Var2, bl7.f), null, 19)));
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0051  */
    /* JADX WARN: Code duplicated, block: B:19:0x0066 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0067  */
    /* JADX WARN: Code duplicated, block: B:22:0x006c  */
    /* JADX WARN: Code duplicated, block: B:26:0x008a  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:34:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:41:0x010b A[LOOP:2: B:37:0x00f0->B:41:0x010b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:43:0x0099 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x0084 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x00e8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x00cc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x0108 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0067 -> B:21:0x0069). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x006c -> B:23:0x006d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:31:0x00b1
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public java.lang.Object P(java.util.List r14, defpackage.yk6 r15) {
        /*
            Method dump skipped, instruction units count: 269
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tb60.P(java.util.List, yk6):java.lang.Object");
    }

    @Override // defpackage.tl6
    public Object Q(Object obj) throws IOException {
        pbt pbtVar = (pbt) obj;
        pbtVar.getClass();
        hni hniVar = (hni) this.d;
        return hniVar.a.b((egh) this.c, pbtVar.string());
    }

    public void R(ofu ofuVar, Object obj) {
        try {
            ((u84) this.c).E(ofuVar, obj);
        } catch (SQLException e2) {
            B(e2);
            ((zi3) this.d).F(ofuVar, obj);
        }
    }

    public void S(ofu ofuVar, Object[] objArr) {
        for (Object obj : objArr) {
            try {
                ((u84) this.c).E(ofuVar, obj);
            } catch (SQLException e2) {
                B(e2);
                ((zi3) this.d).F(ofuVar, obj);
            }
        }
    }

    public long T(ofu ofuVar, Object obj) {
        try {
            return ((u84) this.c).G(ofuVar, obj);
        } catch (SQLException e2) {
            B(e2);
            ((zi3) this.d).F(ofuVar, obj);
            return -1L;
        }
    }

    @Override // defpackage.ih8
    public Object a(hkr hkrVar, Object obj) {
        return j(hkrVar, obj);
    }

    @Override // defpackage.b24
    public long b() {
        Long l = (Long) ((CaptureResult) this.d).get(CaptureResult.SENSOR_TIMESTAMP);
        if (l == null) {
            return -1L;
        }
        return l.longValue();
    }

    @Override // defpackage.b24
    public void c(z0b z0bVar) {
        String strValueOf;
        CaptureResult captureResult = (CaptureResult) this.d;
        super.c(z0bVar);
        ArrayList arrayList = z0bVar.a;
        try {
            Integer num = (Integer) captureResult.get(CaptureResult.JPEG_ORIENTATION);
            if (num != null) {
                z0bVar.d(num.intValue());
            }
        } catch (BufferUnderflowException unused) {
            chj.c0("C2CameraCaptureResult", "Failed to get JPEG orientation.");
        }
        Long l = (Long) captureResult.get(CaptureResult.SENSOR_EXPOSURE_TIME);
        if (l != null) {
            z0bVar.c("ExposureTime", String.valueOf(l.longValue() / 1.0E9d), arrayList);
        }
        Float f = (Float) captureResult.get(CaptureResult.LENS_APERTURE);
        if (f != null) {
            z0bVar.c("FNumber", String.valueOf(f.floatValue()), arrayList);
        }
        Integer numValueOf = (Integer) captureResult.get(CaptureResult.SENSOR_SENSITIVITY);
        if (numValueOf != null) {
            Integer num2 = (Integer) captureResult.get(CaptureResult.CONTROL_POST_RAW_SENSITIVITY_BOOST);
            if (num2 != null) {
                numValueOf = Integer.valueOf(numValueOf.intValue() * ((int) (num2.intValue() / 100.0f)));
            }
            int iIntValue = numValueOf.intValue();
            z0bVar.c("SensitivityType", String.valueOf(3), arrayList);
            z0bVar.c("PhotographicSensitivity", String.valueOf(Math.min(65535, iIntValue)), arrayList);
        }
        Float f2 = (Float) captureResult.get(CaptureResult.LENS_FOCAL_LENGTH);
        if (f2 != null) {
            z0bVar.c("FocalLength", ((long) (f2.floatValue() * 1000.0f)) + "/1000", arrayList);
        }
        Integer num3 = (Integer) captureResult.get(CaptureResult.CONTROL_AWB_MODE);
        if (num3 != null) {
            a1b a1bVar = a1b.AUTO;
            if (num3.intValue() == 0) {
                a1bVar = a1b.MANUAL;
            }
            int iOrdinal = a1bVar.ordinal();
            if (iOrdinal != 0) {
                strValueOf = iOrdinal != 1 ? null : String.valueOf(1);
            } else {
                strValueOf = String.valueOf(0);
            }
            z0bVar.c("WhiteBalance", strValueOf, arrayList);
        }
    }

    @Override // defpackage.b24
    public z14 d() {
        Integer num = (Integer) ((CaptureResult) this.d).get(CaptureResult.FLASH_STATE);
        if (num == null) {
            return z14.UNKNOWN;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0 || iIntValue == 1) {
            return z14.NONE;
        }
        if (iIntValue == 2) {
            return z14.READY;
        }
        if (iIntValue == 3 || iIntValue == 4) {
            return z14.FIRED;
        }
        chj.F("C2CameraCaptureResult", "Undefined flash state: " + num);
        return z14.UNKNOWN;
    }

    @Override // defpackage.b24
    public f6y e() {
        return (f6y) this.c;
    }

    @Override // defpackage.ih8
    public Object f(lc20 lc20Var, Object obj) {
        return null;
    }

    @Override // defpackage.ih8
    public Object g(awh awhVar, Object obj) {
        return null;
    }

    @Override // defpackage.ih8
    public Object h(b89 b89Var, Object obj) {
        return null;
    }

    @Override // defpackage.ih8
    public Object i(aal aalVar, Object obj) {
        return null;
    }

    @Override // defpackage.ih8
    public Object j(q4e q4eVar, Object obj) {
        ((Unit) obj).getClass();
        return new w49((cfh) this.c, q4eVar);
    }

    @Override // defpackage.ih8
    public Object k(x9l x9lVar, Object obj) {
        return null;
    }

    @Override // defpackage.b24
    public CaptureResult l() {
        return (CaptureResult) this.d;
    }

    @Override // defpackage.b24
    public w14 m() {
        Integer num = (Integer) ((CaptureResult) this.d).get(CaptureResult.CONTROL_AF_STATE);
        if (num == null) {
            return w14.UNKNOWN;
        }
        switch (num.intValue()) {
            case 0:
                return w14.INACTIVE;
            case 1:
            case 3:
                return w14.SCANNING;
            case 2:
                return w14.PASSIVE_FOCUSED;
            case 4:
                return w14.LOCKED_FOCUSED;
            case 5:
                return w14.LOCKED_NOT_FOCUSED;
            case 6:
                return w14.PASSIVE_NOT_FOCUSED;
            default:
                chj.F("C2CameraCaptureResult", "Undefined af state: " + num);
                return w14.UNKNOWN;
        }
    }

    @Override // defpackage.ih8
    public Object n(oro oroVar, Object obj) {
        return null;
    }

    @Override // defpackage.qc
    public boolean o(rc rcVar, MenuItem menuItem) {
        return ((qc) this.c).o(rcVar, menuItem);
    }

    @Override // defpackage.t5e
    public void onFailure(Throwable th) {
        int i = ((otx) this.c).f;
        if (i == 2 && (th instanceof CancellationException)) {
            chj.D("DualSurfaceProcessorNode", "Downstream VideoCapture failed to provide Surface.");
            return;
        }
        chj.d0("DualSurfaceProcessorNode", "Downstream node failed to provide Surface. Target: " + tsi.G(i), th);
    }

    @Override // defpackage.t5e
    public void onSuccess(Object obj) {
        ttx ttxVar = (ttx) obj;
        ttxVar.getClass();
        ((utx) ((zt9) this.d).c).a(ttxVar);
    }

    @Override // defpackage.ih8
    public Object p(k6 k6Var, Object obj) {
        return null;
    }

    @Override // defpackage.qc
    public void q(rc rcVar) {
        ((qc) this.c).q(rcVar);
        il1 il1Var = (il1) this.d;
        if (il1Var.x != null) {
            il1Var.m.getDecorView().removeCallbacks(il1Var.y);
        }
        if (il1Var.w != null) {
            om20 om20Var = il1Var.z;
            if (om20Var != null) {
                om20Var.b();
            }
            om20 om20VarB = tj20.b(il1Var.w);
            om20VarB.a(0.0f);
            il1Var.z = om20VarB;
            om20VarB.d(new zk1(this, (byte) 2));
        }
        il1Var.o.onSupportActionModeFinished(il1Var.v);
        il1Var.v = null;
        ViewGroup viewGroup = il1Var.B;
        WeakHashMap weakHashMap = tj20.a;
        viewGroup.requestApplyInsets();
        il1Var.I();
    }

    @Override // defpackage.b24
    public y14 r() {
        Integer num = (Integer) ((CaptureResult) this.d).get(CaptureResult.CONTROL_AWB_STATE);
        if (num == null) {
            return y14.UNKNOWN;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            return y14.INACTIVE;
        }
        if (iIntValue == 1) {
            return y14.METERING;
        }
        if (iIntValue == 2) {
            return y14.CONVERGED;
        }
        if (iIntValue == 3) {
            return y14.LOCKED;
        }
        chj.F("C2CameraCaptureResult", "Undefined awb state: " + num);
        return y14.UNKNOWN;
    }

    @Override // defpackage.ih8
    public Object s(rkr rkrVar, Object obj) {
        return j(rkrVar, obj);
    }

    @Override // defpackage.p61
    public void t(Object obj) {
        byte b = this.b;
        short s = 0;
        Object obj2 = this.c;
        switch (b) {
            case 20:
                AllTrailsWearableListenerService allTrailsWearableListenerService = (AllTrailsWearableListenerService) obj;
                p28 p28Var = (p28) obj2;
                allTrailsWearableListenerService.j = new p9b((hz0) p28Var.T2.get(), (a7s) ((dor) this.d).get());
                allTrailsWearableListenerService.k = (qdz) p28Var.R7.get();
                allTrailsWearableListenerService.l = (hm2) p28Var.k3.get();
                allTrailsWearableListenerService.m = (to6) p28Var.L2.get();
                allTrailsWearableListenerService.n = (odz) p28Var.qc.get();
                allTrailsWearableListenerService.o = new nu50(p28Var.c.b, s);
                break;
            case 21:
                LocalFeedSearchFragment localFeedSearchFragment = (LocalFeedSearchFragment) obj;
                qy7 qy7Var = (qy7) this.d;
                localFeedSearchFragment.b = qy7Var.b();
                localFeedSearchFragment.f = qy7Var.c();
                break;
            case 22:
                pl1 pl1VarA = xfg.a(20);
                y08 y08Var = (y08) obj2;
                pl1VarA.g(g5q.class, y08Var.F);
                pl1VarA.g(ihs.class, y08Var.I);
                pl1VarA.g(iet.class, y08Var.J);
                pl1VarA.g(mgt.class, y08Var.K);
                pl1VarA.g(art.class, y08Var.L);
                pl1VarA.g(net.class, y08Var.N);
                pl1VarA.g(xcp.class, y08Var.O);
                pl1VarA.g(b9y.class, y08Var.U);
                pl1VarA.g(gyi.class, y08Var.Y);
                pl1VarA.g(g0k.class, y08Var.i1);
                pl1VarA.g(f7k.class, y08Var.B1);
                pl1VarA.g(zum.class, y08Var.C1);
                pl1VarA.g(lg4.class, y08Var.X1);
                pl1VarA.g(s7f.class, y08Var.a2);
                pl1VarA.g(gxj.class, y08Var.f2);
                pl1VarA.g(aum.class, y08Var.J2);
                pl1VarA.g(blv.class, y08Var.L2);
                pl1VarA.g(vjv.class, y08Var.M2);
                pl1VarA.g(nz5.class, y08Var.N2);
                pl1VarA.g(ivv.class, (yx7) this.d);
                ((SettingsFragment) obj).b = new el20(pl1VarA.d(true));
                break;
            default:
                InviteInformationModalDialog inviteInformationModalDialog = (InviteInformationModalDialog) obj;
                pl1 pl1VarA2 = xfg.a(11);
                z28 z28Var = (z28) this.d;
                pl1VarA2.g(g5q.class, z28Var.C);
                pl1VarA2.g(ihs.class, z28Var.F);
                pl1VarA2.g(iet.class, z28Var.G);
                pl1VarA2.g(mgt.class, z28Var.H);
                pl1VarA2.g(art.class, z28Var.I);
                pl1VarA2.g(net.class, z28Var.K);
                pl1VarA2.g(xcp.class, z28Var.L);
                pl1VarA2.g(b9y.class, z28Var.R);
                pl1VarA2.g(gw4.class, z28Var.T);
                pl1VarA2.g(b020.class, z28Var.Z);
                pl1VarA2.g(bw4.class, z28Var.G1);
                inviteInformationModalDialog.s = new el20(pl1VarA2.d(true));
                inviteInformationModalDialog.t = new xcj((hz0) ((p28) obj2).T2.get(), (byte) 0);
                break;
        }
    }

    @Override // defpackage.ih8
    public Object u(l1i l1iVar, Object obj) {
        return null;
    }

    @Override // defpackage.qc
    public boolean v(rc rcVar, Menu menu) {
        return ((qc) this.c).v(rcVar, menu);
    }

    @Override // defpackage.b24
    public u14 w() {
        Integer num = (Integer) ((CaptureResult) this.d).get(CaptureResult.CONTROL_AE_STATE);
        if (num == null) {
            return u14.UNKNOWN;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            return u14.INACTIVE;
        }
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                return u14.CONVERGED;
            }
            if (iIntValue == 3) {
                return u14.LOCKED;
            }
            if (iIntValue == 4) {
                return u14.FLASH_REQUIRED;
            }
            if (iIntValue != 5) {
                chj.F("C2CameraCaptureResult", "Undefined ae state: " + num);
                return u14.UNKNOWN;
            }
        }
        return u14.SEARCHING;
    }

    @Override // defpackage.qc
    public boolean x(rc rcVar, Menu menu) {
        ViewGroup viewGroup = ((il1) this.d).B;
        WeakHashMap weakHashMap = tj20.a;
        viewGroup.requestApplyInsets();
        return ((qc) this.c).x(rcVar, menu);
    }

    @Override // defpackage.ih8
    public Object y(fkr fkrVar, Object obj) {
        int i;
        cfh cfhVar = (cfh) this.d;
        ((Unit) obj).getClass();
        List listU = fkrVar.U();
        listU.getClass();
        if (listU.isEmpty()) {
            i = (fkrVar.v != null ? 1 : 0) + (fkrVar.w != null ? 1 : 0);
        } else {
            i = -1;
        }
        if (fkrVar.h) {
            if (i == -1) {
                return new e59(cfhVar, fkrVar, beh.k);
            }
            if (i == 0) {
                return new y49(cfhVar, fkrVar, beh.k);
            }
            if (i == 1) {
                return new a59(cfhVar, fkrVar, beh.k);
            }
            if (i == 2) {
                return new c59(cfhVar, fkrVar, beh.k);
            }
        } else {
            if (i == -1) {
                return new y59(cfhVar, fkrVar, beh.k);
            }
            if (i == 0) {
                return new p59(cfhVar, fkrVar, beh.k);
            }
            if (i == 1) {
                return new s59(cfhVar, fkrVar, beh.k);
            }
            if (i == 2) {
                return new v59(cfhVar, fkrVar, beh.k);
            }
        }
        ktg.o(fkrVar, "Unsupported property: ");
        return null;
    }

    public Object z(zm4 zm4Var, Object obj) {
        return j(zm4Var, obj);
    }

    public /* synthetic */ tb60(Object obj, Object obj2, boolean z, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }

    public tb60(uhg uhgVar, i710 i710Var) {
        this.b = (byte) 16;
        uhgVar.getClass();
        i710Var.getClass();
        this.c = uhgVar;
        this.d = i710Var;
    }

    public tb60(ki8 ki8Var, u8h u8hVar) {
        this.b = (byte) 17;
        u8hVar.getClass();
        this.c = ki8Var;
        this.d = u8hVar;
    }

    public tb60(ofy ofyVar, Context context) {
        this.b = (byte) 14;
        ofyVar.getClass();
        this.c = context;
        this.d = ofyVar;
    }

    public tb60(hz0 hz0Var, s9 s9Var) {
        this.b = (byte) 7;
        hz0Var.getClass();
        s9Var.getClass();
        this.c = hz0Var;
        this.d = s9Var;
    }

    public tb60(File file) {
        this.b = (byte) 6;
        this.c = file;
        this.d = new File(file.getPath() + ".bak");
    }

    public /* synthetic */ tb60(Object obj, Object obj2, byte b) {
        this.b = b;
        this.d = obj;
        this.c = obj2;
    }

    public tb60(xqi xqiVar, Resources resources, ivv ivvVar) {
        this.b = (byte) 9;
        xqiVar.getClass();
        resources.getClass();
        ivvVar.getClass();
        this.c = ivvVar;
        this.d = l3j.J(xqiVar, new w1(resources, (byte) 24));
    }

    public tb60(i6d i6dVar, SparseArray sparseArray) {
        this.b = (byte) 3;
        this.c = i6dVar;
        SparseBooleanArray sparseBooleanArray = i6dVar.a;
        SparseArray sparseArray2 = new SparseArray(sparseBooleanArray.size());
        for (int i = 0; i < sparseBooleanArray.size(); i++) {
            ln1.z(i, sparseBooleanArray.size());
            int iKeyAt = sparseBooleanArray.keyAt(i);
            fz0 fz0Var = (fz0) sparseArray.get(iKeyAt);
            fz0Var.getClass();
            sparseArray2.append(iKeyAt, fz0Var);
        }
        this.d = sparseArray2;
    }

    public tb60(Context context) {
        this.b = (byte) 25;
        this.c = context;
        this.d = new hn3(context, (byte) 1);
    }

    public tb60(cpy cpyVar, Function0 function0) {
        this.b = (byte) 27;
        cpyVar.getClass();
        function0.getClass();
        this.c = cpyVar;
        this.d = function0;
    }

    public tb60(cfh cfhVar) {
        this.b = (byte) 18;
        cfhVar.getClass();
        cfhVar.getClass();
        this.c = cfhVar;
        this.d = cfhVar;
    }

    public tb60(i2h i2hVar, s9 s9Var) {
        this.b = (byte) 2;
        i2hVar.getClass();
        s9Var.getClass();
        this.c = i2hVar;
        this.d = s9Var;
    }

    public tb60(int i) {
        this.b = (byte) 10;
        byte[] bArr = new byte[i];
        this.d = bArr;
        Logger logger = os4.b;
        this.c = new ks4(bArr, i);
    }

    public tb60(p28 p28Var, y08 y08Var) {
        this.b = (byte) 22;
        this.c = y08Var;
        this.d = new yx7(p28Var, (byte) 4);
    }

    public tb60(p28 p28Var) {
        this.b = (byte) 20;
        this.c = p28Var;
        this.d = gdw.a(new yx7(p28Var, (byte) 1));
    }
}
