package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.view.KeyEvent;
import androidx.compose.runtime.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.media3.common.ParserException;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.invalid.localmunity.feedpages.tabs.CommunityTab;
import com.qazaqtour.invalid.localmunity.page.CommunityActivity;
import com.qazaqtour.qazaqtour.ui.util.behavior.a;
import com.mapbox.maps.extension.compose.annotation.IconImage;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KTypeProjection;
import kotlin.text.StringsKt;
import kotlin.text.c;
import org.slf4j.Marker;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class wv7 {
    public static boolean j;
    public static int k;
    public static final String[] a = {"com.android.chrome", "com.chrome.beta", "com.chrome.dev"};
    public static final int[] b = {96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, 12000, 11025, 8000, 7350};
    public static final int[] c = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};
    public static final gh5 d = new gh5(false, 636288403, new hh5(1));
    public static final gh5 e = new gh5(false, -1357803046, new hh5(2));
    public static final gh5 f = new gh5(false, 1629283306, new yh5(10));
    public static final gh5 g = new gh5(false, -2048443754, new hi5(12));
    public static final gh5 h = new gh5(false, -510901898, new ji5((byte) 22));
    public static final Object i = new Object();
    public static final lq50 l = new lq50(5);

    public static final ceh A(ClassLoader classLoader, String str, boolean z) {
        Class cls;
        classLoader.getClass();
        str.getClass();
        Class clsL = xa20.l(classLoader, M(str), 0);
        if (clsL == null) {
            return null;
        }
        if (!z && (cls = (Class) zms.b.get(clsL)) != null) {
            clsL = cls;
        }
        return tos.a.b(clsL);
    }

    public static Parcelable.Creator B(a aVar) {
        return new q3p();
    }

    public static final int C(qwh qwhVar, lbo lboVar) {
        return (int) (lboVar == lbo.Vertical ? qwhVar.t & 4294967295L : qwhVar.t >> 32);
    }

    public static final vro D(ej3 ej3Var) {
        double bottomRightLongitude = (ej3Var.getBottomRightLongitude() - ej3Var.getTopLeftLongitude()) * 0.5d;
        double topLeftLatitude = (ej3Var.getTopLeftLatitude() - ej3Var.getBottomRightLatitude()) * 0.5d;
        return new vro(((Number) ixr.h(Double.valueOf(ej3Var.getTopLeftLatitude() + topLeftLatitude), new nr4(-90.0d, 90.0d))).doubleValue(), ((Number) ixr.h(Double.valueOf(ej3Var.getTopLeftLongitude() - bottomRightLongitude), new nr4(-180.0d, 180.0d))).doubleValue(), ((Number) ixr.h(Double.valueOf(ej3Var.getBottomRightLatitude() - topLeftLatitude), new nr4(-90.0d, 90.0d))).doubleValue(), ((Number) ixr.h(Double.valueOf(ej3Var.getBottomRightLongitude() + bottomRightLongitude), new nr4(-180.0d, 180.0d))).doubleValue());
    }

    public static o0 E(xb4 xb4Var, boolean z) {
        int iG = xb4Var.g(5);
        if (iG == 31) {
            iG = xb4Var.g(6) + 32;
        }
        int iY = y(xb4Var);
        int iG2 = xb4Var.g(4);
        String strF = fbu.f(iG, "mp4a.40.");
        if (iG == 5 || iG == 29) {
            iY = y(xb4Var);
            int iG3 = xb4Var.g(5);
            if (iG3 == 31) {
                iG3 = xb4Var.g(6) + 32;
            }
            iG = iG3;
            if (iG == 22) {
                iG2 = xb4Var.g(4);
            }
        }
        if (z) {
            if (iG != 1 && iG != 2 && iG != 3 && iG != 4 && iG != 6 && iG != 7 && iG != 17) {
                switch (iG) {
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        break;
                    default:
                        throw ParserException.d("Unsupported audio object type: " + iG);
                }
            }
            if (xb4Var.f()) {
                sm30.I("AacUtil", "Unexpected frameLengthFlag = 1");
            }
            if (xb4Var.f()) {
                xb4Var.o(14);
            }
            boolean zF = xb4Var.f();
            if (iG2 == 0) {
                lr6.p();
                return null;
            }
            if (iG == 6 || iG == 20) {
                xb4Var.o(3);
            }
            if (zF) {
                if (iG == 22) {
                    xb4Var.o(16);
                }
                if (iG == 17 || iG == 19 || iG == 20 || iG == 23) {
                    xb4Var.o(3);
                }
                xb4Var.o(1);
            }
            switch (iG) {
                case 17:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    int iG4 = xb4Var.g(2);
                    if (iG4 == 2 || iG4 == 3) {
                        throw ParserException.d("Unsupported epConfig: " + iG4);
                    }
                    break;
            }
        }
        int i2 = c[iG2];
        if (i2 != -1) {
            return new o0(iY, i2, strF);
        }
        throw ParserException.a(null, null);
    }

    public static final List F(oj8 oj8Var, Function1 function1) {
        oj8Var.getClass();
        zi8 zi8Var = new zi8();
        function1.invoke(zi8Var);
        return CollectionsKt.M0(zi8Var.a);
    }

    public static final IconImage G(Object obj, b2p b2pVar, rk5 rk5Var) {
        b2pVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.G0(184939875);
        wceVar.G0(511388516);
        boolean zH = wceVar.h(obj) | wceVar.h(b2pVar);
        Object objO0 = wceVar.o0();
        if (zH || objO0 == qk5.a) {
            Bitmap bitmapO = oo3.o(wgj.F(b2pVar));
            bitmapO.getClass();
            objO0 = new IconImage(bitmapO, null);
            wceVar.R0(objO0);
        }
        wceVar.w(false);
        IconImage iconImage = (IconImage) objO0;
        wceVar.w(false);
        return iconImage;
    }

    public static final void H(jk8 jk8Var, e1i e1iVar, rk5 rk5Var, int i2) {
        int i3;
        e1iVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(965517395);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(jk8Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.h(e1iVar) ? 32 : 16;
        }
        byte b2 = 1;
        if (!wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            wceVar.w0();
        } else if (jk8Var.a()) {
            wceVar.F0(332828398);
            mcj.o(jk8Var.a, e1iVar, wceVar, i3 & SyslogConstants.LOG_ALERT);
            wceVar.w(false);
        } else {
            wceVar.F0(332890863);
            wceVar.w(false);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bl(jk8Var, e1iVar, i2, b2);
        }
    }

    public static final void I(jk8 jk8Var, e1i e1iVar, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1807623393);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(jk8Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.h(e1iVar) ? 32 : 16;
        }
        byte b2 = 0;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            ycd ycdVar = jk8Var.c;
            boolean z = ((i3 & 14) == 4) | ((i3 & SyslogConstants.LOG_ALERT) == 32);
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new e0((Object) jk8Var, (Object) e1iVar, (Continuation) null, (byte) 6);
                wceVar.R0(objO0);
            }
            isg.m(ycdVar, e1iVar, (Function2) objO0, wceVar);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bl(jk8Var, e1iVar, i2, b2);
        }
    }

    public static final void J() {
        y8c y8cVar = y8c.a;
        if (s620.b()) {
            ehc ehcVar = ehc.a;
            ehc.a(new s4f((byte) 28), bhc.CrashReport);
            ehc.a(new s4f((byte) 29), bhc.ErrorReport);
            ehc.a(new ktg((byte) 0), bhc.AnrReport);
        }
    }

    public static final Annotation K(cjh cjhVar, ClassLoader classLoader) {
        cjhVar.getClass();
        classLoader.getClass();
        String str = cjhVar.a;
        Class clsL = xa20.l(classLoader, M(str), 0);
        if (clsL == null) {
            throw new zo6(rr4.l("Annotation class not found: ", str));
        }
        Map map = cjhVar.b;
        LinkedHashMap linkedHashMap = new LinkedHashMap(rjk.a(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            linkedHashMap.put(entry.getKey(), L((wjh) entry.getValue(), str, (String) entry.getKey(), classLoader));
        }
        return (Annotation) mwr.E(clsL, linkedHashMap);
    }

    public static final Object L(wjh wjhVar, String str, String str2, ClassLoader classLoader) {
        List parameters;
        fgh type;
        if (wjhVar instanceof djh) {
            return K(((djh) wjhVar).a, classLoader);
        }
        int i2 = 0;
        if (wjhVar instanceof ejh) {
            ejh ejhVar = (ejh) wjhVar;
            String str3 = ejhVar.a;
            ceh cehVarA = A(classLoader, str3, false);
            if (cehVarA == null) {
                throw new zo6("Unresolved class: ".concat(str3));
            }
            Class clsE = vbh.E(cehVarA);
            int i3 = ejhVar.b;
            while (i2 < i3) {
                clsE = xa20.e(clsE);
                i2++;
            }
            return clsE;
        }
        Object obj = null;
        if (wjhVar instanceof fjh) {
            ceh cehVarA2 = A(classLoader, str, false);
            if (cehVarA2 != null) {
                if (!vbh.E(cehVarA2).isAnnotation()) {
                    cehVarA2 = null;
                }
                if (cehVarA2 != null) {
                    dfh dfhVar = (dfh) CollectionsKt.y0(cehVarA2.h());
                    if (dfhVar != null && (parameters = dfhVar.getParameters()) != null) {
                        Iterator it = parameters.iterator();
                        boolean z = false;
                        Object obj2 = null;
                        while (true) {
                            if (!it.hasNext()) {
                                if (!z) {
                                    break;
                                }
                                break;
                            }
                            Object next = it.next();
                            if (Intrinsics.f(((vfh) next).getName(), str2)) {
                                if (!z) {
                                    z = true;
                                    obj2 = next;
                                }
                            }
                            obj2 = null;
                            break;
                        }
                        vfh vfhVar = (vfh) obj2;
                        if (vfhVar != null && (type = vfhVar.getType()) != null) {
                            peh pehVarO = type.o();
                            ceh cehVar = pehVarO instanceof ceh ? (ceh) pehVarO : null;
                            if (cehVar == null) {
                                ktg.o(type, "Array parameter type is not a class: ");
                                return null;
                            }
                            Class clsE2 = vbh.E(cehVar);
                            Class<?> componentType = Intrinsics.f(clsE2.getComponentType(), ceh.class) ? Class.class : clsE2.getComponentType();
                            ArrayList arrayList = ((fjh) wjhVar).a;
                            Object objNewInstance = Array.newInstance(componentType, arrayList.size());
                            Iterator it2 = arrayList.iterator();
                            while (it2.hasNext()) {
                                Array.set(objNewInstance, i2, L((wjh) it2.next(), str, null, classLoader));
                                i2++;
                            }
                            objNewInstance.getClass();
                            return objNewInstance;
                        }
                    }
                    throw new zo6(u.j("No parameter ", str2, " found in annotation constructor of ", str));
                }
            }
            throw new zo6("Not an annotation class: ".concat(str));
        }
        if (!(wjhVar instanceof kjh)) {
            if (wjhVar instanceof njh) {
                String str4 = ((njh) wjhVar).a;
                Class clsL = xa20.l(classLoader, M(str4), 0);
                if (clsL != null) {
                    return clsL;
                }
                throw new zo6("Unresolved class: ".concat(str4));
            }
            if (wjhVar instanceof sjh) {
                return Byte.valueOf(((sjh) wjhVar).a);
            }
            if (wjhVar instanceof vjh) {
                return Short.valueOf(((vjh) wjhVar).a);
            }
            if (wjhVar instanceof tjh) {
                return Integer.valueOf(((tjh) wjhVar).a);
            }
            if (wjhVar instanceof ujh) {
                return Long.valueOf(((ujh) wjhVar).a);
            }
            if (wjhVar instanceof ojh) {
                return ((ojh) wjhVar).a();
            }
            k530.a();
            return null;
        }
        kjh kjhVar = (kjh) wjhVar;
        String str5 = kjhVar.b;
        String str6 = kjhVar.a;
        Class clsL2 = xa20.l(classLoader, M(str6), 0);
        if (clsL2 == null) {
            throw new zo6("Unresolved enum class: ".concat(str6));
        }
        Object[] enumConstants = clsL2.getEnumConstants();
        enumConstants.getClass();
        int length = enumConstants.length;
        boolean z2 = false;
        Object obj3 = null;
        while (true) {
            if (i2 >= length) {
                if (!z2) {
                    break;
                }
                obj = obj3;
                break;
            }
            Object obj4 = enumConstants[i2];
            obj4.getClass();
            if (Intrinsics.f(((Enum) obj4).name(), str5)) {
                if (z2) {
                    break;
                }
                z2 = true;
                obj3 = obj4;
            }
            i2++;
        }
        if (obj != null) {
            return obj;
        }
        throw new zo6("Unresolved enum entry: " + str6 + CoreConstants.DOT + str5);
    }

    public static final jn4 M(String str) {
        str.getClass();
        boolean zT = c.t(str, ".", false);
        if (zT) {
            str = str.substring(1);
        }
        int iU = StringsKt.U(str, '/', 0, 6);
        String strReplace = (iU == -1 ? "" : str.substring(0, iU)).replace('/', CoreConstants.DOT);
        strReplace.getClass();
        return new jn4(new evd(strReplace), new evd(StringsKt.k0('/', str, str)), zT);
    }

    public static final sf9 N(h80 h80Var) {
        h80Var.getClass();
        if (h80Var != null) {
            if (h80Var instanceof d80) {
                return sf9.Easy;
            }
            if (h80Var instanceof f80) {
                return sf9.Moderate;
            }
            if (h80Var instanceof e80) {
                return sf9.Hard;
            }
            if (h80Var instanceof g80) {
                return sf9.Strenuous;
            }
        }
        k530.a();
        return null;
    }

    public static final rie O(ej3 ej3Var) {
        ej3Var.getClass();
        vro vroVarD = D(ej3Var);
        double d2 = vroVarD.a;
        double d3 = vroVarD.b;
        vie vieVar = new vie(d2, d3, (n3l) null);
        double d4 = vroVarD.c;
        double d5 = vroVarD.d;
        return new rie(vieVar, new vie(d2, d5, (n3l) null), new vie(d4, d3, (n3l) null), new vie(d4, d5, (n3l) null));
    }

    /* JADX WARN: Code duplicated, block: B:101:0x024e  */
    /* JADX WARN: Code duplicated, block: B:103:0x0251  */
    /* JADX WARN: Code duplicated, block: B:32:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:33:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:39:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:40:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:43:0x0110  */
    /* JADX WARN: Code duplicated, block: B:44:0x0113  */
    /* JADX WARN: Code duplicated, block: B:50:0x0126  */
    /* JADX WARN: Code duplicated, block: B:54:0x0160  */
    /* JADX WARN: Code duplicated, block: B:56:0x0164  */
    /* JADX WARN: Code duplicated, block: B:58:0x016c  */
    /* JADX WARN: Code duplicated, block: B:70:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:74:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:76:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:78:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:80:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:81:0x0202  */
    /* JADX WARN: Code duplicated, block: B:83:0x0208  */
    /* JADX WARN: Code duplicated, block: B:85:0x020c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r23v2 */
    /* JADX WARN: Type inference failed for: r23v3, types: [java.lang.Throwable, p3] */
    /* JADX WARN: Type inference failed for: r23v5 */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r6v6, types: [kotlin.jvm.functions.Function0] */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8, types: [java.lang.Object] */
    public static final p3 P(nkh nkhVar, ClassLoader classLoader, a410 a410Var, boolean z, Function0 function0) {
        peh pehVarA;
        peh pehVarB;
        nkh nkhVar2;
        p3 p3VarQ;
        zi3 zi3VarA;
        yjh yjhVar;
        String str;
        lng lngVar;
        boolean zP;
        zi3 zi3VarA2;
        yjh yjhVar2;
        boolean z2;
        ?? r23;
        cgl cglVarA;
        Function0 function1;
        hkh hkhVar;
        ?? r6;
        Object obj;
        Object obj2;
        kcw kcwVar;
        boolean z3;
        List list;
        KTypeProjection kTypeProjection;
        ?? kcwVar2;
        StringBuilder sb;
        Object obj3;
        fgh fghVar;
        fgh fghVar2;
        String str2;
        nkhVar.getClass();
        classLoader.getClass();
        a410Var.getClass();
        els elsVar = new els();
        List listR = zlv.r(new qay(zlv.l(vlv.e(nkhVar, f6.C), f6.D), new nl6(classLoader, a410Var, function0, elsVar)));
        zi3 zi3VarA3 = nkhVar.a();
        lng lngVar2 = nb2.A;
        dgh[] dghVarArr = nb2.a;
        boolean z4 = lngVar2.p(nkhVar, dghVarArr[51]) || z;
        if (zi3VarA3 instanceof yjh) {
            String str3 = ((yjh) zi3VarA3).l;
            if (Intrinsics.f(str3, "kotlin/Array")) {
                fgh fghVar3 = ((KTypeProjection) CollectionsKt.x0(listR)).b;
                if (fghVar3 == null) {
                    fghVar3 = h2x.a;
                }
                pehVarB = tos.a.b(xa20.e(vbh.E(kf60.E(fghVar3))));
            } else {
                pehVarA = A(classLoader, str3, z4);
                if (pehVarA == null) {
                    throw new zo6("Class not found: ".concat(str3));
                }
            }
            boolean zP2 = lngVar2.p(nkhVar, dghVarArr[51]);
            xvh xvhVarA = myh.a(f2i.PUBLICATION, new x5(nkhVar, classLoader, (byte) 11));
            nkhVar2 = nkhVar.d;
            if (nkhVar2 != null) {
                p3VarQ = Q(nkhVar2, classLoader, a410Var, null, 12);
            } else {
                p3VarQ = null;
            }
            boolean zP3 = nb2.C.p(nkhVar, dghVarArr[53]);
            zi3VarA = nkhVar.a();
            if (zi3VarA instanceof yjh) {
                yjhVar = (yjh) zi3VarA;
            } else {
                yjhVar = null;
            }
            if (yjhVar != null) {
                str = yjhVar.l;
            } else {
                str = null;
            }
            boolean zF = Intrinsics.f(str, "kotlin/Nothing");
            lngVar = nb2.B;
            zP = lngVar.p(nkhVar, dghVarArr[52]);
            peh pehVar = pehVarB;
            zi3VarA2 = nkhVar.a();
            if (zi3VarA2 instanceof yjh) {
                yjhVar2 = (yjh) zi3VarA2;
            } else {
                yjhVar2 = null;
            }
            if (yjhVar2 != null || (str2 = yjhVar2.l) == null) {
                z2 = zP;
                r23 = 0;
                cglVarA = null;
            } else if (v6h.l.containsKey(M(str2))) {
                z2 = zP;
                r23 = 0;
                cglVarA = fp3.a((ceh) pehVar);
            } else {
                z2 = zP;
                r23 = 0;
                cglVarA = null;
            }
            new kcw(pehVar, listR, zP2, xvhVarA, p3VarQ, zP3, zF, z2, cglVarA, function0);
            elsVar.b = r7;
            if (lngVar.p(nkhVar, dghVarArr[52])) {
                obj2 = elsVar.b;
                if (obj2 != null) {
                    Intrinsics.l("result");
                    throw r23;
                }
                kcwVar = (kcw) obj2;
                z3 = kcwVar.j;
                list = kcwVar.d;
                if (z3) {
                    bwm.s(kcwVar, "Not a suspend function type: ");
                    return r23;
                }
                kTypeProjection = (KTypeProjection) CollectionsKt.W(list.size() - 2, list);
                if (kTypeProjection != null || (fghVar = kTypeProjection.b) == null) {
                    function1 = function0;
                    kcwVar2 = r23;
                } else if (Intrinsics.f(fghVar.o(), tos.a.b(Continuation.class))) {
                    KTypeProjection kTypeProjection2 = (KTypeProjection) CollectionsKt.z0(fghVar.getArguments());
                    if (kTypeProjection2 == null || (fghVar2 = kTypeProjection2.b) == null) {
                        function1 = function0;
                        kcwVar2 = r23;
                    } else {
                        peh pehVar2 = kcwVar.c;
                        List listR2 = CollectionsKt.R(2, list);
                        KTypeProjection.c.getClass();
                        function1 = function0;
                        kcwVar2 = new kcw(pehVar2, CollectionsKt.t0(listR2, mgh.a(fghVar2)), kcwVar.e, kcwVar.f, kcwVar.g, kcwVar.h, kcwVar.i, true, kcwVar.k, function1);
                    }
                } else {
                    kcwVar2 = r23;
                    function1 = function0;
                }
                if (kcwVar2 == 0) {
                    sb = new StringBuilder("Invalid suspend function type: ");
                    obj3 = elsVar.b;
                    if (obj3 == null) {
                        Intrinsics.l("result");
                        throw r23;
                    }
                    sb.append((kcw) obj3);
                    throw new zo6(sb.toString());
                }
                elsVar.b = kcwVar2;
            } else {
                function1 = function0;
            }
            hkhVar = nkhVar.f;
            if (hkhVar != null || !Intrinsics.f(hkhVar.b, "kotlin.jvm.PlatformType")) {
                r6 = r23;
                obj = elsVar.b;
                if (obj != null) {
                    return (kcw) obj;
                }
                Intrinsics.l("result");
                throw r6;
            }
            Object obj4 = elsVar.b;
            if (obj4 == null) {
                ?? r7 = r23;
                Intrinsics.l("result");
                throw r7;
            }
            kcw kcwVar3 = (kcw) obj4;
            p3 p3VarQ2 = Q(hkhVar.a, classLoader, a410Var, r23, 12);
            boolean z5 = uwm.A(nkhVar).a;
            p3VarQ2.getClass();
            return kcwVar3.equals(p3VarQ2) ? kcwVar3 : new yad(kcwVar3, p3VarQ2, z5, function1);
        }
        if (zi3VarA3 instanceof zjh) {
            pehVarA = new ggh(M(((zjh) zi3VarA3).l).a());
        } else {
            if (!(zi3VarA3 instanceof akh)) {
                k530.a();
                return null;
            }
            int i2 = ((akh) zi3VarA3).l;
            pehVarA = a410Var.a(i2);
            if (pehVarA == null) {
                pehVarA = new nua(i2);
            }
        }
        pehVarB = pehVarA;
        boolean zP4 = lngVar2.p(nkhVar, dghVarArr[51]);
        xvh xvhVarA2 = myh.a(f2i.PUBLICATION, new x5(nkhVar, classLoader, (byte) 11));
        nkhVar2 = nkhVar.d;
        if (nkhVar2 != null) {
            p3VarQ = Q(nkhVar2, classLoader, a410Var, null, 12);
        } else {
            p3VarQ = null;
        }
        boolean zP5 = nb2.C.p(nkhVar, dghVarArr[53]);
        zi3VarA = nkhVar.a();
        if (zi3VarA instanceof yjh) {
            yjhVar = (yjh) zi3VarA;
        } else {
            yjhVar = null;
        }
        if (yjhVar != null) {
            str = yjhVar.l;
        } else {
            str = null;
        }
        boolean zF2 = Intrinsics.f(str, "kotlin/Nothing");
        lngVar = nb2.B;
        zP = lngVar.p(nkhVar, dghVarArr[52]);
        peh pehVar3 = pehVarB;
        zi3VarA2 = nkhVar.a();
        if (zi3VarA2 instanceof yjh) {
            yjhVar2 = (yjh) zi3VarA2;
        } else {
            yjhVar2 = null;
        }
        if (yjhVar2 != null) {
            z2 = zP;
            r23 = 0;
            cglVarA = null;
        } else {
            z2 = zP;
            r23 = 0;
            cglVarA = null;
        }
        new kcw(pehVar3, listR, zP4, xvhVarA2, p3VarQ, zP5, zF2, z2, cglVarA, function0);
        elsVar.b = r7;
        if (lngVar.p(nkhVar, dghVarArr[52])) {
            obj2 = elsVar.b;
            if (obj2 != null) {
                Intrinsics.l("result");
                throw r23;
            }
            kcwVar = (kcw) obj2;
            z3 = kcwVar.j;
            list = kcwVar.d;
            if (z3) {
                bwm.s(kcwVar, "Not a suspend function type: ");
                return r23;
            }
            kTypeProjection = (KTypeProjection) CollectionsKt.W(list.size() - 2, list);
            if (kTypeProjection != null) {
                function1 = function0;
                kcwVar2 = r23;
            } else {
                function1 = function0;
                kcwVar2 = r23;
            }
            if (kcwVar2 == 0) {
                sb = new StringBuilder("Invalid suspend function type: ");
                obj3 = elsVar.b;
                if (obj3 == null) {
                    Intrinsics.l("result");
                    throw r23;
                }
                sb.append((kcw) obj3);
                throw new zo6(sb.toString());
            }
            elsVar.b = kcwVar2;
        } else {
            function1 = function0;
        }
        hkhVar = nkhVar.f;
        if (hkhVar != null) {
        }
        r6 = r23;
        obj = elsVar.b;
        if (obj != null) {
            return (kcw) obj;
        }
        Intrinsics.l("result");
        throw r6;
    }

    public static /* synthetic */ p3 Q(nkh nkhVar, ClassLoader classLoader, a410 a410Var, Function0 function0, int i2) {
        boolean z = (i2 & 4) == 0;
        if ((i2 & 8) != 0) {
            function0 = null;
        }
        return P(nkhVar, classLoader, a410Var, z, function0);
    }

    public static final rgh R(skh skhVar) {
        skhVar.getClass();
        int i2 = ol6.a[skhVar.ordinal()];
        if (i2 == 1) {
            return rgh.IN;
        }
        if (i2 == 2) {
            return rgh.OUT;
        }
        if (i2 == 3) {
            return rgh.INVARIANT;
        }
        k530.a();
        return null;
    }

    public static final sgh S(ep20 ep20Var) {
        ep20Var.getClass();
        switch (ol6.b[ep20Var.ordinal()]) {
            case 1:
                return sgh.INTERNAL;
            case 2:
                return sgh.PRIVATE;
            case 3:
                return sgh.PROTECTED;
            case 4:
                return sgh.PUBLIC;
            case 5:
                return sgh.PRIVATE;
            case 6:
                return null;
            default:
                k530.a();
                return null;
        }
    }

    public static final ilq T(wrb wrbVar) {
        wrbVar.getClass();
        long j2 = wrbVar.a;
        String str = wrbVar.c;
        kqq kqqVar = lqq.Companion;
        String value = wrbVar.f.getValue();
        kqqVar.getClass();
        lqq lqqVarA = kqq.a(value);
        String str2 = wrbVar.g;
        if (str2 == null) {
            str2 = null;
        }
        String str3 = str2;
        vie vieVar = wrbVar.b;
        vie vieVar2 = new vie(vieVar.b, vieVar.c, vieVar.d);
        double d2 = wrbVar.h;
        boolean z = wrbVar.e;
        y9a y9aVar = y9a.b;
        return new ilq(j2, str, null, lqqVarA, str3, null, vieVar2, new lpq(d2), z, null, null, y9aVar, y9aVar);
    }

    public static final void U(em3 em3Var, ByteBuffer byteBuffer) {
        em3Var.getClass();
        byteBuffer.getClass();
        int iRemaining = byteBuffer.remaining();
        while (iRemaining > 0) {
            obv obvVarF = em3Var.f(1);
            byte[] bArr = obvVarF.a;
            int i2 = obvVarF.c;
            int iMin = Math.min(iRemaining, bArr.length - i2);
            byteBuffer.get(bArr, i2, iMin);
            if (iMin == 1) {
                obvVarF.c += iMin;
                em3Var.d += (long) iMin;
            } else if (iMin < 0 || iMin > obvVarF.a()) {
                vaz.k(obvVarF.a(), fbu.o(iMin, "Invalid number of bytes written: ", ". Should be in 0.."));
                return;
            } else if (iMin != 0) {
                obvVarF.c += iMin;
                em3Var.d += (long) iMin;
            } else if (waj.U(obvVarF)) {
                em3Var.c();
            }
            iRemaining -= iMin;
        }
    }

    public static int V(Context context) {
        synchronized (i) {
            try {
                if (!j) {
                    j = true;
                    try {
                        Bundle bundle = va30.a(context).b(128, context.getPackageName()).metaData;
                        if (bundle != null) {
                            bundle.getString("com.google.app.id");
                            k = bundle.getInt("com.google.android.gms.version");
                        }
                    } catch (PackageManager.NameNotFoundException e2) {
                        Log.wtf("MetadataValueReader", "This should never happen.", e2);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return k;
    }

    public static final void a(float f2, int i2, rk5 rk5Var, o7l o7lVar) {
        int i3;
        float f3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1286098189);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.e(f2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.h(o7lVar) ? 32 : 16;
        }
        byte b2 = 0;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            w5x w5xVarB = ub1.b(f2, null, "Compass Rotation", wceVar, (i3 & 14) | 3072, 22);
            f3 = f2;
            ofj ofjVar = ofj.p;
            owt owtVar = pwt.a;
            o7l o7lVarN = phw.n(hzg.i(o7lVar, owtVar), y29.I);
            mx8 mx8Var = zfx.a;
            ofjVar.o(new w8g(R.drawable.ar_night_compass_arrow), "AR Finder Compass", a930.P(ut3.F0(yg8.n(o7lVarN, w19.d.d(wceVar), owtVar), y29.A), ((Number) w5xVarB.getValue()).floatValue()), m8g.ExtraLarge, null, wceVar, 3120, 16);
            wceVar = wceVar;
        } else {
            f3 = f2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ks1(f3, o7lVar, i2, b2);
        }
    }

    public static final void b(qw2 qw2Var, int i2, Function0 function0, o7l o7lVar, rk5 rk5Var, int i3) {
        int i4;
        String strF;
        qw2Var.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(123005539);
        if ((i3 & 6) == 0) {
            i4 = (wceVar.f(qw2Var.ordinal()) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= wceVar.f(i2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= wceVar.j(function0) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= wceVar.h(o7lVar) ? 2048 : 1024;
        }
        if (wceVar.t0(i4 & 1, (i4 & 1171) != 1170)) {
            mx8 mx8Var = zfx.a;
            o7l o7lVarN = yg8.n(o7lVar, my8.d.d(wceVar), bb20.k);
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = new kb((byte) 9);
                wceVar.R0(objO0);
            }
            o7l o7lVarR = yg8.R(o7lVarN, function0, (Function2) objO0);
            mok mokVarC = rj3.c(jy9.g, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarR);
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
            if (i2 >= 99) {
                strF = rr4.h(i2 <= 99 ? i2 : 99, Marker.ANY_NON_NULL_MARKER);
            } else {
                strF = fbu.f(i2, Marker.ANY_NON_NULL_MARKER);
            }
            vlf.u.I(new apy(strF), null, null, m29.d, qw2Var.getTextStyle(), 0, 0, null, null, null, wceVar, 0, 0, 998);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new nw2((byte) 0, i2, i3, (Object) qw2Var, (Object) function0, (Object) o7lVar);
        }
    }

    public static final void c(int i2, rk5 rk5Var, o7l o7lVar, String str) {
        str.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1663766679);
        int i3 = (wceVar.h(str) ? 4 : 2) | i2 | 48;
        byte b2 = 0;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            pcg pcgVar = new pcg((Context) wceVar.n(AndroidCompositionLocals_androidKt.b));
            pcgVar.c = str;
            rcg rcgVarA = pcgVar.a();
            yh6 yh6Var = ofj.g;
            o7lVar = l7l.b;
            p45.c(rcgVarA, null, phw.r(phw.g(o7lVar, 56.0f), 56.0f), null, yh6Var, wceVar, 1572912, 4024);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new fe4(str, o7lVar, i2, b2);
        }
    }

    public static final void d(dk2 dk2Var, Function0 function0, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2097391817);
        byte b2 = 2;
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(dk2Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.j(function0) ? 32 : 16;
        }
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = isg.y(h.b, wceVar);
                wceVar.R0(objO0);
            }
            to6 to6Var = (to6) objO0;
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = b.d(Boolean.TRUE, vlf.t);
                wceVar.R0(objO1);
            }
            uhl uhlVar = (uhl) objO1;
            if (((Boolean) uhlVar.getValue()).booleanValue()) {
                wceVar.F0(215663773);
                int i4 = i3;
                ss4 ss4Var = ss4.i;
                bpy bpyVar = new bpy(R.string.auth_check_email_header);
                uoy uoyVarE = dpy.e(R.string.auth_check_email_subheader, dpy.f(dk2Var.c));
                bpy bpyVar2 = new bpy(R.string.button_log_in);
                boolean zJ = ((i4 & SyslogConstants.LOG_ALERT) == 32) | wceVar.j(to6Var);
                Object objO2 = wceVar.o0();
                if (zJ || objO2 == pk5Var) {
                    objO2 = new ijd(to6Var, uhlVar, function0, b2);
                    wceVar.R0(objO2);
                }
                ss4Var.k(bpyVar, new tb60(bpyVar2, (Function0) objO2), null, uoyVarE, null, null, null, null, wceVar, 0, 244);
                wceVar.w(false);
            } else {
                wceVar.F0(216219417);
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new s0(dk2Var, function0, i2, (byte) 29);
        }
    }

    public static final void e(e2v e2vVar, o6v o6vVar, Function0 function0, rk5 rk5Var, int i2) {
        Function0 function1;
        int i3;
        pk5 pk5Var;
        o6v o6vVar2;
        e2vVar.getClass();
        o6vVar.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1125259009);
        int i4 = i2 | (wceVar.j(e2vVar) ? 4 : 2) | (wceVar.j(o6vVar) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128);
        if (wceVar.t0(i4 & 1, (i4 & 147) != 146)) {
            uhl uhlVarD0 = ut3.d0(e2vVar.d, wceVar, 0);
            uhl uhlVarD1 = ut3.d0(o6vVar.j, wceVar, 0);
            String str = ((f2v) uhlVarD0.getValue()).a;
            e6x e6xVar = o6vVar.h;
            e6xVar.getClass();
            e6xVar.m(null, str);
            f2v f2vVar = (f2v) uhlVarD0.getValue();
            s6v s6vVar = (s6v) uhlVarD1.getValue();
            int i5 = i4 & 14;
            boolean z = i5 == 4 || wceVar.j(e2vVar);
            Object objO0 = wceVar.o0();
            pk5 pk5Var2 = qk5.a;
            if (z || objO0 == pk5Var2) {
                i3 = i5;
                pk5Var = pk5Var2;
                ui7 ui7Var = new ui7(0, e2vVar, e2v.class, "onClearButtonClick", "onClearButtonClick()V", 0, (byte) 5);
                wceVar.R0(ui7Var);
                objO0 = ui7Var;
            } else {
                i3 = i5;
                pk5Var = pk5Var2;
            }
            Function0 function2 = (Function0) ((dfh) objO0);
            boolean z2 = i3 == 4 || wceVar.j(e2vVar);
            Object objO1 = wceVar.o0();
            if (z2 || objO1 == pk5Var) {
                objO1 = new vi7(1, e2vVar, e2v.class, "onFocusChange", "onFocusChange(Z)V", 0, (byte) 2);
                wceVar.R0(objO1);
            }
            Function1 function3 = (Function1) ((dfh) objO1);
            boolean z3 = i3 == 4 || wceVar.j(e2vVar);
            Object objO2 = wceVar.o0();
            if (z3 || objO2 == pk5Var) {
                objO2 = new vi7(1, e2vVar, e2v.class, "onSearchTermUpdated", "onSearchTermUpdated(Ljava/lang/String;)V", 0, (byte) 3);
                wceVar.R0(objO2);
            }
            Function1 function4 = (Function1) ((dfh) objO2);
            int i6 = i4 & SyslogConstants.LOG_ALERT;
            boolean z4 = i6 == 32 || wceVar.j(o6vVar);
            Object objO3 = wceVar.o0();
            if (z4 || objO3 == pk5Var) {
                o6vVar2 = o6vVar;
                objO3 = new ui7(0, o6vVar2, o6v.class, "onNearbyItemClick", "onNearbyItemClick()V", 0, (byte) 6);
                wceVar.R0(objO3);
            } else {
                o6vVar2 = o6vVar;
            }
            Function0 function5 = (Function0) ((dfh) objO3);
            boolean z5 = i6 == 32 || wceVar.j(o6vVar2);
            Object objO4 = wceVar.o0();
            if (z5 || objO4 == pk5Var) {
                objO4 = new jv1(2, o6vVar2, o6v.class, "onSuggestionItemClick", "onSuggestionItemClick(ILcom/qazaqtour/shared/search/domain/android/SearchViewItem$Suggestion;)V", 0, (byte) 16);
                wceVar.R0(objO4);
            }
            Function2 function6 = (Function2) ((dfh) objO4);
            boolean z6 = i6 == 32 || wceVar.j(o6vVar2);
            Object objO5 = wceVar.o0();
            if (z6 || objO5 == pk5Var) {
                objO5 = new q31(3, o6vVar2, o6v.class, "onGuideCardListItemClick", "onGuideCardListItemClick(Lcom/qazaqtour/guides/ui/shared/cardlistitem/GuideCardListItemViewState;II)V", 0, (byte) 3);
                wceVar.R0(objO5);
            }
            yi7 yi7Var = new yi7((y3e) ((dfh) objO5), (byte) 0);
            boolean z7 = i6 == 32 || wceVar.j(o6vVar2);
            Object objO6 = wceVar.o0();
            if (z7 || objO6 == pk5Var) {
                objO6 = new ui7(0, o6vVar2, o6v.class, "onErrorCtaClick", "onErrorCtaClick()V", 0, (byte) 7);
                wceVar.R0(objO6);
            }
            int i7 = i4 & 896;
            function1 = function0;
            f(f2vVar, s6vVar, function1, function2, function3, function4, function5, function6, yi7Var, (Function0) ((dfh) objO6), wceVar, i7);
            boolean z8 = i7 == 256;
            Object objO7 = wceVar.o0();
            if (z8 || objO7 == pk5Var) {
                objO7 = new aj(function1, (byte) 12);
                wceVar.R0(objO7);
            }
            yg8.b(6, 0, wceVar, (Function0) objO7, true);
        } else {
            function1 = function0;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new x87(e2vVar, o6vVar, function1, i2, (byte) 2);
        }
    }

    public static final void f(f2v f2vVar, s6v s6vVar, Function0 function0, Function0 function1, Function1 function2, Function1 function3, Function0 function4, Function2 function5, yi7 yi7Var, Function0 function6, rk5 rk5Var, int i2) {
        boolean z;
        boolean z2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1424496740);
        int i3 = i2 | (wceVar.h(f2vVar) ? 4 : 2) | (wceVar.h(s6vVar) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128) | (wceVar.j(function1) ? 2048 : 1024) | (wceVar.j(function2) ? 16384 : 8192) | (wceVar.j(function3) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar.j(function4) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (wceVar.j(function5) ? 8388608 : 4194304) | (wceVar.h(yi7Var) ? 67108864 : 33554432) | (wceVar.j(function6) ? 536870912 : 268435456);
        if (wceVar.t0(i3 & 1, (306783379 & i3) != 306783378)) {
            mx8 mx8Var = zfx.a;
            long jD = py8.d.d(wceVar);
            ejs ejsVar = bb20.k;
            l7l l7lVar = l7l.b;
            o7l o7lVarH0 = ut3.H0(phw.d(o41.Y(yg8.n(l7lVar, jD, ejsVar)), 1.0f), 16.0f, 0.0f, 2);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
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
            a3v a3vVar = f2vVar.c;
            String str = f2vVar.a;
            boolean z3 = f2vVar.b;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new b97((byte) 14);
                wceVar.R0(objO0);
            }
            Function0 function7 = (Function0) objO0;
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new b97((byte) 15);
                wceVar.R0(objO1);
            }
            Function0 function8 = (Function0) objO1;
            Object objO2 = wceVar.o0();
            if (objO2 == pk5Var) {
                objO2 = new b97((byte) 16);
                wceVar.R0(objO2);
            }
            int i4 = i3 << 15;
            isi.C(a3vVar, str, z3, function3, function1, function7, function0, function8, function2, (Function0) objO2, 0.0f, false, ut3.J0(phw.e(l7lVar, 1.0f), 0.0f, 8.0f, 0.0f, 24.0f, 5), false, wceVar, ((i3 >> 3) & 57344) | 102236160 | ((i3 << 6) & 458752) | (i4 & 29360128) | (i4 & 1879048192), 196662, AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM);
            if (s6vVar != null) {
                if (s6vVar instanceof r6v) {
                    wceVar.F0(-1824751703);
                    tfg tfgVar = ((r6v) s6vVar).a;
                    Object objO3 = wceVar.o0();
                    if (objO3 == pk5Var) {
                        objO3 = new ys6((byte) 23);
                        wceVar.R0(objO3);
                    }
                    Function1 function9 = (Function1) objO3;
                    int i5 = i3 >> 12;
                    r2j.p(tfgVar, false, function4, function5, yi7Var, function9, null, null, null, false, wceVar, (i5 & 896) | 196656 | (i5 & 7168) | (i5 & 57344), 960);
                    wceVar.w(false);
                    Unit unit = Unit.a;
                    z2 = true;
                } else {
                    z = false;
                    if (s6vVar instanceof q6v) {
                        z2 = true;
                        bti.j(yjx.h(-1824272784, R.string.shared_search_no_results_title, wceVar), new bpy(R.string.shared_search_no_results_description), phw.d(l7lVar, 1.0f), wceVar, 384, 0);
                        wceVar.w(false);
                        Unit unit2 = Unit.a;
                    } else {
                        z2 = true;
                        if (s6vVar instanceof p6v) {
                            wceVar.F0(-1823916470);
                            bti.s(((p6v) s6vVar).a, function6, phw.d(l7lVar, 1.0f), wceVar, ((i3 >> 24) & SyslogConstants.LOG_ALERT) | 384);
                            wceVar.w(false);
                            Unit unit3 = Unit.a;
                        }
                    }
                }
                wceVar.w(z2);
            } else {
                z = false;
            }
            throw yjx.p(wceVar, -890148814, z);
        }
        wceVar.w0();
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xi7(f2vVar, s6vVar, function0, function1, function2, function3, function4, function5, yi7Var, function6, i2);
        }
    }

    public static final void g(Object obj, Object obj2, Function2 function2, rk5 rk5Var, int i2) {
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-334870122);
        isg.e(obj, obj2, new kj9(function2, ((toj) wceVar.a).f, (byte) 1), wceVar);
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new lj9(obj, obj2, function2, i2, (byte) 0);
    }

    public static final void h(Object obj, Function2 function2, rk5 rk5Var, int i2) {
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1352277558);
        isg.f(obj, new kj9(function2, ((toj) wceVar.a).f, (byte) 0), wceVar);
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new lm4(obj, function2, i2, (byte) 1);
    }

    public static final void i(String str, Long l2, Long l3, Function2 function2, rk5 rk5Var, int i2) {
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1296710410);
        isg.d(str, l2, l3, new kj9(function2, ((toj) wceVar.a).f, (byte) 2), wceVar);
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new mj9(str, l2, l3, function2, i2, (byte) 0);
    }

    public static final void j(dk2 dk2Var, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-595061063);
        if ((i2 & 6) == 0) {
            i3 = (wceVar2.h(dk2Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if (wceVar2.t0(i3 & 1, (i3 & 3) != 2)) {
            vlf vlfVar = vlf.v;
            bpy bpyVar = new bpy(R.string.auth_email_input_label);
            String str = dk2Var.c;
            cpy cpyVar = dk2Var.d;
            mxt mxtVar = cpyVar != null ? new mxt(cpyVar, (cpy) null, 6) : null;
            Object objO0 = wceVar2.o0();
            if (objO0 == qk5.a) {
                objO0 = new awc((byte) 25);
                wceVar2.R0(objO0);
            }
            wceVar = wceVar2;
            vlfVar.M(null, str, bpyVar, mxtVar, null, null, false, null, null, null, null, (Function1) objO0, null, null, wceVar, 1572864, 48, 14257);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new jr(dk2Var, i2, HttpConstants.CR);
        }
    }

    public static final void k(gh5 gh5Var, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1921509672);
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            bx9 bx9Var = b39.h;
            mn3 mn3Var = nn3.Companion;
            mn3Var.getClass();
            nn3 nn3VarA = mn3.a();
            nn3 nn3Var = nn3.Prod;
            boolean z = !(nn3VarA == nn3Var);
            mn3Var.getClass();
            isg.b(bx9Var.a(new phy(z, !(mn3.a() == nn3Var))), gh5Var, wceVar, 56);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ux(gh5Var, i2, (byte) 8);
        }
    }

    public static final void l(eic eicVar, rk5 rk5Var, int i2) {
        eicVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1478406507);
        int i3 = i2 | (wceVar.f(eicVar.ordinal()) ? 4 : 2);
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            idu iduVarA = hdu.a(al6.b, jy9.l, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarE);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, iduVarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            y29 y29Var = zfx.b;
            y29Var.getClass();
            y29 y29Var2 = y29.a;
            o7l o7lVarM = uq50.m(l7lVar, 3.0f, f29.d.d(wceVar), pwt.b(12.0f));
            y29Var.getClass();
            owt owtVarB = pwt.b(y29.l);
            o7lVarM.getClass();
            oo3.h(cn3.o0(eicVar.getImageResId(), wceVar, 0), uq50.d0(wceVar, eicVar.getImageContentDescriptionRes()), hzg.i(phw.n(isg.X(o7lVarM, 12.0f, owtVarB, false, 28), 84.0f), pwt.b(12.0f)), null, null, 0.0f, null, wceVar, 8, SyslogConstants.LOG_CLOCK);
            e78.d(wceVar, phw.r(l7lVar, y29.E));
            uvh uvhVar = new uvh(1.0f, true);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, uvhVar);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            vlf vlfVar = vlf.u;
            wceVar = wceVar;
            vlfVar.J(eicVar.getFeatureName(), phw.e(l7lVar, 1.0f), null, null, viy.Size200, 0, 0, null, Boolean.TRUE, null, wceVar, 100687920, 748);
            vlfVar.I(eicVar.getFeatureValueProp(), jwo.e(l7lVar, 4.0f, wceVar, l7lVar, 1.0f), null, o29.d, uiy.Size100, 0, 0, null, null, null, wceVar, 24624, 0, 996);
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r07(eicVar, i2, (byte) 20);
        }
    }

    public static final void m(List list, rk5 rk5Var, int i2) {
        list.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(206083988);
        int i3 = (i2 & 6) == 0 ? ((i2 & 8) == 0 ? wceVar.h(list) : wceVar.j(list) ? 4 : 2) | i2 : i2;
        byte b2 = 0;
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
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
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            wceVar.F0(-1329407508);
            int i4 = 0;
            for (Object obj : list) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    iz4.p();
                    throw null;
                }
                l((eic) obj, wceVar, 0);
                if (i4 < list.size() - 1) {
                    wceVar.F0(-753176236);
                    zfx.b.getClass();
                    rj3.a(yg8.n(phw.e(phw.g(ut3.H0(l7lVar, 0.0f, y29.G, 1), 1.0f), 1.0f), hz8.d.d(wceVar), bb20.k), wceVar, 0);
                    wceVar.w(false);
                } else {
                    wceVar.F0(-752860067);
                    wceVar.w(false);
                }
                i4 = i5;
            }
            wceVar.w(false);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new dic(list, i2, b2);
        }
    }

    public static final void n(dk2 dk2Var, o7l o7lVar, Function1 function1, Function0 function0, rk5 rk5Var, int i2) {
        wce wceVar;
        dk2Var.getClass();
        function0.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(935766757);
        int i3 = i2 | (wceVar2.h(dk2Var) ? 4 : 2) | (wceVar2.h(o7lVar) ? 32 : 16) | (wceVar2.j(function1) ? 256 : 128) | (wceVar2.j(function0) ? 2048 : 1024);
        if (wceVar2.t0(i3 & 1, (i3 & 1171) != 1170)) {
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar2, 0);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVar);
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
            int i4 = i3 & 14;
            j(dk2Var, wceVar2, i4);
            jy9 jy9Var = jy9.r;
            o7l o7lVarE = phw.e(l7l.b, 1.0f);
            zfx.b.getClass();
            o7l o7lVarJ0 = ut3.J0(o7lVarE, 0.0f, y29.E, 0.0f, 0.0f, 13);
            bpy bpyVar = new bpy(R.string.button_password_reset);
            xp3 xp3Var = xp3.MEDIUM;
            boolean z = dk2Var.b;
            boolean z2 = !z;
            boolean z3 = (i3 & 896) == 256;
            Object objO0 = wceVar2.o0();
            if (z3 || objO0 == qk5.a) {
                objO0 = new kp5(function1, (byte) 18);
                wceVar2.R0(objO0);
            }
            jy9Var.E(bpyVar, null, (Function0) objO0, o7lVarJ0, xp3Var, z2, z, null, null, 0, 0, wceVar2, 24624, 3968);
            wceVar = wceVar2;
            if (dk2Var.j instanceof wj2) {
                wceVar.F0(-130300945);
                d(dk2Var, function0, wceVar, ((i3 >> 6) & SyslogConstants.LOG_ALERT) | i4);
                wceVar.w(false);
            } else {
                wceVar.F0(-130235597);
                wceVar.w(false);
            }
            wceVar.w(true);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new kk7((byte) 20, i2, (Object) dk2Var, (Object) o7lVar, (Object) function0, function1);
        }
    }

    public static final void o(int i2, int i3, int i4, rk5 rk5Var, Function0 function0) {
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1404277360);
        int i5 = i4 | (wceVar.f(i2) ? 4 : 2) | (wceVar.f(i3) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128);
        if (wceVar.t0(i5 & 1, (i5 & 147) != 146)) {
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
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
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, x05VarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            o7l o7lVarI0 = ut3.I0(l7lVar, 24.0f, 64.0f, 12.0f, 4.0f);
            idu iduVarA = hdu.a(al6.b, jy9.m, wceVar, 48);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarI0);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            vlf vlfVar = vlf.u;
            apy apyVarF = dpy.f(uq50.V(R.plurals.parks, i2, new Object[]{Integer.valueOf(i2)}, wceVar));
            uiy uiyVar = uiy.Size100;
            mx8 mx8Var = zfx.a;
            o29 o29Var = o29.d;
            vlfVar.I(apyVarF, null, null, o29Var, uiyVar, 0, 0, null, null, null, wceVar, 24576, 0, 998);
            vlfVar.I(new apy(" • "), null, null, o29Var, uiyVar, 0, 0, null, null, null, wceVar, 24576, 0, 998);
            vlfVar.I(dpy.f(uq50.V(R.plurals.guides, i3, new Object[]{Integer.valueOf(i3)}, wceVar)), null, null, o29Var, uiyVar, 0, 0, null, null, null, wceVar, 24576, 0, 998);
            e78.d(wceVar, new uvh(1.0f, true));
            oo3.h(cn3.o0(R.drawable.ic_denali_sort, wceVar, 0), null, ut3.F0(androidx.compose.foundation.b.c(l7lVar, false, null, null, function0, 15), 12.0f), null, null, 0.0f, new ee3(o29Var.d(wceVar), 5), wceVar, 56, 56);
            wceVar.w(true);
            jy9.t.D(null, null, 0.0f, wceVar, 0, 7);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new udf(i2, i3, function0, i4, (byte) 0);
        }
    }

    public static final void p(int i2, rk5 rk5Var, o7l o7lVar, String str, Function0 function0) {
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(421605048);
        int i3 = i2 | (wceVar.h(str) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128);
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            o7l o7lVarH0 = ut3.H0(o7lVar, 24.0f, 0.0f, 2);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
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
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, x05VarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            vlf vlfVar = vlf.u;
            bpy bpyVar = new bpy(R.string.guides_location_drawer_location_prepend);
            riy riyVar = riy.Size500;
            mx8 mx8Var = zfx.a;
            vlfVar.y(bpyVar, null, null, o29.d, riyVar, null, null, 0, 0, null, wceVar, 24576, 0, 998);
            wceVar = wceVar;
            l7l l7lVar = l7l.b;
            o7l o7lVarC = androidx.compose.foundation.b.c(l7lVar, false, null, null, function0, 15);
            idu iduVarA = hdu.a(al6.b, jy9.l, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarC);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = b.d(null, vlf.t);
                wceVar.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            apy apyVar = new apy(str);
            l29 l29Var = l29.d;
            o7l o7lVarJ0 = ut3.J0(l7lVar, 0.0f, 0.0f, 8.0f, 0.0f, 11);
            long jD = l29Var.d(wceVar);
            eny enyVar = (eny) uhlVar.getValue();
            o7lVarJ0.getClass();
            o7l o7lVarP = e78.p(o7lVarJ0, new wef(enyVar, jD, (byte) 4));
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new edc(uhlVar, (byte) 3);
                wceVar.R0(objO1);
            }
            vlfVar.y(apyVar, o7lVarP, null, l29Var, riyVar, (Function1) objO1, null, 0, 0, null, wceVar, 221184, 0, 964);
            oo3.h(cn3.o0(R.drawable.ic_denali_chevron, wceVar, 0), null, a930.P(ut3.J0(new tf20(jy9.m), 0.0f, 8.0f, 0.0f, 0.0f, 13), 90.0f), null, null, 0.0f, new ee3(l29Var.d(wceVar), 5), wceVar, 56, 56);
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new vdf(o7lVar, str, function0, i2);
        }
    }

    public static final void q(eoh eohVar, Function0 function0, rk5 rk5Var, int i2) {
        eohVar.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1883391146);
        int i3 = (wceVar.h(eohVar) ? 4 : 2) | i2 | (wceVar.j(function0) ? 32 : 16);
        int i4 = 0;
        if (!wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            wceVar.w0();
        } else if (eohVar instanceof coh) {
            wceVar.F0(-1757653798);
            wceVar.w(false);
        } else {
            if (!(eohVar instanceof doh)) {
                throw yjx.p(wceVar, -1757655358, false);
            }
            wceVar.F0(1347383496);
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = new g4b((byte) 11);
                wceVar.R0(objO0);
            }
            waj.x((Function0) objO0, new vd9(39, i4), false, szr.K(-905024702, wceVar, new peb(eohVar, function0)), wceVar, 3510, 0);
            wceVar.w(false);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new peb(eohVar, function0, i2);
        }
    }

    public static final void r(poh pohVar, q3c q3cVar, Function0 function0, rk5 rk5Var, int i2) {
        int i3;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(675462532);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(pohVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= (i2 & 64) == 0 ? wceVar.h(q3cVar) : wceVar.j(q3cVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.j(function0) ? 256 : 128;
        }
        int i4 = 0;
        if (!wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            wceVar.w0();
        } else if (pohVar instanceof noh) {
            wceVar.F0(579439656);
            wceVar.w(false);
        } else {
            if (!(pohVar instanceof ooh)) {
                throw yjx.p(wceVar, 579438231, false);
            }
            wceVar.F0(782844567);
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = new g4b((byte) 10);
                wceVar.R0(objO0);
            }
            waj.x((Function0) objO0, new vd9(39, i4), false, szr.K(1390339952, wceVar, new x87(pohVar, q3cVar, function0, (byte) 19)), wceVar, 3510, 0);
            wceVar.w(false);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new x0a((Object) pohVar, (Object) q3cVar, function0, i2, (byte) 4);
        }
    }

    public static final boolean s(KeyEvent keyEvent) {
        return keyEvent.getKeyCode() == 4 && ta20.L(keyEvent) == 1;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0088  */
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
    public static final String t(lkh lkhVar, cfh cfhVar) {
        String strConcat;
        och ochVar = uwm.z(lkhVar).c;
        if (ochVar != null) {
            return ochVar.toString();
        }
        ach achVar = uwm.z(lkhVar).b;
        if (achVar == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder(abh.a(achVar.f));
        if (nb2.c(lkhVar) == ep20.INTERNAL && (cfhVar instanceof ieh)) {
            xjh xjhVarC0 = ((ieh) cfhVar).c0();
            String str = xjhVarC0 != null ? uwm.y(xjhVarC0).b : null;
            if (str == null) {
                str = "main";
            }
            strConcat = "$" + gkl.a.replace(str, "_");
        } else if (nb2.c(lkhVar) == ep20.PRIVATE && (cfhVar instanceof tfh)) {
            tfh tfhVar = (tfh) cfhVar;
            jos josVarB = ((sfh) tfhVar.d.getValue()).b();
            if ((josVarB != null ? (blh) josVarB.b.d : null) == blh.MULTIFILE_CLASS_PART) {
                strConcat = "$".concat(tfhVar.c.getSimpleName());
            } else {
                strConcat = "";
            }
        } else {
            strConcat = "";
        }
        sb.append(strConcat);
        sb.append("()");
        sb.append(achVar.g);
        return sb.toString();
    }

    public static final xi8 u(Function1 function1) {
        return (xi8) function1.invoke(new bj8());
    }

    public static final String v() {
        if (!qp6.a.contains(wv7.class)) {
            try {
                Context contextA = y8c.a();
                List<ResolveInfo> listQueryIntentServices = contextA.getPackageManager().queryIntentServices(new Intent("android.support.customtabs.action.CustomTabsService"), 0);
                if (listQueryIntentServices != null) {
                    String[] strArr = a;
                    HashSet hashSet = new HashSet(rjk.a(3));
                    w52.S(strArr, hashSet);
                    Iterator<ResolveInfo> it = listQueryIntentServices.iterator();
                    while (it.hasNext()) {
                        ServiceInfo serviceInfo = it.next().serviceInfo;
                        if (serviceInfo != null && hashSet.contains(serviceInfo.packageName)) {
                            return serviceInfo.packageName;
                        }
                    }
                }
            } catch (Throwable th) {
                qp6.a(wv7.class, th);
                return null;
            }
        }
        return null;
    }

    public static final String w() {
        if (qp6.a.contains(wv7.class)) {
            return null;
        }
        try {
            return Intrinsics.j(y8c.a().getPackageName(), "fbconnect://cct.");
        } catch (Throwable th) {
            qp6.a(wv7.class, th);
            return null;
        }
    }

    public static Intent x(Activity activity, CommunityTab communityTab) {
        activity.getClass();
        Intent intent = new Intent(activity, (Class<?>) CommunityActivity.class);
        if (communityTab != null) {
            intent.putExtra("community_initial_feed_tab", communityTab);
        }
        return intent;
    }

    public static int y(xb4 xb4Var) throws ParserException {
        int iG = xb4Var.g(4);
        if (iG == 15) {
            if (xb4Var.b() >= 24) {
                return xb4Var.g(24);
            }
            throw ParserException.a("AAC header insufficient data", null);
        }
        if (iG < 13) {
            return b[iG];
        }
        throw ParserException.a("AAC header wrong Sampling Frequency Index", null);
    }

    public static final String z(String str) {
        if (qp6.a.contains(wv7.class)) {
            return null;
        }
        try {
            if (roy.h(y8c.a(), str)) {
                return str;
            }
            return roy.h(y8c.a(), w()) ? w() : "";
        } catch (Throwable th) {
            qp6.a(wv7.class, th);
            return null;
        }
    }
}
