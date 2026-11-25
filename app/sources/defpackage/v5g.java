package defpackage;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Shader;
import android.view.DragEvent;
import androidx.compose.runtime.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.media3.common.ParserException;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import com.google.android.gms.tasks.Task;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.math.RoundingMode;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Objects;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.c;
import kotlinx.serialization.MissingFieldException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class v5g implements dcv {
    public static final gh5 b = new gh5(false, -1478146043, new if4(3));
    public static final gh5 c = new gh5(false, -1846861832, new qh5(17));
    public static final gh5 d = new gh5(false, -2027347524, new qh5(18));
    public static final gh5 e = new gh5(false, -824942903, new zh5(27));
    public static final gh5 f = new gh5(false, 611105328, new li5(4));
    public static final gh5 g = new gh5(false, 1305834754, new li5(5));
    public static final int[] h = {1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};
    public static final int[] i = {-1, 8000, 16000, 32000, -1, -1, 11025, 22050, 44100, -1, -1, 12000, 24000, 48000, -1, -1};
    public static final int[] j = {64, SyslogConstants.LOG_ALERT, 128, 192, 224, 256, 384, 448, 512, 640, 768, 896, 1024, 1152, 1280, 1536, 1920, 2048, 2304, 2560, 2688, 2816, 2823, 2944, 3072, 3840, 4096, 6144, 7680};
    public static final int[] k = {8000, 16000, 32000, 64000, 128000, 22050, 44100, 88200, 176400, 352800, 12000, 24000, 48000, 96000, 192000, 384000};
    public static final int[] l = {5, 8, 10, 12};
    public static final int[] m = {6, 9, 12, 15};
    public static final int[] n = {2, 4, 6, 8};
    public static final int[] o = {9, 11, 13, 16};
    public static final int[] p = {5, 8, 10, 12};
    public static final long[] q = new long[0];
    public static volatile dbu r = new dbu(22);

    public static final void A(Function0 function0, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1009560370);
        int i3 = i2 | (wceVar.j(function0) ? 4 : 2);
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            float f2 = y29.G;
            o7l o7lVarH0 = ut3.H0(o7lVarE, 0.0f, f2, 1);
            x05 x05VarA = v05.a(al6.f, jy9.p, wceVar, 54);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarH0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            vlf vlfVar = vlf.u;
            vlfVar.t(new bpy(R.string.custom_route_waypoints_page_something_went_wrong), riy.Size300, null, false, null, null, null, null, null, null, 0, 0, null, 0, wceVar, 48, 0, 32764);
            vlfVar.t(jwo.g(l7lVar, y29.C, wceVar, R.string.custom_route_waypoints_page_try_again_later), tiy.Size200, null, false, null, null, null, null, null, null, 0, 0, null, 0, wceVar, 48, 0, 32764);
            e78.d(wceVar, phw.g(l7lVar, f2));
            jy9.r.y(new bpy(R.string.retry), new bpy(R.string.retry), function0, null, null, false, false, null, null, 0, 0, wceVar, (i3 << 6) & 896, 4088);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zw(function0, i2, (byte) 8);
        }
    }

    public static final void B(List list, e0t e0tVar, Function1 function1) {
        qao qaoVar = qao.b;
        list.getClass();
        e0tVar.getClass();
        Iterator it = list.iterator();
        boolean z = true;
        while (it.hasNext()) {
            boolean z2 = false;
            try {
                qao qaoVar2 = (qao) function1.invoke(it.next());
                if (z && Intrinsics.f(qaoVar2, qaoVar)) {
                    z2 = true;
                }
            } catch (Throwable unused) {
                t0v.WARNING.getClass();
            }
            z = z2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0037  */
    /* JADX WARN: Code duplicated, block: B:36:0x009c  */
    /* JADX WARN: Code duplicated, block: B:57:0x0149  */
    /* JADX WARN: Code duplicated, block: B:59:0x0153  */
    /* JADX WARN: Code duplicated, block: B:60:0x0159  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final yw3 C(i59 i59Var, boolean z) {
        ich ichVar;
        Method method;
        yw3 lx3Var;
        fdh fdhVar;
        yw3 nx3Var;
        Field fieldW;
        ckl cklVar;
        x9l x9lVar;
        if (cfh.b.f(i59Var.K().k)) {
            return bsy.a;
        }
        jn4 jn4Var = peu.a;
        hvo hvoVarB = peu.b(i59Var.K().I());
        int i2 = 6;
        byte b2 = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Class clsQ = null;
        if (hvoVarB instanceof zch) {
            zch zchVar = (zch) hvoVarB;
            dkl dklVar = zchVar.o;
            hdh hdhVar = zchVar.n;
            if (z) {
                if (hdhVar.i()) {
                    fdhVar = hdhVar.f;
                } else {
                    fdhVar = null;
                }
            } else if ((hdhVar.c & 8) == 8) {
                fdhVar = hdhVar.g;
            } else {
                fdhVar = null;
            }
            Method methodM = fdhVar != null ? i59Var.K().i.M(dklVar.getString(fdhVar.d), dklVar.getString(fdhVar.e)) : null;
            if (methodM == null) {
                ekr ekrVarI = i59Var.K().I();
                int i3 = lmg.a;
                ekrVarI.getClass();
                if (ekrVarI.E() == null && ekrVarI.U().isEmpty()) {
                    eh8 eh8VarH = ekrVarI.h();
                    x9l x9lVar2 = eh8VarH instanceof x9l ? (x9l) eh8VarH : null;
                    if (x9lVar2 != null) {
                        int i4 = y69.a;
                        zb20 zb20VarK0 = x9lVar2.k0();
                        kmg kmgVar = zb20VarK0 instanceof kmg ? (kmg) zb20VarK0 : null;
                        if (kmgVar != null) {
                            cklVar = kmgVar.a;
                        } else {
                            cklVar = null;
                        }
                    } else {
                        cklVar = null;
                    }
                    if (Intrinsics.f(cklVar, ekrVarI.getName()) && Intrinsics.f(i59Var.K().I().getVisibility(), a79.d)) {
                        eh8 eh8VarH2 = i59Var.K().I().h();
                        if ((eh8VarH2 instanceof x9l) && lmg.a(eh8VarH2) && (clsQ = xa20.q((x9lVar = (x9l) eh8VarH2))) == null) {
                            StringBuilder sb = new StringBuilder("Class object for the class ");
                            sb.append(x9lVar.getName());
                            jn4 jn4VarF = y69.f((do4) eh8VarH2);
                            sb.append(" cannot be found (classId=");
                            sb.append(jn4VarF);
                            sb.append(CoreConstants.RIGHT_PARENTHESIS_CHAR);
                            throw new zo6(sb.toString());
                        }
                        if (clsQ == null) {
                            throw new zo6("Underlying property of inline class " + i59Var.K() + " should have a field");
                        }
                        Method methodV = iyi.v(clsQ, i59Var.K());
                        lx3Var = fos.H(i59Var) ? new fyg(methodV, fos.y(i59Var.K())) : new gyg(methodV);
                    } else {
                        fieldW = i59Var.K().w();
                        if (fieldW != null) {
                            ktg.i(i59Var.K(), "No accessors or field is found for property ");
                            return null;
                        }
                        lx3Var = D(i59Var, z, fieldW);
                    }
                } else {
                    fieldW = i59Var.K().w();
                    if (fieldW != null) {
                        ktg.i(i59Var.K(), "No accessors or field is found for property ");
                        return null;
                    }
                    lx3Var = D(i59Var, z, fieldW);
                }
            } else {
                if (!Modifier.isStatic(methodM.getModifiers())) {
                    nx3Var = fos.H(i59Var) ? new lx3(methodM, fos.y(i59Var.K())) : new ox3(b2, i2, methodM, objArr4 == true ? 1 : 0);
                } else if (i59Var.K().I().getAnnotations().u0(xa20.a)) {
                    nx3Var = fos.H(i59Var) ? new mx3(methodM, false, 4) : new ox3((byte) 1, 4, methodM, 1 == true ? 1 : 0);
                } else {
                    nx3Var = fos.H(i59Var) ? new nx3(methodM, false, fos.y(i59Var.K())) : new ox3((byte) 2, i2, methodM, objArr3 == true ? 1 : 0);
                }
                lx3Var = nx3Var;
            }
        } else if (hvoVarB instanceof xch) {
            lx3Var = D(i59Var, z, ((xch) hvoVarB).l);
        } else {
            if (!(hvoVarB instanceof ych)) {
                if (!(hvoVarB instanceof adh)) {
                    k530.a();
                    return null;
                }
                if (z) {
                    ichVar = ((adh) hvoVarB).l;
                } else {
                    ichVar = ((adh) hvoVarB).m;
                    if (ichVar == null) {
                        ktg.i(i59Var.K(), "No setter found for property ");
                        return null;
                    }
                }
                cfh cfhVar = i59Var.K().i;
                kch kchVar = ichVar.r;
                Method methodM2 = cfhVar.M(kchVar.w, kchVar.x);
                if (methodM2 != null) {
                    Modifier.isStatic(methodM2.getModifiers());
                    return fos.H(i59Var) ? new lx3(methodM2, fos.y(i59Var.K())) : new ox3(objArr2 == true ? 1 : 0, i2, methodM2, objArr == true ? 1 : 0);
                }
                ktg.i(i59Var.K(), "No accessor found for property ");
                return null;
            }
            if (z) {
                method = ((ych) hvoVarB).l;
            } else {
                ych ychVar = (ych) hvoVarB;
                method = ychVar.m;
                if (method == null) {
                    ktg.i(ychVar.l, "No source found for setter of Java method property: ");
                    return null;
                }
            }
            lx3Var = fos.H(i59Var) ? new lx3(method, fos.y(i59Var.K())) : new ox3(method);
        }
        return iyi.q(lx3Var, i59Var, y9a.b, false);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0039  */
    /* JADX WARN: Code duplicated, block: B:29:0x0081  */
    /* JADX WARN: Code duplicated, block: B:31:0x0096  */
    /* JADX WARN: Code duplicated, block: B:33:0x0099  */
    /* JADX WARN: Code duplicated, block: B:35:0x009f  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:43:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ce  */
    public static final px3 D(i59 i59Var, boolean z, Field field) {
        boolean z2;
        boolean z3;
        char c2;
        char c3;
        char c4;
        ekr ekrVarI = i59Var.K().I();
        eh8 eh8VarH = ekrVarI.h();
        eh8VarH.getClass();
        if (w69.l(eh8VarH)) {
            eh8 eh8VarH2 = eh8VarH.h();
            if ((w69.m(eh8VarH2, ln4.INTERFACE) || w69.m(eh8VarH2, ln4.ANNOTATION_CLASS)) && (!(ekrVarI instanceof z79) || !odh.d(((z79) ekrVarI).C))) {
                if (Modifier.isStatic(field.getModifiers())) {
                    z2 = false;
                    if (i59Var.K().I().getAnnotations().u0(xa20.a)) {
                        byte b2 = 2;
                        if (z) {
                        }
                    }
                    z3 = true;
                    c4 = 1;
                    c3 = 1;
                    c2 = 1;
                    if (z) {
                        if (fos.H(i59Var)) {
                        }
                    }
                    if (fos.H(i59Var)) {
                    }
                }
            }
        } else if (Modifier.isStatic(field.getModifiers())) {
            z2 = false;
            if (i59Var.K().I().getAnnotations().u0(xa20.a)) {
                byte b3 = 2;
                return z ? new fx3(field, z2, b3) : new jx3(field, E(i59Var), z2, b3);
            }
            z3 = true;
            c4 = 1;
            c3 = 1;
            c2 = 1;
            if (z) {
                return fos.H(i59Var) ? new ex3(field, false) : new fx3(field, z3, c2 == true ? 1 : 0);
            }
            return fos.H(i59Var) ? new ix3(field, E(i59Var), false) : new jx3(field, E(i59Var), c3 == true ? 1 : 0, c4 == true ? 1 : 0);
        }
        if (z) {
            return fos.H(i59Var) ? new dx3(field, fos.y(i59Var.K())) : new fx3(field);
        }
        return fos.H(i59Var) ? new hx3(field, E(i59Var), fos.y(i59Var.K())) : new jx3(field, E(i59Var));
    }

    public static final boolean E(i59 i59Var) {
        return !t410.e(i59Var.K().I().getType());
    }

    public static final e9c F(u8h u8hVar, usk uskVar) {
        return new e9c(uskVar, new hni(u8hVar, (byte) 1));
    }

    public static final void G(tel telVar, k74 k74Var, yl3 yl3Var, float f2, fwv fwvVar, ujy ujyVar, vbh vbhVar) {
        k74Var.q();
        ArrayList arrayList = telVar.h;
        if (arrayList.size() <= 1 || (yl3Var instanceof wrw)) {
            H(telVar, k74Var, yl3Var, f2, fwvVar, ujyVar, vbhVar);
        } else {
            if (!(yl3Var instanceof dwv)) {
                k530.a();
                return;
            }
            int size = arrayList.size();
            float fMax = 0.0f;
            float fB = 0.0f;
            for (int i2 = 0; i2 < size; i2++) {
                j2p j2pVar = (j2p) arrayList.get(i2);
                fB += j2pVar.a.b();
                fMax = Math.max(fMax, j2pVar.a.d());
            }
            Shader shaderB = ((dwv) yl3Var).b((((long) Float.floatToRawIntBits(fMax)) << 32) | (((long) Float.floatToRawIntBits(fB)) & 4294967295L));
            Matrix matrix = new Matrix();
            shaderB.getLocalMatrix(matrix);
            int size2 = arrayList.size();
            for (int i3 = 0; i3 < size2; i3++) {
                q71 q71Var = ((j2p) arrayList.get(i3)).a;
                q71Var.g(k74Var, new zl3(shaderB), f2, fwvVar, ujyVar, vbhVar);
                k74Var.g(0.0f, q71Var.b());
                matrix.setTranslate(0.0f, -q71Var.b());
                shaderB.setLocalMatrix(matrix);
            }
        }
        k74Var.i();
    }

    public static final void H(tel telVar, k74 k74Var, yl3 yl3Var, float f2, fwv fwvVar, ujy ujyVar, vbh vbhVar) {
        ArrayList arrayList = telVar.h;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            j2p j2pVar = (j2p) arrayList.get(i2);
            j2pVar.a.g(k74Var, yl3Var, f2, fwvVar, ujyVar, vbhVar);
            k74Var.g(0.0f, j2pVar.a.b());
        }
    }

    public static final void I(ofu ofuVar) {
        ofuVar.getClass();
        vei veiVarB = a.b();
        ufu ufuVarI1 = ofuVar.i1("SELECT name FROM sqlite_master WHERE type = 'trigger'");
        while (ufuVarI1.g1()) {
            try {
                veiVarB.add(ufuVarI1.Q0(0));
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    sm30.p(ufuVarI1, th);
                    throw th2;
                }
            }
        }
        Unit unit = Unit.a;
        sm30.p(ufuVarI1, null);
        ListIterator listIterator = a.a(veiVarB).listIterator(0);
        while (true) {
            uei ueiVar = (uei) listIterator;
            if (!ueiVar.hasNext()) {
                return;
            }
            String str = (String) ueiVar.next();
            if (c.t(str, "room_fts_content_sync_", false)) {
                p2j.K(ofuVar, "DROP TRIGGER IF EXISTS ".concat(str));
            }
        }
    }

    public static final boolean J(double d2, double d3) {
        return Double.compare(d2, d3) == 0;
    }

    public static String K(String str, long j2, leg legVar) {
        String str2 = new oeg(str, d6e.j(j2, "maps/", "/photos/0"), legVar, null, null, false, null, false, false, null, null, null, null, null, null, 65528).p;
        str2.getClass();
        return str2;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0060  */
    /* JADX WARN: Code duplicated, block: B:17:? A[RETURN, SYNTHETIC] */
    public static int L(byte[] bArr) {
        int i2;
        byte b2;
        int i3;
        int i4;
        byte b3;
        boolean z = false;
        byte b4 = bArr[0];
        if (b4 != -2) {
            if (b4 == -1) {
                i4 = ((bArr[7] & 3) << 12) | ((bArr[6] & 255) << 4);
                b3 = bArr[9];
            } else if (b4 != 31) {
                i2 = ((bArr[5] & 3) << 12) | ((bArr[6] & 255) << 4);
                b2 = bArr[7];
            } else {
                i4 = ((bArr[6] & 3) << 12) | ((bArr[7] & 255) << 4);
                b3 = bArr[8];
            }
            i3 = (((b3 & 60) >> 2) | i4) + 1;
            z = true;
            if (z) {
                return (i3 * 16) / 14;
            }
            return i3;
        }
        i2 = ((bArr[4] & 3) << 12) | ((bArr[7] & 255) << 4);
        b2 = bArr[6];
        i3 = (((b2 & 240) >> 4) | i2) + 1;
        if (z) {
            return (i3 * 16) / 14;
        }
        return i3;
    }

    public static final String M(Task task) {
        StringBuilder sb;
        String message;
        if (task.isCanceled()) {
            sb = new StringBuilder("cancelled: ");
        } else {
            Exception exception = task.getException();
            if (exception != null && (message = exception.getMessage()) != null) {
                return message;
            }
            sb = new StringBuilder("unknown failure: ");
        }
        sb.append(task);
        return sb.toString();
    }

    public static int N(int i2) {
        if (i2 == 2147385345 || i2 == -25230976 || i2 == 536864768 || i2 == -14745368) {
            return 1;
        }
        if (i2 == 1683496997 || i2 == 622876772) {
            return 2;
        }
        if (i2 == 1078008818 || i2 == -233094848) {
            return 3;
        }
        return (i2 == 1908687592 || i2 == -398277519) ? 4 : 0;
    }

    public static xb4 O(byte[] bArr) {
        byte[] bArr2;
        byte b2 = bArr[0];
        if (b2 == 127 || b2 == 100 || b2 == 64 || b2 == 113) {
            return new xb4(bArr, bArr.length, (byte) 1);
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        byte b3 = bArrCopyOf[0];
        if (b3 == -2 || b3 == -1 || b3 == 37 || b3 == -14 || b3 == -24) {
            for (int i2 = 0; i2 < bArrCopyOf.length - 1; i2 += 2) {
                byte b4 = bArrCopyOf[i2];
                int i3 = i2 + 1;
                bArrCopyOf[i2] = bArrCopyOf[i3];
                bArrCopyOf[i3] = b4;
            }
        }
        xb4 xb4Var = new xb4(bArrCopyOf, bArrCopyOf.length, (byte) 1);
        if (bArrCopyOf[0] == 31) {
            xb4 xb4Var2 = new xb4(bArrCopyOf, bArrCopyOf.length, (byte) 1);
            while (xb4Var2.b() >= 16) {
                xb4Var2.o(2);
                int iG = xb4Var2.g(14) & 16383;
                int iMin = Math.min(8 - xb4Var.d, 14);
                int i4 = xb4Var.d;
                int i5 = (8 - i4) - iMin;
                byte[] bArr3 = xb4Var.b;
                int i6 = xb4Var.c;
                byte b5 = (byte) (((65280 >> i4) | ((1 << i5) - 1)) & bArr3[i6]);
                bArr3[i6] = b5;
                int i7 = 14 - iMin;
                bArr3[i6] = (byte) (b5 | ((iG >>> i7) << i5));
                int i8 = i6 + 1;
                while (true) {
                    bArr2 = xb4Var.b;
                    if (i7 > 8) {
                        bArr2[i8] = (byte) (iG >>> (i7 - 8));
                        i7 -= 8;
                        i8++;
                    }
                }
                int i9 = 8 - i7;
                byte b6 = (byte) (bArr2[i8] & ((1 << i9) - 1));
                bArr2[i8] = b6;
                bArr2[i8] = (byte) (((iG & ((1 << i7) - 1)) << i9) | b6);
                xb4Var.o(14);
                xb4Var.a();
            }
        }
        xb4Var.k(bArrCopyOf.length, bArrCopyOf);
        return xb4Var;
    }

    public static final long P(mpd mpdVar) {
        DragEvent dragEvent = (DragEvent) mpdVar.c;
        float x = dragEvent.getX();
        float y = dragEvent.getY();
        return (((long) Float.floatToRawIntBits(x)) << 32) | (((long) Float.floatToRawIntBits(y)) & 4294967295L);
    }

    public static int Q(int i2) {
        int i3 = (i2 & 1) != 0 ? 1 : 0;
        if ((i2 & 2) != 0) {
            i3 += 2;
        }
        if ((i2 & 4) != 0) {
            i3 += 2;
        }
        if ((i2 & 8) != 0) {
            i3++;
        }
        if ((i2 & 16) != 0) {
            i3++;
        }
        if ((i2 & 32) != 0) {
            i3 += 2;
        }
        if ((i2 & 64) != 0) {
            i3 += 2;
        }
        if ((i2 & 128) != 0) {
            i3++;
        }
        if ((i2 & 256) != 0) {
            i3++;
        }
        if ((i2 & 512) != 0) {
            i3 += 2;
        }
        if ((i2 & 1024) != 0) {
            i3 += 2;
        }
        if ((i2 & 2048) != 0) {
            i3 += 2;
        }
        if ((i2 & 4096) != 0) {
            i3++;
        }
        if ((i2 & 8192) != 0) {
            i3 += 2;
        }
        if ((i2 & 16384) != 0) {
            i3++;
        }
        return (i2 & 32768) != 0 ? i3 + 2 : i3;
    }

    public static boolean R(vz3 vz3Var, cut cutVar, t2j t2jVar) {
        w210 w210Var = w210.e;
        vz3Var.getClass();
        cutVar.getClass();
        n410 n410Var = (n410) vz3Var.d;
        if ((n410Var.o(cutVar) && !n410Var.C0(cutVar)) || n410Var.z(cutVar)) {
            return true;
        }
        vz3Var.h();
        ArrayDeque arrayDeque = (ArrayDeque) vz3Var.g;
        arrayDeque.getClass();
        cnw cnwVar = (cnw) vz3Var.h;
        cnwVar.getClass();
        arrayDeque.push(cutVar);
        while (!arrayDeque.isEmpty()) {
            cut cutVar2 = (cut) arrayDeque.pop();
            cutVar2.getClass();
            if (cnwVar.add(cutVar2)) {
                t2j t2jVar2 = n410Var.C0(cutVar2) ? w210Var : t2jVar;
                if (t2jVar2.equals(w210Var)) {
                    t2jVar2 = null;
                }
                if (t2jVar2 == null) {
                    continue;
                } else {
                    Iterator it = n410Var.f0(n410Var.h0(cutVar2)).iterator();
                    while (it.hasNext()) {
                        cut cutVarG0 = t2jVar2.g0(vz3Var, (zmh) it.next());
                        if ((n410Var.o(cutVarG0) && !n410Var.C0(cutVarG0)) || n410Var.z(cutVarG0)) {
                            vz3Var.f();
                            return true;
                        }
                        arrayDeque.add(cutVarG0);
                    }
                }
            }
        }
        vz3Var.f();
        return false;
    }

    public static int S(double d2) {
        return Double.hashCode(d2);
    }

    public static boolean T(vz3 vz3Var, cut cutVar, z210 z210Var) {
        n410 n410Var = (n410) vz3Var.d;
        if (n410Var.n(cutVar)) {
            return true;
        }
        if (n410Var.C0(cutVar)) {
            return false;
        }
        if (vz3Var.c) {
            n410Var.C(cutVar);
        }
        return n410Var.r0(n410Var.h0(cutVar), z210Var);
    }

    public static boolean U(String str) {
        return Objects.equals(str, "audio/vnd.dts") || Objects.equals(str, "audio/vnd.dts.hd");
    }

    public static final MissingFieldException V(MissingFieldException missingFieldException, String str) {
        return new MissingFieldException(str, missingFieldException.c, missingFieldException, missingFieldException.b);
    }

    /* JADX WARN: Code duplicated, block: B:104:0x021d  */
    /* JADX WARN: Code duplicated, block: B:106:0x0221 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:107:0x0223  */
    /* JADX WARN: Code duplicated, block: B:108:0x0225  */
    /* JADX WARN: Code duplicated, block: B:110:0x0239  */
    /* JADX WARN: Code duplicated, block: B:114:0x0246  */
    /* JADX WARN: Code duplicated, block: B:116:0x024d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:117:0x024f  */
    /* JADX WARN: Code duplicated, block: B:119:0x0252  */
    /* JADX WARN: Code duplicated, block: B:121:0x0255  */
    /* JADX WARN: Code duplicated, block: B:122:0x0259  */
    /* JADX WARN: Code duplicated, block: B:124:0x026d  */
    /* JADX WARN: Code duplicated, block: B:125:0x0271  */
    /* JADX WARN: Code duplicated, block: B:128:0x0282  */
    /* JADX WARN: Code duplicated, block: B:31:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:42:0x00e7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:52:0x010f  */
    /* JADX WARN: Code duplicated, block: B:55:0x011e A[LOOP:2: B:54:0x011c->B:55:0x011e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:58:0x012b  */
    /* JADX WARN: Code duplicated, block: B:60:0x013d A[LOOP:4: B:59:0x013b->B:60:0x013d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:63:0x015c  */
    /* JADX WARN: Code duplicated, block: B:66:0x0172  */
    /* JADX WARN: Code duplicated, block: B:69:0x017b  */
    /* JADX WARN: Code duplicated, block: B:78:0x019e  */
    /* JADX WARN: Code duplicated, block: B:79:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:82:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:84:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:85:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:89:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:90:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:92:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:95:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:97:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:99:0x01ee A[LOOP:8: B:98:0x01ec->B:99:0x01ee, LOOP_END] */
    /* JADX WARN: Instruction removed from duplicated block: B:108:0x0225, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:122:0x0259, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v4 */
    /* JADX WARN: Type inference failed for: r19v5 */
    /* JADX WARN: Type inference failed for: r19v7 */
    /* JADX WARN: Type inference failed for: r19v8 */
    public static pu9 X(byte[] bArr) throws ParserException {
        int i2;
        int i3;
        int i4;
        boolean zF;
        int iG;
        int iG2;
        int[] iArr;
        int i5;
        int iG3;
        String str;
        long jX;
        int i6;
        int i7;
        int i8;
        int i9;
        ?? r19;
        ?? r11;
        boolean zF2;
        int iG4;
        String str2;
        boolean zF3;
        int length;
        int i10;
        int i11;
        int[] iArr2;
        int i12;
        int length2;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        ?? F;
        ?? F2;
        int iG5;
        int iG6;
        int[] iArr3;
        int i20;
        int i21;
        int iQ;
        int iG7;
        int i22;
        xb4 xb4VarO = O(bArr);
        xb4VarO.o(40);
        int iG8 = xb4VarO.g(2);
        if (xb4VarO.f()) {
            i2 = 20;
            i3 = 12;
        } else {
            i2 = 16;
            i3 = 8;
        }
        xb4VarO.o(i3);
        int i23 = 1;
        int iG9 = xb4VarO.g(i2) + 1;
        boolean zF4 = xb4VarO.f();
        if (zF4) {
            iG2 = xb4VarO.g(2);
            iG = (xb4VarO.g(3) + 1) * 512;
            if (xb4VarO.f()) {
                xb4VarO.o(36);
            }
            int iG10 = xb4VarO.g(3) + 1;
            int iG11 = xb4VarO.g(3) + 1;
            if (iG10 != 1 || iG11 != 1) {
                throw ParserException.d("Multiple audio presentations or assets not supported");
            }
            int i24 = iG8 + 1;
            int iG12 = xb4VarO.g(i24);
            for (int i25 = 0; i25 < i24; i25++) {
                if (((iG12 >> i25) & 1) == 1) {
                    xb4VarO.o(8);
                }
            }
            i4 = 0;
            zF = xb4VarO.f();
            if (zF) {
                xb4VarO.o(2);
                int iG13 = (xb4VarO.g(2) + 1) << 2;
                int iG14 = xb4VarO.g(2) + 1;
                iArr = new int[iG14];
                for (int i26 = 0; i26 < iG14; i26++) {
                    iArr[i26] = Q(xb4VarO.g(iG13));
                }
            }
            xb4VarO.o(i2);
            xb4VarO.o(12);
            if (zF4) {
                if (xb4VarO.f()) {
                    xb4VarO.o(4);
                }
                if (xb4VarO.f()) {
                    xb4VarO.o(24);
                }
                if (xb4VarO.f()) {
                    xb4VarO.p(xb4VarO.g(10) + 1);
                }
                i7 = 5;
                xb4VarO.o(5);
                i5 = k[xb4VarO.g(4)];
                iG3 = xb4VarO.g(8) + 1;
                i8 = 6;
                if (xb4VarO.f()) {
                    if (iG3 > 2) {
                        F = xb4VarO.f();
                    } else {
                        F = i4;
                    }
                    if (iG3 > 6) {
                        F2 = xb4VarO.f();
                    } else {
                        F2 = i4;
                    }
                    if (xb4VarO.f()) {
                        iG5 = (xb4VarO.g(2) + 1) << 2;
                        xb4VarO.o(iG5);
                    } else {
                        iG5 = i4;
                    }
                    iG6 = xb4VarO.g(3);
                    iArr3 = new int[iG6];
                    for (i20 = i4; i20 < iG6; i20++) {
                        iArr3[i20] = xb4VarO.g(iG5);
                    }
                    i21 = i4;
                    while (i21 < iG6) {
                        iQ = Q(iArr3[i21]);
                        int i27 = i7;
                        iG7 = xb4VarO.g(i7) + 1;
                        i22 = i4;
                        while (i22 < iQ) {
                            xb4VarO.o(Integer.bitCount(xb4VarO.g(iG7)) * 5);
                            i22++;
                            iArr3 = iArr3;
                        }
                        i21++;
                        i7 = i27;
                    }
                    i9 = i7;
                    r11 = F;
                    r19 = F2;
                } else {
                    i9 = 5;
                    i23 = 1;
                    xb4VarO.o(3);
                    int i28 = i4;
                    r19 = i28 == true ? 1 : 0;
                    r11 = i28;
                }
                zF2 = xb4VarO.f();
                if (zF2) {
                    xb4VarO.o(8);
                }
                if (xb4VarO.f()) {
                    xb4VarO.o(i9);
                }
                if (zF2 && r11 != 0) {
                    xb4VarO.o(8);
                }
                if (zF && xb4VarO.f()) {
                    iArr.getClass();
                    xb4VarO.o(7);
                    if (xb4VarO.g(2) < 3) {
                        xb4VarO.o(3);
                    } else {
                        xb4VarO.o(8);
                    }
                    zF3 = xb4VarO.f();
                    length = iArr.length;
                    i10 = i4;
                    while (i10 < length) {
                        i18 = iArr[i10];
                        if (zF3) {
                            xb4VarO.o(i18 * 6);
                            i19 = i8;
                        } else {
                            i19 = i8;
                            xb4VarO.o(i19);
                        }
                        i10++;
                        i8 = i19;
                    }
                    i11 = i8;
                    iArr2 = new int[3];
                    iArr2[i4] = iG3;
                    if (r19 != 0) {
                        iArr2[i23] = i11;
                        i12 = 2;
                    } else {
                        i12 = i23;
                    }
                    if (r11 != 0) {
                        iArr2[i12] = 2;
                        i12++;
                    }
                    length2 = iArr.length;
                    for (i13 = i4; i13 < length2; i13++) {
                        i14 = iArr[i13];
                        for (i15 = i4; i15 < i12; i15++) {
                            i16 = iArr2[i15];
                            i17 = i4;
                            while (i17 < i16) {
                                xb4VarO.o(Integer.bitCount(xb4VarO.g(i14)) * 6);
                                i17++;
                                iArr2 = iArr2;
                            }
                        }
                    }
                }
                iG4 = xb4VarO.g(2);
                str2 = "audio/vnd.dts.hd";
                if (iG4 != 0) {
                    if (iG4 != i23) {
                        if (iG4 != 2) {
                            throw ParserException.a("Unsupported coding mode in DTS HD header: " + iG4, null);
                        }
                        str2 = "audio/vnd.dts.hd;profile=lbr";
                    }
                } else if ((xb4VarO.g(12) & 256) != 0) {
                    str2 = "audio/vnd.dts.hd;profile=lbr";
                }
                str = str2;
            } else {
                i5 = -2147483647;
                iG3 = -1;
                str = null;
            }
            if (zF4) {
                if (iG2 != 0) {
                    i6 = 32000;
                } else if (iG2 != 1) {
                    i6 = 44100;
                } else {
                    if (iG2 == 2) {
                        throw ParserException.a("Unsupported reference clock code in DTS HD header: " + iG2, null);
                    }
                    i6 = 48000;
                }
                long j2 = i6;
                String str3 = va20.a;
                jX = va20.X(iG, 1000000L, j2, RoundingMode.DOWN);
            } else {
                jX = -9223372036854775807L;
            }
            return new pu9(jX, str, iG3, i5, iG9);
        }
        i4 = 0;
        zF = false;
        iG = 0;
        iG2 = -1;
        iArr = null;
        xb4VarO.o(i2);
        xb4VarO.o(12);
        if (zF4) {
            if (xb4VarO.f()) {
                xb4VarO.o(4);
            }
            if (xb4VarO.f()) {
                xb4VarO.o(24);
            }
            if (xb4VarO.f()) {
                xb4VarO.p(xb4VarO.g(10) + 1);
            }
            i7 = 5;
            xb4VarO.o(5);
            i5 = k[xb4VarO.g(4)];
            iG3 = xb4VarO.g(8) + 1;
            i8 = 6;
            if (xb4VarO.f()) {
                if (iG3 > 2) {
                    F = xb4VarO.f();
                } else {
                    F = i4;
                }
                if (iG3 > 6) {
                    F2 = xb4VarO.f();
                } else {
                    F2 = i4;
                }
                if (xb4VarO.f()) {
                    iG5 = (xb4VarO.g(2) + 1) << 2;
                    xb4VarO.o(iG5);
                } else {
                    iG5 = i4;
                }
                iG6 = xb4VarO.g(3);
                iArr3 = new int[iG6];
                while (i20 < iG6) {
                    iArr3[i20] = xb4VarO.g(iG5);
                }
                i21 = i4;
                while (i21 < iG6) {
                    iQ = Q(iArr3[i21]);
                    int i29 = i7;
                    iG7 = xb4VarO.g(i7) + 1;
                    i22 = i4;
                    while (i22 < iQ) {
                        xb4VarO.o(Integer.bitCount(xb4VarO.g(iG7)) * 5);
                        i22++;
                        iArr3 = iArr3;
                    }
                    i21++;
                    i7 = i29;
                }
                i9 = i7;
                r11 = F;
                r19 = F2;
            } else {
                i9 = 5;
                i23 = 1;
                xb4VarO.o(3);
                int i210 = i4;
                r19 = i210 == true ? 1 : 0;
                r11 = i210;
            }
            zF2 = xb4VarO.f();
            if (zF2) {
                xb4VarO.o(8);
            }
            if (xb4VarO.f()) {
                xb4VarO.o(i9);
            }
            if (zF2) {
                xb4VarO.o(8);
            }
            if (zF) {
                iArr.getClass();
                xb4VarO.o(7);
                if (xb4VarO.g(2) < 3) {
                    xb4VarO.o(3);
                } else {
                    xb4VarO.o(8);
                }
                zF3 = xb4VarO.f();
                length = iArr.length;
                i10 = i4;
                while (i10 < length) {
                    i18 = iArr[i10];
                    if (zF3) {
                        xb4VarO.o(i18 * 6);
                        i19 = i8;
                    } else {
                        i19 = i8;
                        xb4VarO.o(i19);
                    }
                    i10++;
                    i8 = i19;
                }
                i11 = i8;
                iArr2 = new int[3];
                iArr2[i4] = iG3;
                if (r19 != 0) {
                    iArr2[i23] = i11;
                    i12 = 2;
                } else {
                    i12 = i23;
                }
                if (r11 != 0) {
                    iArr2[i12] = 2;
                    i12++;
                }
                length2 = iArr.length;
                while (i13 < length2) {
                    i14 = iArr[i13];
                    while (i15 < i12) {
                        i16 = iArr2[i15];
                        i17 = i4;
                        while (i17 < i16) {
                            xb4VarO.o(Integer.bitCount(xb4VarO.g(i14)) * 6);
                            i17++;
                            iArr2 = iArr2;
                        }
                    }
                }
            }
            iG4 = xb4VarO.g(2);
            str2 = "audio/vnd.dts.hd";
            if (iG4 != 0) {
                if (iG4 != i23) {
                    if (iG4 != 2) {
                        throw ParserException.a("Unsupported coding mode in DTS HD header: " + iG4, null);
                    }
                    str2 = "audio/vnd.dts.hd;profile=lbr";
                }
            } else if ((xb4VarO.g(12) & 256) != 0) {
                str2 = "audio/vnd.dts.hd;profile=lbr";
            }
            str = str2;
        } else {
            i5 = -2147483647;
            iG3 = -1;
            str = null;
        }
        if (zF4) {
            if (iG2 != 0) {
                i6 = 32000;
            } else if (iG2 != 1) {
                i6 = 44100;
            } else {
                if (iG2 == 2) {
                    throw ParserException.a("Unsupported reference clock code in DTS HD header: " + iG2, null);
                }
                i6 = 48000;
            }
            long j3 = i6;
            String str4 = va20.a;
            jX = va20.X(iG, 1000000L, j3, RoundingMode.DOWN);
        } else {
            jX = -9223372036854775807L;
        }
        return new pu9(jX, str, iG3, i5, iG9);
    }

    public static int Y(xb4 xb4Var, int[] iArr) {
        int i2 = 0;
        for (int i3 = 0; i3 < 3 && xb4Var.f(); i3++) {
            i2++;
        }
        int i4 = 0;
        for (int i5 = 0; i5 < i2; i5++) {
            i4 += 1 << iArr[i5];
        }
        return xb4Var.g(iArr[i2]) + i4;
    }

    public static final String a0(ufu ufuVar) {
        StringBuilder sb = new StringBuilder();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i2 = 0;
        do {
            if (i2 == 0) {
                sb.append("Foreign key violation(s) detected in '");
                sb.append(ufuVar.Q0(0));
                sb.append("'.\n");
            }
            String strQ0 = ufuVar.Q0(3);
            if (!linkedHashMap.containsKey(strQ0)) {
                linkedHashMap.put(strQ0, ufuVar.Q0(2));
            }
            i2++;
        } while (ufuVar.g1());
        sb.append("Number of different violations discovered: ");
        sb.append(linkedHashMap.keySet().size());
        sb.append("\nNumber of rows in violation: ");
        sb.append(i2);
        sb.append("\nViolation(s) detected in the following constraint(s):\n");
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            rr4.B(sb, "\tParent Table = ", (String) entry.getValue(), ", Foreign Key Constraint Index = ", (String) entry.getKey());
            sb.append("\n");
        }
        return sb.toString();
    }

    public static final void b(b42 b42Var, ahz ahzVar, int i2, rk5 rk5Var, int i3) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-146349004);
        int i4 = i3 | (wceVar.h(b42Var) ? 4 : 2);
        byte b2 = 16;
        if ((i3 & 48) == 0) {
            i4 |= (i3 & 64) == 0 ? wceVar.h(ahzVar) : wceVar.j(ahzVar) ? 32 : 16;
        }
        int i5 = i4 | (wceVar.f(i2) ? 256 : 128);
        boolean z = true;
        if (wceVar.t0(i5 & 1, (i5 & 147) != 146)) {
            e1i e1iVarA = h1i.a(0, 0, wceVar, 3);
            o7l o7lVarC = phw.c(l7l.b, 1.0f);
            float fB0 = cn1.b0(wceVar, i2);
            WeakHashMap weakHashMap = p530.x;
            cso csoVarN = ut3.N(0.0f, fB0, 0.0f, uq50.j(wsy.a(wceVar).g, wceVar).a(), 5);
            boolean z2 = (i5 & 14) == 4;
            if ((i5 & SyslogConstants.LOG_ALERT) != 32 && ((i5 & 64) == 0 || !wceVar.j(ahzVar))) {
                z = false;
            }
            boolean z3 = z2 | z;
            Object objO0 = wceVar.o0();
            if (z3 || objO0 == qk5.a) {
                objO0 = new o1(b42Var, ahzVar, b2);
                wceVar.R0(objO0);
            }
            p45.d(o7lVarC, e1iVarA, csoVarN, null, null, null, false, null, (Function1) objO0, wceVar, 6, 504);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new i32((byte) 0, i2, i3, (Object) b42Var, (Object) ahzVar);
        }
    }

    public static String b0(double d2) {
        return u.h("Popularity(value=", d2, ")");
    }

    public static final void c(b42 b42Var, u22 u22Var, ahz ahzVar, rk5 rk5Var, int i2) {
        b42Var.getClass();
        u22Var.getClass();
        ahzVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(281541182);
        byte b2 = 2;
        int i3 = i2 | (wceVar.h(b42Var) ? 4 : 2) | (wceVar.h(u22Var) ? 32 : 16) | (wceVar.h(ahzVar) ? 256 : 128);
        byte b3 = 0;
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            int i4 = i3 & SyslogConstants.LOG_ALERT;
            boolean z = i4 == 32;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                ha haVar = new ha(0, u22Var, u22.class, "onBackClick", "onBackClick()V", 0, (byte) 27);
                wceVar.R0(haVar);
                objO0 = haVar;
            }
            yg8.b(0, 1, wceVar, (Function0) ((dfh) objO0), false);
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new vmd();
                wceVar.R0(objO1);
            }
            vmd vmdVar = (vmd) objO1;
            Unit unit = Unit.a;
            Object objO2 = wceVar.o0();
            if (objO2 == pk5Var) {
                objO2 = new j32(vmdVar, null, b3);
                wceVar.R0(objO2);
            }
            isg.k(wceVar, unit, (Function2) objO2);
            o7l o7lVarY = o41.Y(phw.d(l7l.b, 1.0f));
            mx8 mx8Var = zfx.a;
            o7l o7lVarN = yg8.n(o7lVarY, py8.d.d(wceVar), bb20.k);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarN);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            Object objO3 = wceVar.o0();
            if (objO3 == pk5Var) {
                objO3 = b.b(0);
                wceVar.R0(objO3);
            }
            hqw hqwVar = (hqw) objO3;
            b(b42Var, ahzVar, hqwVar.g(), wceVar, ((i3 >> 3) & SyslogConstants.LOG_ALERT) | (i3 & 14));
            lpu lpuVar = b42Var.e;
            Object objO4 = wceVar.o0();
            if (objO4 == pk5Var) {
                objO4 = new g32(hqwVar, b2);
                wceVar.R0(objO4);
            }
            r9j.s(lpuVar, u22Var, 0.0f, null, (Function1) objO4, vmdVar, wceVar, i4 | 221184, 12);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new h32(b42Var, u22Var, ahzVar, i2, (byte) 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x006b  */
    /* JADX WARN: Code duplicated, block: B:25:0x006e  */
    /* JADX WARN: Code duplicated, block: B:34:0x008c  */
    /* JADX WARN: Code duplicated, block: B:37:0x0096 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x0097  */
    public static androidx.media3.common.a c0(d7c d7cVar, int i2, androidx.media3.common.a aVar) {
        xb4 xb4VarO;
        int i3;
        int iG;
        String str;
        lop lopVar = new lop(i2);
        if (d7cVar.g(lopVar.a, 0, i2, true)) {
            d7cVar.l();
            int i4 = lopVar.i();
            if (N(i4) != 1) {
                if (N(i4) == 2 && lopVar.a() >= 7) {
                    int i5 = lopVar.b;
                    byte[] bArr = new byte[7];
                    lopVar.k(bArr, 0, 7);
                    lopVar.M(i5);
                    xb4VarO = O(bArr);
                    xb4VarO.o(42);
                    if (xb4VarO.f()) {
                        i3 = 12;
                    } else {
                        i3 = 8;
                    }
                    iG = xb4VarO.g(i3) + 1;
                    if (iG > 0 && lopVar.a() >= iG) {
                        byte[] bArr2 = new byte[iG];
                        lopVar.k(bArr2, 0, iG);
                        str = X(bArr2).a;
                        if (str == null) {
                            str = "audio/vnd.dts.hd";
                        }
                        if (Objects.equals(aVar.p, str)) {
                            return aVar;
                        }
                        nud nudVarA = aVar.a();
                        nudVarA.o = b4l.n(str);
                        return new androidx.media3.common.a(nudVarA);
                    }
                }
            } else if (lopVar.a() >= 10) {
                byte[] bArr3 = new byte[10];
                lopVar.k(bArr3, 0, 10);
                int iL = L(bArr3);
                if (iL > 0 && lopVar.c >= iL + 4) {
                    lopVar.M(iL);
                    i4 = lopVar.i();
                    if (N(i4) == 2) {
                        int i6 = lopVar.b;
                        byte[] bArr4 = new byte[7];
                        lopVar.k(bArr4, 0, 7);
                        lopVar.M(i6);
                        xb4VarO = O(bArr4);
                        xb4VarO.o(42);
                        if (xb4VarO.f()) {
                            i3 = 12;
                        } else {
                            i3 = 8;
                        }
                        iG = xb4VarO.g(i3) + 1;
                        if (iG > 0) {
                            byte[] bArr5 = new byte[iG];
                            lopVar.k(bArr5, 0, iG);
                            str = X(bArr5).a;
                            if (str == null) {
                                str = "audio/vnd.dts.hd";
                            }
                            if (Objects.equals(aVar.p, str)) {
                                return aVar;
                            }
                            nud nudVarA2 = aVar.a();
                            nudVarA2.o = b4l.n(str);
                            return new androidx.media3.common.a(nudVarA2);
                        }
                    }
                }
            }
        }
        return aVar;
    }

    public static final void f(x8g x8gVar, a8g a8gVar, Function0 function0, String str, String str2, o7l o7lVar, rk5 rk5Var, int i2, int i3) {
        o7l o7lVar2;
        int i4;
        o7l o7lVar3;
        a8gVar.getClass();
        function0.getClass();
        str.getClass();
        str2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2035009984);
        int i5 = i2 | (wceVar.h(x8gVar) ? 4 : 2) | (wceVar.j(function0) ? 256 : 128) | (wceVar.h(str) ? 2048 : 1024) | (wceVar.h(str2) ? 16384 : 8192);
        int i6 = i3 & 32;
        if (i6 != 0) {
            i4 = i5 | 196608;
            o7lVar2 = o7lVar;
        } else {
            o7lVar2 = o7lVar;
            i4 = i5 | (wceVar.h(o7lVar2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM);
        }
        if (wceVar.t0(i4 & 1, (74899 & i4) != 74898)) {
            o7l o7lVar4 = i6 != 0 ? l7l.b : o7lVar2;
            b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), true, null, szr.K(-1454369802, wceVar, new fm(x8gVar, str2, str, a8gVar, o7lVar4, function0, (byte) 2)), wceVar, 3120, 4);
            o7lVar3 = o7lVar4;
        } else {
            wceVar.w0();
            o7lVar3 = o7lVar2;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new g34(x8gVar, a8gVar, function0, str, str2, o7lVar3, i2, i3);
        }
    }

    public static final void g(int i2, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(80702775);
        int i3 = (wceVar.j(function0) ? 4 : 2) | i2 | (wceVar.h(o7lVar) ? 32 : 16);
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            vlf vlfVar = vlf.j;
            o7l o7lVarC = u2j.C(o7lVar, "ClearBoundaryIcon", wceVar);
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            vlfVar.x(bx8.D, "Close", "Close", o7lVarC, false, a8g.SMALL, null, null, function0, wceVar, ((i3 << 24) & 234881024) | 197040, 208);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ut(function0, o7lVar, i2, (byte) 6);
        }
    }

    public static final void i(ycd ycdVar, Function2 function2, rk5 rk5Var, int i2) {
        ycdVar.getClass();
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(337547574);
        int i3 = (wceVar.h(ycdVar) ? 4 : 2) | i2 | (wceVar.h(function2) ? 32 : 16);
        byte b2 = 1;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            l8i l8iVar = (l8i) wceVar.n(s5j.a);
            Unit unit = Unit.a;
            boolean zJ = ((i3 & 14) == 4) | wceVar.j(l8iVar) | ((i3 & SyslogConstants.LOG_ALERT) == 32);
            Object objO0 = wceVar.o0();
            if (zJ || objO0 == qk5.a) {
                d8i d8iVar = new d8i(l8iVar, ycdVar, function2, null, (byte) 0);
                wceVar.R0(d8iVar);
                objO0 = d8iVar;
            }
            isg.k(wceVar, unit, (Function2) objO0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new b8i(ycdVar, function2, i2, b2);
        }
    }

    public static final void j(ycd ycdVar, Function2 function2, rk5 rk5Var, int i2) {
        ycdVar.getClass();
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(861760573);
        int i3 = (wceVar.h(ycdVar) ? 4 : 2) | i2 | (wceVar.h(function2) ? 32 : 16);
        byte b2 = 0;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            l8i l8iVar = (l8i) wceVar.n(s5j.a);
            Unit unit = Unit.a;
            boolean zJ = ((i3 & 14) == 4) | wceVar.j(l8iVar) | ((i3 & SyslogConstants.LOG_ALERT) == 32);
            Object objO0 = wceVar.o0();
            if (zJ || objO0 == qk5.a) {
                d8i d8iVar = new d8i(l8iVar, ycdVar, function2, null, (byte) 1);
                wceVar.R0(d8iVar);
                objO0 = d8iVar;
            }
            isg.k(wceVar, unit, (Function2) objO0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new b8i(ycdVar, function2, i2, b2);
        }
    }

    public static final void k(ufx ufxVar, i1r i1rVar, o7l o7lVar, boolean z, rk5 rk5Var, int i2, int i3) {
        boolean z2;
        int i4;
        wce wceVar;
        ufxVar.getClass();
        i1rVar.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-123962462);
        int i5 = i2 | (wceVar2.h(ufxVar) ? 4 : 2) | (wceVar2.f(i1rVar.ordinal()) ? 32 : 16) | (wceVar2.h(o7lVar) ? 256 : 128);
        int i6 = i3 & 8;
        if (i6 != 0) {
            i4 = i5 | 3072;
            z2 = z;
        } else {
            z2 = z;
            i4 = i5 | (wceVar2.i(z2) ? 2048 : 1024);
        }
        if (wceVar2.t0(i4 & 1, (i4 & 1171) != 1170)) {
            if (i6 != 0) {
                z2 = true;
            }
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            idu iduVarA = hdu.a(al6.h, jy9.m, wceVar2, 54);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarE);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, iduVarA, ik5.g);
            h7z.f(wceVar2, q2qVarP, ik5.f);
            h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar2, ik5.k);
            h7z.f(wceVar2, o7lVarF, ik5.d);
            vlf.u.y(new bpy(R.string.trail_advanced_conditions_card_title), null, null, ufxVar, riy.Size200, null, null, 0, 0, null, wceVar2, ((i4 << 9) & 7168) | 24576, 0, 998);
            wceVar = wceVar2;
            if (z2) {
                wceVar.F0(-11315334);
                i1r.Companion.getClass();
                h1r.a(i1rVar).e(k1r.Small, wceVar, 6);
                wceVar.w(false);
            } else {
                wceVar.F0(-11213468);
                wceVar.w(false);
            }
            wceVar.w(true);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        boolean z3 = z2;
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yo5((byte) 0, i2, i3, o7lVar, ufxVar, i1rVar, z3);
        }
    }

    /* JADX WARN: Failed to calculate best type for var: r11v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v1 ??, new type: wce
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r11v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v1 ??, new type: wce
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r11v11 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v11 ??, new type: wce
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r11v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v2 ??, new type: wce
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r11v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v3 ??, new type: wce
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r11v7 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v7 ??, new type: wce
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r11v9 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v9 ??, new type: wce
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r21v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r21v0 ??, new type: wce
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r21v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r21v1 ??, new type: wce
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r21v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r21v3 ??, new type: wce
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r3v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v4 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r40v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r40v0 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to set immutable type for var: r40v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r40v0 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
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
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v4 ??, new type: int
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 5 more
        */
    public static final void l(defpackage.uy6 r37, defpackage.uad r38, defpackage.rk5 r39, int r40) {
        /*
            Method dump skipped, instruction units count: 1105
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v5g.l(uy6, uad, rk5, int):void");
    }

    public static final void m(int i2, Function0 function0, rk5 rk5Var, int i3) {
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1415099321);
        int i4 = i3 | (wceVar.f(i2) ? 4 : 2);
        if ((i3 & 48) == 0) {
            i4 |= wceVar.j(function0) ? 32 : 16;
        }
        if (wceVar.t0(i4 & 1, (i4 & 19) != 18)) {
            o7l o7lVarF0 = ut3.F0(phw.e(l7l.b, 1.0f), y29.G);
            x05 x05VarA = v05.a(new j42(y29.E, true, new b31((byte) 25)), jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarF0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            p("Detail " + i2, "A nested screen pushed onto the sheet's own nav3 backstack.", wceVar, 48);
            jy9.r.t(new apy("Back"), new apy("Back"), function0, null, null, false, false, null, null, 0, 0, wceVar, (i4 << 3) & 896, 0, 4088);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zq(i2, i3, function0);
        }
    }

    public static final void n(o7l o7lVar, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1156484278);
        int i3 = (wceVar.h(o7lVar) ? 4 : 2) | i2;
        byte b2 = 0;
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            j42 j42Var = new j42(y29.E, true, new e42(jy9.p, b2));
            ja3 ja3Var = jy9.m;
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            mx8 mx8Var = zfx.a;
            o7l o7lVarH0 = ut3.H0(yg8.n(o7lVarE, my8.d.d(wceVar), bb20.k), 0.0f, y29.G, 1);
            idu iduVarA = hdu.a(j42Var, ja3Var, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarH0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            vlf.u.C(new apy("Dock - visible from mid-expanded, slides down when collapsed"), tiy.Size100, null, null, null, m29.d, 0, 0, null, wceVar, 48, 0, 988);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new mg(o7lVar, i2, (byte) 4);
        }
    }

    public static final void o(bs bsVar, t6w t6wVar, Function1 function1, rk5 rk5Var, int i2) {
        int i3;
        bs bsVar2;
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-912364821);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? wceVar.h(bsVar) : wceVar.j(bsVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.h(t6wVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.j(function1) ? 256 : 128;
        }
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            bsVar2 = bsVar;
            bsVar2.c(null, null, null, null, b0f.a, wceVar, 100663296 | ((i3 << 27) & 1879048192));
            bsVar2.a(null, b0f.b, null, null, b0f.c, wceVar, 1573248 | ((i3 << 21) & 29360128), 59);
            bsVar2.d(null, null, b0f.d, null, b0f.e, wceVar, 24960 | ((i3 << 15) & 458752), 11);
            bsVar2.b(k9v.a, szr.K(-656630973, wceVar, new vc(t6wVar, function1, (byte) 3)), wceVar, ((i3 << 9) & 7168) | 390);
        } else {
            bsVar2 = bsVar;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new fe(bsVar2, t6wVar, function1, i2);
        }
    }

    public static final void p(String str, String str2, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1274664788);
        if ((i2 & 6) == 0) {
            i3 = (wceVar2.h(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if (wceVar2.t0(i3 & 1, (i3 & 19) != 18)) {
            o7l o7lVarG0 = ut3.G0(phw.e(l7l.b, 1.0f), y29.G, y29.D);
            x05 x05VarA = v05.a(new j42(y29.C, true, new b31((byte) 25)), jy9.o, wceVar2, 0);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarG0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, x05VarA, ik5.g);
            h7z.f(wceVar2, q2qVarP, ik5.f);
            h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar2, ik5.k);
            h7z.f(wceVar2, o7lVarF, ik5.d);
            vlf vlfVar = vlf.u;
            vlfVar.y(new apy(str), null, null, null, riy.Size300, null, null, 0, 0, null, wceVar2, 24576, 0, 1006);
            vlfVar.C(new apy(str2), tiy.Size200, null, null, null, null, 0, 0, null, wceVar2, 48, 0, 1020);
            wceVar = wceVar2;
            wceVar.w(true);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ar((byte) 0, i2, str, str2);
        }
    }

    public static final void q(String str, Function0 function0, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1950556475);
        int i3 = i2 | (wceVar.j(function0) ? 32 : 16);
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            jy9.r.t(new apy(str), new apy(str), function0, null, null, false, false, null, null, 0, 0, wceVar, (i3 << 3) & 896, 0, 4088);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yq(str, function0, i2, (byte) 0);
        }
    }

    public static final void r(int i2, rk5 rk5Var, o7l o7lVar, Function1 function1) {
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-975784818);
        byte b2 = 2;
        byte b3 = 4;
        int i3 = (wceVar.j(function1) ? 4 : 2) | i2 | (wceVar.h(o7lVar) ? 32 : 16);
        byte b4 = 0;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            j42 j42Var = new j42(y29.D, true, new b31((byte) 25));
            o7l o7lVarH0 = ut3.H0(o7lVar, y29.G, 0.0f, 2);
            x05 x05VarA = v05.a(j42Var, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarH0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            int i4 = i3 & 14;
            boolean z = i4 == 4;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                objO0 = new q0(function1, b2);
                wceVar.R0(objO0);
            }
            q("Hide", (Function0) objO0, wceVar, 6);
            boolean z2 = i4 == 4;
            Object objO1 = wceVar.o0();
            if (z2 || objO1 == pk5Var) {
                objO1 = new q0(function1, (byte) 3);
                wceVar.R0(objO1);
            }
            q("Collapse", (Function0) objO1, wceVar, 6);
            boolean z3 = i4 == 4;
            Object objO2 = wceVar.o0();
            if (z3 || objO2 == pk5Var) {
                objO2 = new q0(function1, b3);
                wceVar.R0(objO2);
            }
            q("Mid", (Function0) objO2, wceVar, 6);
            boolean z4 = i4 == 4;
            Object objO3 = wceVar.o0();
            if (z4 || objO3 == pk5Var) {
                objO3 = new q0(function1, (byte) 5);
                wceVar.R0(objO3);
            }
            q("Expand", (Function0) objO3, wceVar, 6);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new br(function1, o7lVar, i2, b4);
        }
    }

    public static final void s(vyc vycVar, Function1 function1, float f2, o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1977918869);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(vycVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.j(function1) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.e(f2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar.h(o7lVar) ? 2048 : 1024;
        }
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            x05 x05VarA = v05.a(new j42(y29.C, true, new b31((byte) 25)), jy9.p, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVar);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            boolean z = ((i3 & 896) == 256) | ((i3 & 14) == 4) | ((i3 & SyslogConstants.LOG_ALERT) == 32);
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new jq3(f2, vycVar, function1);
                wceVar.R0(objO0);
            }
            jq6.k(null, (Function2) objO0, wceVar, 0, 1);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ov1((Object) vycVar, (Object) function1, f2, (Object) o7lVar, i2, (byte) 3);
        }
    }

    public static final void t(yho yhoVar, Function1 function1, o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        Function1 function2;
        o7l o7lVar2;
        yhoVar.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-278086569);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(yhoVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            function2 = function1;
            i3 |= wceVar.j(function2) ? 32 : 16;
        } else {
            function2 = function1;
        }
        if ((i2 & 384) == 0) {
            o7lVar2 = o7lVar;
            i3 |= wceVar.h(o7lVar2) ? 256 : 128;
        } else {
            o7lVar2 = o7lVar;
        }
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            Context applicationContext = ((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)).getApplicationContext();
            boolean zH = wceVar.h(applicationContext);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zH || objO0 == pk5Var) {
                objO0 = ((p28) ((pmf) ml6.D(pmf.class, applicationContext))).t9;
                wceVar.R0(objO0);
            }
            ft ftVar = new ft((eor) objO0, (byte) 3);
            ol20 ol20VarA = r7j.a(wceVar);
            if (ol20VarA == null) {
                k530.f("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                return;
            }
            Class<omf> cls = omf.class;
            omf omfVar = (omf) s9j.A(ol20VarA, tos.a.b(omf.class), null, ftVar, ol20VarA instanceof ijf ? ((ijf) ol20VarA).getDefaultViewModelCreationExtras() : fw6.b);
            qmf qmfVar = (qmf) hvo.u(omfVar.d, wceVar, 0).getValue();
            boolean zJ = wceVar.j(omfVar);
            Object objO1 = wceVar.o0();
            if (zJ || objO1 == pk5Var) {
                xef xefVar = new xef(1, omfVar, cls, "onEvent", "onEvent(Lcom/qazaqtour/overlays/ui/heatmap/HeatmapMapKeyEvent;)V", 0, (byte) 2);
                wceVar.R0(xefVar);
                objO1 = xefVar;
            }
            u(yhoVar, qmfVar, function2, (Function1) ((dfh) objO1), o7lVar2, wceVar, (i3 & 14) | ((i3 << 3) & 896) | ((i3 << 6) & 57344));
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new lmf(yhoVar, function1, o7lVar, i2, (byte) 0);
        }
    }

    public static final void u(yho yhoVar, qmf qmfVar, Function1 function1, Function1 function2, o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        yhoVar.getClass();
        qmfVar.getClass();
        function1.getClass();
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1239372536);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(yhoVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.h(qmfVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.j(function1) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar.j(function2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= wceVar.h(o7lVar) ? 16384 : 8192;
        }
        if (wceVar.t0(i3 & 1, (i3 & 9363) != 9362)) {
            b39.a((k8) wceVar.n(b39.b), true, (phy) wceVar.n(b39.h), szr.K(-1913521618, wceVar, new mb(o7lVar, yhoVar, function1, qmfVar, function2)), wceVar, 3120, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ob(yhoVar, qmfVar, function1, function2, o7lVar, i2);
        }
    }

    public static final void v(Function2 function2, rk5 rk5Var, int i2) {
        int i3;
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-141092049);
        byte b2 = 2;
        if ((i2 & 6) == 0) {
            i3 = (wceVar.j(function2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        byte b3 = 1;
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            l8i l8iVar = (l8i) wceVar.n(s5j.a);
            boolean zJ = wceVar.j(l8iVar) | ((i3 & 14) == 4);
            Object objO0 = wceVar.o0();
            if (zJ || objO0 == qk5.a) {
                objO0 = new nwh(l8iVar, function2, b2);
                wceVar.R0(objO0);
            }
            isg.f(l8iVar, (Function1) objO0, wceVar);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new a03(function2, i2, b3);
        }
    }

    public static final void w(vyc vycVar, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2095029982);
        byte b2 = 4;
        int i3 = (wceVar.h(vycVar) ? 4 : 2) | i2;
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            for (hzc hzcVar : vycVar.b) {
                idu iduVarA = hdu.a(al6.b, jy9.l, wceVar, 0);
                int iHashCode = Long.hashCode(wceVar.T);
                q2q q2qVarP = wceVar.p();
                l7l l7lVar = l7l.b;
                o7l o7lVarF = e78.F(wceVar, l7lVar);
                jk5.j0.getClass();
                vuh vuhVar = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, iduVarA, ik5.g);
                h7z.f(wceVar, q2qVarP, ik5.f);
                h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF, ik5.d);
                Object objO0 = wceVar.o0();
                if (objO0 == qk5.a) {
                    objO0 = new bwc(b2);
                    wceVar.R0(objO0);
                }
                khg.h(hzcVar, (Function0) objO0, null, wceVar, 48, 4);
                zfx.b.getClass();
                e78.d(wceVar, ut3.J0(l7lVar, 0.0f, 0.0f, y29.C, 0.0f, 11));
                wceVar.w(true);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new tyc(vycVar, i2);
        }
    }

    public static final void x(rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1983380416);
        if (wceVar.t0(i2 & 1, i2 != 0)) {
            jy9 jy9Var = al6.f;
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            zfx.b.getClass();
            o7l o7lVarG0 = ut3.G0(o7lVarE, y29.G, y29.E);
            x05 x05VarA = v05.a(jy9Var, jy9.p, wceVar, 54);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarG0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            elv elvVar = elv.i;
            mx8 mx8Var = mx8.a;
            elvVar.D(ax8.o, "Binoculars", ut3.J0(l7lVar, 0.0f, y29.J, 0.0f, y29.H, 5), n8g.Medium, null, wceVar, 3120, 16);
            vlf vlfVar = vlf.u;
            vlfVar.y(new bpy(R.string.area_trail_list_search_null_state_title), null, new uhy(3), null, riy.Size400, null, null, 0, 0, null, wceVar, 24576, 0, 1002);
            vlfVar.C(new bpy(R.string.area_trail_list_search_null_state_description), tiy.Size200, ut3.J0(l7lVar, 0.0f, y29.C, 0.0f, 0.0f, 13), null, new uhy(3), null, 0, 0, null, wceVar, 48, 0, 1000);
            wceVar = wceVar;
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new kb(i2, (byte) 6);
        }
    }

    public static final void y(o7l o7lVar, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1362069892);
        int i3 = (wceVar.h(o7lVar) ? 4 : 2) | i2;
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            float f2 = y29.E;
            j42 j42Var = new j42(f2, true, new b31((byte) 25));
            o7l o7lVarG0 = ut3.G0(o7lVar, y29.G, f2);
            idu iduVarA = hdu.a(j42Var, jy9.l, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarG0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            vlf vlfVar = vlf.j;
            mx8 mx8Var = mx8.a;
            bx8 bx8Var = bx8.h;
            y7g y7gVar = y7g.b;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new u6((byte) 7);
                wceVar.R0(objO0);
            }
            vlfVar.r(bx8Var, "Layers", "toggle layers", null, false, null, null, y7gVar, (Function0) objO0, wceVar, 113246640, SyslogConstants.LOG_CLOCK);
            bx8 bx8Var2 = bx8.f;
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new u6((byte) 8);
                wceVar.R0(objO1);
            }
            vlfVar.r(bx8Var2, "Recenter", "recenter", null, false, null, null, y7gVar, (Function0) objO1, wceVar, 113246646, SyslogConstants.LOG_CLOCK);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new mg(o7lVar, i2, (byte) 3);
        }
    }

    public static final void z(int i2, vyc vycVar, Function1 function1, rk5 rk5Var, int i3) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1959543959);
        int i4 = i3 | (wceVar.f(i2) ? 4 : 2) | (wceVar.h(vycVar) ? 32 : 16) | (wceVar.j(function1) ? 256 : 128);
        byte b2 = 1;
        if (wceVar.t0(i4 & 1, (i4 & 147) != 146)) {
            c5q.g(ut3.J0(l7l.b, 0.0f, 0.0f, 0.0f, 40.0f, 7), al6.f, new j42(y29.C, true, new b31((byte) 25)), null, 0, 0, szr.K(513579260, wceVar, new iy6(vycVar, cn1.b0(wceVar, i2), function1, b2)), wceVar, 1572918, 56);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new s0((byte) 28, i2, i3, vycVar, function1);
        }
    }

    public abstract int W(int i2);

    public abstract int Z(int i2);

    @Override // defpackage.dcv
    public int a(int i2) {
        int iW = W(i2);
        if (iW == -1 || W(iW) == -1) {
            return -1;
        }
        return iW;
    }

    @Override // defpackage.dcv
    public int d(int i2) {
        return Z(i2);
    }

    @Override // defpackage.dcv
    public int e(int i2) {
        return W(i2);
    }

    @Override // defpackage.dcv
    public int h(int i2) {
        int iZ = Z(i2);
        if (iZ == -1 || Z(iZ) == -1) {
            return -1;
        }
        return iZ;
    }
}
