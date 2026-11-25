package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.media.CamcorderProfile;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.compose.runtime.b;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.infra.map.area.download.AreaDownloadWorker;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.internal.client.zzm;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.StringTokenizer;
import java.util.UUID;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class w2l implements su, tl6, nfy, e710, uff, khj, zn4, xj20, zv30, uq3, yx3 {
    public static final String s = "NoFile-SyncOrchestrationService";
    public final /* synthetic */ byte b;
    public static final w2l c = new w2l(0);
    public static final w2l d = new w2l(1);
    public static final w2l e = new w2l(2);
    public static final w2l f = new w2l(3);
    public static final w2l g = new w2l(4);
    public static final w2l h = new w2l(6);
    public static final w2l i = new w2l(7);
    public static final /* synthetic */ w2l j = new w2l(9);
    public static final w2l k = new w2l(10);
    public static final w2l l = new w2l(11);
    public static final w2l m = new w2l(12);
    public static final w2l n = new w2l(HttpConstants.CR);
    public static final w2l o = new w2l(14);
    public static final w2l p = new w2l(15);
    public static final w2l q = new w2l(16);
    public static final /* synthetic */ w2l r = new w2l(17);
    public static final w2l t = new w2l(18);
    public static final w2l u = new w2l(19);
    public static final w2l v = new w2l(20);
    public static final /* synthetic */ w2l w = new w2l(21);
    public static final w2l x = new w2l(22);

    public /* synthetic */ w2l(byte b) {
        this.b = b;
    }

    public static udh P0(String str) {
        vch vchVar;
        char cCharAt = str.charAt(0);
        vch[] vchVarArrValues = vch.values();
        int length = vchVarArrValues.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                vchVar = null;
                break;
            }
            vchVar = vchVarArrValues[i2];
            if (vchVar.getDesc().charAt(0) == cCharAt) {
                break;
            }
            i2++;
        }
        if (vchVar != null) {
            return new tdh(vchVar);
        }
        if (cCharAt == 'V') {
            return new tdh(null);
        }
        if (cCharAt == '[') {
            return new rdh(P0(str.substring(1)));
        }
        if (cCharAt == 'L') {
            StringsKt.N(str, ';');
        }
        return new sdh(d6e.g(1, 1, str));
    }

    public static void Q0(y830 y830Var, n12 n12Var) throws Throwable {
        String strF = n12Var.f();
        v1b v1bVar = v1b.REPLACE;
        oh9 oh9Var = new oh9(AreaDownloadWorker.class);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        l0n l0nVar = l0n.CONNECTED;
        l0nVar.getClass();
        ((t930) oh9Var.b).j = new a96(l0nVar, false, false, false, false, -1L, -1L, CollectionsKt.Q0(linkedHashSet));
        HashMap map = new HashMap();
        long j2 = n12Var.d().a;
        map.put("Keys.AreaDownloadWorker.AreaName", n12Var.a);
        map.put("Keys.AreaDownloadWorker.AreaBounds", Long.valueOf(j2));
        map.put("WORKER_CLASS_KEY", "AreaDownloadWorker");
        z58 z58Var = new z58(map);
        z58.e(z58Var);
        ((t930) oh9Var.b).e = z58Var;
        oh9Var.i(n12Var.c());
        String strF2 = n12Var.f();
        Set set = (Set) oh9Var.d;
        set.add(strF2);
        set.add("AreaDownloadWorker");
        y830Var.c(strF, v1bVar, oh9Var.b());
    }

    public static final ArrayList R0(View view) {
        if (qp6.a.contains(w2l.class)) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            ViewGroup viewGroupI = nk20.i(view);
            if (viewGroupI != null) {
                for (View view2 : nk20.b(viewGroupI)) {
                    if (view != view2) {
                        arrayList.addAll(c.U0(view2));
                    }
                }
            }
            return arrayList;
        } catch (Throwable th) {
            qp6.a(w2l.class, th);
            return null;
        }
    }

    public static final ArrayList S0(View view) {
        if (qp6.a.contains(w2l.class)) {
            return null;
        }
        try {
            ArrayList<String> arrayList = new ArrayList();
            arrayList.add(nk20.h(view));
            Object tag = view.getTag();
            if (tag != null) {
                arrayList.add(tag.toString());
            }
            CharSequence contentDescription = view.getContentDescription();
            if (contentDescription != null) {
                arrayList.add(contentDescription.toString());
            }
            try {
                if (view.getId() != -1) {
                    String resourceName = view.getResources().getResourceName(view.getId());
                    resourceName.getClass();
                    Object[] array = new Regex("/").h(0, resourceName).toArray(new String[0]);
                    if (array == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                    }
                    String[] strArr = (String[]) array;
                    if (strArr.length == 2) {
                        arrayList.add(strArr[1]);
                    }
                }
            } catch (Resources.NotFoundException unused) {
            }
            ArrayList arrayList2 = new ArrayList();
            for (String str : arrayList) {
                if (str.length() > 0 && str.length() <= 100) {
                    String lowerCase = str.toLowerCase();
                    lowerCase.getClass();
                    arrayList2.add(lowerCase);
                }
            }
            return arrayList2;
        } catch (Throwable th) {
            qp6.a(w2l.class, th);
            return null;
        }
    }

    public static boolean Y0(gw9 gw9Var) {
        if (gw9Var instanceof ew9) {
            if (((ew9) gw9Var).a == 0) {
                return true;
            }
        } else {
            if (!(gw9Var instanceof fw9)) {
                if (gw9Var == null) {
                    return true;
                }
                k530.a();
                return false;
            }
            if (((fw9) gw9Var).a.length() == 0) {
                return true;
            }
        }
        return false;
    }

    public static final boolean b1(ArrayList arrayList, ArrayList arrayList2) {
        if (!qp6.a.contains(w2l.class)) {
            try {
                arrayList.getClass();
                arrayList2.getClass();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    w2l w2lVar = c;
                    if (!qp6.a.contains(w2lVar)) {
                        try {
                            Iterator it2 = arrayList2.iterator();
                            while (it2.hasNext()) {
                                if (StringsKt.L(str, (String) it2.next(), false)) {
                                    return true;
                                }
                            }
                        } catch (Throwable th) {
                            qp6.a(w2lVar, th);
                        }
                    }
                }
            } catch (Throwable th2) {
                qp6.a(w2l.class, th2);
                return false;
            }
        }
        return false;
    }

    public static String e1(udh udhVar) {
        String desc;
        udhVar.getClass();
        if (udhVar instanceof rdh) {
            return "[".concat(e1(((rdh) udhVar).i));
        }
        if (udhVar instanceof tdh) {
            vch vchVar = ((tdh) udhVar).i;
            return (vchVar == null || (desc = vchVar.getDesc()) == null) ? "V" : desc;
        }
        if (udhVar instanceof sdh) {
            return u.o(new StringBuilder("L"), ((sdh) udhVar).i, ';');
        }
        k530.a();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00f6  */
    public static zzm f1(Context context, nz3 nz3Var) {
        String str;
        String className;
        nz3Var.getClass();
        Bundle bundle = (Bundle) nz3Var.f;
        Set set = (Set) nz3Var.e;
        List listUnmodifiableList = !set.isEmpty() ? Collections.unmodifiableList(new ArrayList(set)) : null;
        y6t y6tVar = ln50.a().b;
        sp50 sp50Var = ua40.f.a;
        Set set2 = (Set) nz3Var.g;
        String strO = sp50.o(context);
        int i2 = 0;
        boolean z = set2.contains(strO) || new ArrayList(y6tVar.a).contains(strO);
        Bundle bundle2 = bundle.getBundle(AdMobAdapter.class.getName());
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            String packageName = applicationContext.getPackageName();
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            while (true) {
                int i3 = i2 + 1;
                if (i3 >= stackTrace.length) {
                    className = null;
                    break;
                }
                StackTraceElement stackTraceElement = stackTrace[i2];
                String className2 = stackTraceElement.getClassName();
                if ("loadAd".equalsIgnoreCase(stackTraceElement.getMethodName()) && (sp50.c.equalsIgnoreCase(className2) || sp50.d.equalsIgnoreCase(className2) || sp50.e.equalsIgnoreCase(className2) || sp50.f.equalsIgnoreCase(className2) || sp50.g.equalsIgnoreCase(className2) || sp50.h.equalsIgnoreCase(className2))) {
                    className = stackTrace[i3].getClassName();
                    break;
                }
                i2 = i3;
            }
            if (packageName != null) {
                StringTokenizer stringTokenizer = new StringTokenizer(packageName, ".");
                StringBuilder sb = new StringBuilder();
                if (stringTokenizer.hasMoreElements()) {
                    sb.append(stringTokenizer.nextToken());
                    for (int i4 = 2; i4 > 0 && stringTokenizer.hasMoreElements(); i4--) {
                        sb.append(".");
                        sb.append(stringTokenizer.nextToken());
                    }
                    packageName = sb.toString();
                }
                if (className == null || className.contains(packageName)) {
                    className = null;
                }
            } else {
                className = null;
            }
            str = className;
        } else {
            str = null;
        }
        return new zzm(8, -1L, bundle2, -1, listUnmodifiableList, z, Math.max(nz3Var.b, -1), false, null, null, null, null, bundle, (Bundle) nz3Var.h, Collections.unmodifiableList(new ArrayList((Set) nz3Var.i)), null, str, nz3Var.c, null, -1, (String) Collections.max(Arrays.asList(null, ""), new yj30((byte) 15)), new ArrayList(nz3Var.a), 60000, null, ln50.a().b.b.getValue(), nz3Var.d);
    }

    @Override // defpackage.su
    public Collection A(x9l x9lVar) {
        x9lVar.getClass();
        return y9a.b;
    }

    @Override // defpackage.n410
    public s210 A0(r210 r210Var, int i2) {
        r210Var.getClass();
        if (r210Var instanceof xcw) {
            return d0f.U((zmh) r210Var, i2);
        }
        if (r210Var instanceof d42) {
            E e2 = ((d42) r210Var).get(i2);
            e2.getClass();
            return (s210) e2;
        }
        StringBuilder sb = new StringBuilder("unknown type argument list type: ");
        sb.append(r210Var);
        ziq.h(sb, ", ", tos.a.b(r210Var.getClass()));
        return null;
    }

    @Override // defpackage.n410
    public /* bridge */ v310 B(z210 z210Var) {
        return d0f.d0(z210Var);
    }

    @Override // defpackage.n410
    public boolean B0(zmh zmhVar) {
        zmhVar.getClass();
        return !Intrinsics.f(d0f.a1(d0(zmhVar)), d0f.a1(E(zmhVar)));
    }

    @Override // defpackage.n410
    public /* bridge */ void C(cut cutVar) {
        d0f.G0(cutVar);
    }

    @Override // defpackage.n410
    public /* bridge */ boolean C0(zmh zmhVar) {
        return d0f.x0(zmhVar);
    }

    @Override // defpackage.n410
    public /* bridge */ int D(z210 z210Var) {
        return d0f.P0(z210Var);
    }

    @Override // defpackage.su
    public Collection D0(ckl cklVar, x9l x9lVar) {
        x9lVar.getClass();
        return y9a.b;
    }

    @Override // defpackage.n410
    public cut E(zmh zmhVar) {
        vcw vcwVarB1;
        zmhVar.getClass();
        zad zadVarY = d0f.y(zmhVar);
        if (zadVarY != null && (vcwVarB1 = d0f.b1(zadVarY)) != null) {
            return vcwVarB1;
        }
        vcw vcwVarZ = d0f.z(zmhVar);
        vcwVarZ.getClass();
        return vcwVarZ;
    }

    @Override // defpackage.su
    public Collection F(x9l x9lVar) {
        return y9a.b;
    }

    @Override // defpackage.zn4
    public /* bridge */ od10 F0(xcw xcwVar, xcw xcwVar2) {
        return d0f.O(this, xcwVar, xcwVar2);
    }

    @Override // defpackage.n410
    public zmh G(ArrayList arrayList) {
        vcw vcwVar;
        int size = arrayList.size();
        if (size == 0) {
            k530.f("Expected some types");
            return null;
        }
        if (size == 1) {
            return (od10) CollectionsKt.w0(arrayList);
        }
        ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
        Iterator it = arrayList.iterator();
        boolean z = false;
        boolean z2 = false;
        while (it.hasNext()) {
            od10 od10Var = (od10) it.next();
            z = z || hzg.D(od10Var);
            if (od10Var instanceof vcw) {
                vcwVar = (vcw) od10Var;
            } else {
                if (!(od10Var instanceof zad)) {
                    k530.a();
                    return null;
                }
                vcwVar = ((zad) od10Var).c;
                z2 = true;
            }
            arrayList2.add(vcwVar);
        }
        if (z) {
            return oua.c(mua.INTERSECTION_OF_ERROR_TYPES, arrayList.toString());
        }
        o310 o310Var = o310.a;
        if (!z2) {
            return o310Var.b(arrayList2);
        }
        ArrayList arrayList3 = new ArrayList(jz4.q(10, arrayList));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList3.add(bb20.O0((od10) it2.next()));
        }
        return isg.A(o310Var.b(arrayList2), o310Var.b(arrayList3));
    }

    public void G0(o7l o7lVar, h62 h62Var, gh5 gh5Var, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(568731657);
        byte b = 2;
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(o7lVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= (i2 & 64) == 0 ? wceVar.h(h62Var) : wceVar.j(h62Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.j(gh5Var) ? 256 : 128;
        }
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            a0t a0tVar = a0t.n;
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = new v3q((byte) 28);
                wceVar.R0(objO0);
            }
            a0tVar.E(yhv.c(o7lVar, false, (Function1) objO0), null, h62Var, szr.K(952285109, wceVar, new zom(gh5Var, b)), wceVar, 28160 | ((i3 << 3) & 896));
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new omg((Object) this, (Object) o7lVar, (Object) h62Var, (b4e) gh5Var, i2, (byte) 28);
        }
    }

    @Override // defpackage.n410
    public /* bridge */ s210 H(zmh zmhVar) {
        return d0f.A(zmhVar);
    }

    public void H0(final o7l o7lVar, h62 h62Var, vfx vfxVar, final Integer num, Integer num2, Integer num3, xx8 xx8Var, final Function0 function0, Function0 function1, rk5 rk5Var, final int i2, final int i3) {
        int i4;
        Integer num4;
        int i5;
        Integer num5;
        int i6;
        int i7;
        final h62 h62Var2;
        final xx8 xx8Var2;
        final Integer num6;
        final Integer num7;
        final vfx vfxVar2;
        final Function0 function2;
        Function0 function3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-252509441);
        int i8 = 4;
        if ((i2 & 6) == 0) {
            i4 = i2 | (wceVar.h(o7lVar) ? 4 : 2);
        } else {
            i4 = i2;
        }
        int i9 = i3 & 2;
        if (i9 != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            i4 |= (i2 & 64) == 0 ? wceVar.h(h62Var) : wceVar.j(h62Var) ? 32 : 16;
        }
        int i10 = i4 | 1794432 | (wceVar.h(num) ? 8388608 : 4194304);
        int i11 = i3 & 256;
        if (i11 != 0) {
            i5 = i10 | 100663296;
            num4 = num2;
        } else {
            num4 = num2;
            i5 = i10 | (wceVar.h(num4) ? 67108864 : 33554432);
        }
        int i12 = i3 & 512;
        if (i12 != 0) {
            i6 = i5 | 805306368;
            num5 = num3;
        } else {
            num5 = num3;
            i6 = i5 | (wceVar.h(num5) ? 536870912 : 268435456);
        }
        int i13 = i3 & 1024;
        if (i13 != 0) {
            i8 = 6;
        } else if (!wceVar.j(xx8Var)) {
            i8 = 2;
        }
        int i14 = i8 | (wceVar.j(function0) ? 32 : 16);
        int i15 = i3 & 4096;
        if (i15 != 0) {
            i7 = i14 | 384;
        } else {
            i7 = i14 | (wceVar.j(function1) ? 256 : 128);
        }
        int i16 = i7 | (wceVar.h(this) ? 2048 : 1024);
        if (wceVar.t0(i6 & 1, ((i6 & 306783379) == 306783378 && (i16 & 1171) == 1170) ? false : true)) {
            h62 h62Var3 = i9 != 0 ? c62.a : h62Var;
            py8 py8Var = py8.d;
            Integer num8 = i11 != 0 ? null : num4;
            Integer num9 = i12 != 0 ? null : num5;
            xx8 xx8Var3 = i13 != 0 ? null : xx8Var;
            if (i15 != 0) {
                Object objO0 = wceVar.o0();
                if (objO0 == qk5.a) {
                    objO0 = new ryp((byte) 18);
                    wceVar.R0(objO0);
                }
                function3 = (Function0) objO0;
            } else {
                function3 = function1;
            }
            G0(o7lVar, h62Var3, szr.K(679032357, wceVar, new dl4(num, num8, num9, xx8Var3, function0, function3)), wceVar, (i6 & 14) | 448 | (i6 & SyslogConstants.LOG_ALERT) | (i16 & 7168));
            h62Var2 = h62Var3;
            vfxVar2 = py8Var;
            num6 = num8;
            num7 = num9;
            xx8Var2 = xx8Var3;
            function2 = function3;
        } else {
            wceVar.w0();
            h62Var2 = h62Var;
            xx8Var2 = xx8Var;
            num6 = num4;
            num7 = num5;
            vfxVar2 = vfxVar;
            function2 = function1;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: uvq
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    this.b.H0(o7lVar, h62Var2, vfxVar2, num, num6, num7, xx8Var2, function0, function2, (rk5) obj, p45.i0(i2 | 1), i3);
                    return Unit.a;
                }
            };
        }
    }

    @Override // defpackage.n410
    public /* bridge */ s210 I(b94 b94Var) {
        return d0f.R0(b94Var);
    }

    public void I0(xvq xvqVar, o7l o7lVar, h62 h62Var, Function2 function2, Function0 function0, Function0 function1, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1318540785);
        int i3 = i2 | (wceVar.h(xvqVar) ? 4 : 2) | (wceVar.h(o7lVar) ? 32 : 16) | (wceVar.j(h62Var) ? 256 : 128) | (wceVar.j(function2) ? 2048 : 1024) | (wceVar.j(function0) ? 16384 : 8192) | (wceVar.j(function1) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar.h(this) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288);
        if (wceVar.t0(i3 & 1, (599187 & i3) != 599186)) {
            int i4 = i3 >> 3;
            G0(o7lVar, h62Var, szr.K(-1981098455, wceVar, new kzh((Object) xvqVar, (Object) function2, (Object) function0, (Object) function1, (byte) 25)), wceVar, ((i3 >> 9) & 7168) | (i4 & SyslogConstants.LOG_ALERT) | (i4 & 14) | 448);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yf((Object) this, (Object) xvqVar, o7lVar, (Object) h62Var, (Object) function2, (Object) function0, (Object) function1, i2, (byte) 15);
        }
    }

    @Override // defpackage.n410
    public /* bridge */ v310 J(z210 z210Var, int i2) {
        return d0f.Y(z210Var, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13, types: [int] */
    /* JADX WARN: Type inference failed for: r2v27 */
    public void J0(cpt cptVar, o7l o7lVar, rk5 rk5Var, int i2) {
        o7l o7lVar2;
        l7l l7lVar;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1777244741);
        int i3 = (i2 & 6) == 0 ? i2 | ((i2 & 8) == 0 ? wceVar.h(cptVar) : wceVar.j(cptVar) ? 4 : 2) : i2;
        if ((i2 & 48) == 0) {
            o7lVar2 = o7lVar;
            i3 |= wceVar.h(o7lVar2) ? 32 : 16;
        } else {
            o7lVar2 = o7lVar;
        }
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            gh5 gh5VarK = szr.K(834924977, wceVar, new pqg((Object) cptVar, (byte) 29));
            gh5 gh5VarK2 = szr.K(-1346680717, wceVar, new f8q(cptVar, (byte) 28));
            double d2 = cptVar.a;
            int iFloor = (int) Math.floor(d2);
            int iCeil = (int) (5.0d - Math.ceil(d2));
            boolean zEquals = Double.valueOf(d2 % 1.0d).equals(Double.valueOf(0.0d));
            boolean z = cptVar.b == ept.Half && !zEquals;
            o7l o7lVarB = u2j.B(e78.w(o7lVar2), new dpt("rating_" + d2), wceVar, 0);
            idu iduVarA = hdu.a(al6.b, jy9.l, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarB);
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
            wceVar.F0(-890809568);
            int i4 = 0;
            while (true) {
                l7lVar = l7l.b;
                if (i4 >= iFloor) {
                    break;
                }
                gh5VarK.invoke(l7lVar, wceVar, 54);
                i4++;
            }
            boolean z2 = false;
            wceVar.w(false);
            if (z) {
                wceVar.F0(-1845189941);
                mok mokVarC = rj3.c(jy9.c, false);
                int iHashCode2 = Long.hashCode(wceVar.T);
                q2q q2qVarP2 = wceVar.p();
                o7l o7lVarF2 = e78.F(wceVar, l7lVar);
                jk5.j0.getClass();
                vuh vuhVar2 = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar2);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, mokVarC, ik5.g);
                h7z.f(wceVar, q2qVarP2, ik5.f);
                h7z.b(wceVar, Integer.valueOf(iHashCode2), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF2, ik5.d);
                gh5VarK2.invoke(wceVar, 6);
                gh5VarK.invoke(hzg.i(l7lVar, new u0g((byte) 2)), wceVar, 48);
                wceVar.w(true);
                z2 = false;
                wceVar.w(false);
            } else if (zEquals) {
                wceVar.F0(-1844968725);
                wceVar.w(false);
            } else {
                wceVar.F0(-1845011009);
                gh5VarK2.invoke(wceVar, 6);
                wceVar.w(false);
            }
            wceVar.F0(-890798599);
            for (?? r2 = z2; r2 < iCeil; r2++) {
                gh5VarK2.invoke(wceVar, 6);
            }
            wceVar.w(z2);
            cptVar.f.invoke(kdu.a, wceVar, 6);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new let((byte) 2, i2, o7lVar2, (Object) this, (Object) cptVar);
        }
    }

    @Override // defpackage.n410
    public boolean K(zmh zmhVar) {
        zmhVar.getClass();
        return zmhVar instanceof y6n;
    }

    public void K0(Function0 function0, Function0 function1, Function0 function2, rk5 rk5Var, int i2) {
        function0.getClass();
        function1.getClass();
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2007526145);
        int i3 = i2 | (wceVar.j(function0) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16) | (wceVar.j(function2) ? 256 : 128);
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            ss4.i.a(new bpy(R.string.custom_route_delete_segment_dialog_title), new tb60(new bpy(R.string.delete), function0), new tb60(new bpy(R.string.keep), function1), null, null, new bpy(R.string.custom_route_delete_segment_dialog_description), null, function2, null, null, wceVar, (i3 << 15) & 29360128, 0, 856);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new hu7(this, function0, function1, function2, i2, (byte) 0);
        }
    }

    @Override // defpackage.n410
    public /* bridge */ void L(cut cutVar) {
        d0f.H0(cutVar);
    }

    public void L0(Function0 function0, Function0 function1, Function0 function2, rk5 rk5Var, int i2) {
        function0.getClass();
        function1.getClass();
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(854962514);
        int i3 = i2 | (wceVar.j(function0) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16) | (wceVar.j(function2) ? 256 : 128);
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            ss4.i.a(new bpy(R.string.custom_routes_discard_route_dialog_title), new tb60(new bpy(R.string.custom_routes_discard_route_dialog_leave_cta), function0), new tb60(new bpy(R.string.custom_routes_discard_route_dialog_cancel_cta), function1), null, null, new bpy(R.string.custom_routes_discard_route_dialog_description), null, function2, null, null, wceVar, (i3 << 15) & 29360128, 0, 856);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new hu7(this, function0, function1, function2, i2, (byte) 1);
        }
    }

    @Override // defpackage.uq3
    public Object M(byte[] bArr) {
        return new ByteArrayInputStream(bArr);
    }

    public void M0(final tfg tfgVar, final int i2, final int i3, final float f2, final float f3, final float f4, final long j2, final long j3, rk5 rk5Var, final int i4) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(210312488);
        int i5 = i4 | (wceVar.h(tfgVar) ? 4 : 2) | (wceVar.f(i2) ? 32 : 16) | (wceVar.f(i3) ? 256 : 128) | (wceVar.e(f2) ? 2048 : 1024) | (wceVar.e(f3) ? 16384 : 8192) | (wceVar.e(f4) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar.g(j2) ? 1048576 : 524288) | (wceVar.g(j3) ? 8388608 : 4194304);
        if (wceVar.t0(i5 & 1, (4793491 & i5) != 4793490)) {
            final float fG0 = ln1.G0(f4, wceVar);
            o7l o7lVarR = phw.r(phw.g(l7l.b, ln1.s0(wceVar, i2)), ln1.r0(Math.max(fG0, 2.0f * (f3 + f2)), wceVar));
            boolean zE = ((i5 & 14) == 4) | ((i5 & 896) == 256) | ((3670016 & i5) == 1048576) | wceVar.e(fG0) | ((29360128 & i5) == 8388608) | ((i5 & 7168) == 2048) | ((i5 & 57344) == 16384);
            Object objO0 = wceVar.o0();
            if (zE || objO0 == qk5.a) {
                objO0 = new Function1() { // from class: i0v
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        yr9 yr9Var = (yr9) obj;
                        yr9Var.getClass();
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (yr9Var.e() >> 32)) / 2.0f;
                        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
                        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (yr9Var.e() & 4294967295L)))) & 4294967295L);
                        long j4 = j2;
                        yr9.O0(yr9Var, j4, jFloatToRawIntBits, jFloatToRawIntBits2, fG0, 0, null, 496);
                        float fIntBitsToFloat2 = i3 - Float.intBitsToFloat((int) (yr9Var.e() & 4294967295L));
                        Iterator it = tfgVar.b.iterator();
                        while (it.hasNext()) {
                            long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (((q0v) it.next()).e & 4294967295L)) - fIntBitsToFloat2)) & 4294967295L);
                            float f5 = f2;
                            yr9.J0(yr9Var, j3, f5 + f3, jFloatToRawIntBits3, 0.0f, null, SyslogConstants.LOG_CLOCK);
                            yr9.J0(yr9Var, j4, f5, jFloatToRawIntBits3, 0.0f, null, SyslogConstants.LOG_CLOCK);
                        }
                        return Unit.a;
                    }
                };
                wceVar.R0(objO0);
            }
            o41.a(0, wceVar, o7lVarR, (Function1) objO0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2(tfgVar, i2, i3, f2, f3, f4, j2, j3, i4) { // from class: j0v
                public final /* synthetic */ tfg c;
                public final /* synthetic */ int d;
                public final /* synthetic */ int e;
                public final /* synthetic */ float f;
                public final /* synthetic */ float g;
                public final /* synthetic */ float h;
                public final /* synthetic */ long i;
                public final /* synthetic */ long j;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(100663297);
                    this.b.M0(this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, (rk5) obj, iI0);
                    return Unit.a;
                }
            };
        }
    }

    @Override // defpackage.n410
    public /* bridge */ cut N(zmh zmhVar) {
        return d0f.z(zmhVar);
    }

    public void N0(gh5 gh5Var, Function1 function1, Function1 function2, long j2, rk5 rk5Var, int i2) {
        int i3;
        Function1 function3;
        long j3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1631512402);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.j(gh5Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        int i4 = i3 | 48;
        if ((i2 & 384) == 0) {
            i4 |= wceVar.j(function2) ? 256 : 128;
        }
        int i5 = i4 | 3072;
        byte b = 0;
        if (wceVar.t0(i5 & 1, (i5 & 1171) != 1170)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new bek((byte) 16);
                wceVar.R0(objO0);
            }
            Function1 function4 = (Function1) objO0;
            j39 j39Var = (j39) wceVar.n(lm5.h);
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = b.d(new dok(0, 0), vlf.t);
                wceVar.R0(objO1);
            }
            uhl uhlVar = (uhl) objO1;
            Unit unit = Unit.a;
            boolean zH = ((i5 & 896) == 256) | ((i5 & 7168) == 2048) | wceVar.h(j39Var) | ((i5 & SyslogConstants.LOG_ALERT) == 32);
            Object objO2 = wceVar.o0();
            if (zH || objO2 == pk5Var) {
                objO2 = new unf(uhlVar, function2, j39Var, function4, (Continuation) null);
                wceVar.R0(objO2);
            }
            isg.k(wceVar, unit, (Function2) objO2);
            boolean z = (i5 & 14) == 4;
            Object objO3 = wceVar.o0();
            if (z || objO3 == pk5Var) {
                objO3 = new aok(gh5Var, uhlVar, b);
                wceVar.R0(objO3);
            }
            jq6.k(null, (Function2) objO3, wceVar, 0, 1);
            j3 = 25;
            function3 = function4;
        } else {
            wceVar.w0();
            function3 = function1;
            j3 = j2;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new oq4(this, gh5Var, function3, function2, j3, i2);
        }
    }

    @Override // defpackage.n410
    public /* bridge */ boolean O(z210 z210Var) {
        return d0f.z0(z210Var);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0053  */
    /* JADX WARN: Code duplicated, block: B:31:0x0056  */
    /* JADX WARN: Code duplicated, block: B:34:0x005f  */
    /* JADX WARN: Code duplicated, block: B:35:0x0061  */
    /* JADX WARN: Code duplicated, block: B:38:0x006a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x006c  */
    /* JADX WARN: Code duplicated, block: B:40:0x0070  */
    /* JADX WARN: Code duplicated, block: B:42:0x008b  */
    /* JADX WARN: Code duplicated, block: B:45:0x0097  */
    /* JADX WARN: Code duplicated, block: B:47:? A[RETURN, SYNTHETIC] */
    public void O0(final double d2, final o7l o7lVar, float f2, y3e y3eVar, rk5 rk5Var, final int i2, final int i3) {
        int i4;
        float f3;
        int i5;
        int i6;
        boolean z;
        final y3e y3eVar2;
        final float f4;
        f6s f6sVarE;
        float f5;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(108334156);
        if ((i2 & 6) == 0) {
            i4 = (wceVar.d(d2) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= wceVar.h(o7lVar) ? 32 : 16;
        }
        int i7 = i3 & 4;
        if (i7 == 0) {
            if ((i2 & 384) == 0) {
                f3 = f2;
                i4 |= wceVar.e(f3) ? 256 : 128;
            }
            int i8 = i4 | 3072;
            if (wceVar.h(this)) {
                i5 = 16384;
            } else {
                i5 = 8192;
            }
            i6 = i8 | i5;
            if ((i6 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i6 & 1, z)) {
                if (i7 != 0) {
                    f5 = 24.0f;
                } else {
                    f5 = f3;
                }
                gh5 gh5Var = oy2.e;
                J0(new cpt(d2, null, f5, gh5Var, 14), o7lVar, wceVar, ((i6 >> 6) & 896) | (i6 & SyslogConstants.LOG_ALERT) | 8);
                f4 = f5;
                y3eVar2 = gh5Var;
            } else {
                wceVar.w0();
                y3eVar2 = y3eVar;
                f4 = f3;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: bpt
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        this.b.O0(d2, o7lVar, f4, y3eVar2, (rk5) obj, p45.i0(i2 | 1), i3);
                        return Unit.a;
                    }
                };
            }
        }
        i4 |= 384;
        f3 = f2;
        int i9 = i4 | 3072;
        if (wceVar.h(this)) {
            i5 = 16384;
        } else {
            i5 = 8192;
        }
        i6 = i9 | i5;
        if ((i6 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar.t0(i6 & 1, z)) {
            if (i7 != 0) {
                f5 = 24.0f;
            } else {
                f5 = f3;
            }
            gh5 gh5Var2 = oy2.e;
            J0(new cpt(d2, null, f5, gh5Var2, 14), o7lVar, wceVar, ((i6 >> 6) & 896) | (i6 & SyslogConstants.LOG_ALERT) | 8);
            f4 = f5;
            y3eVar2 = gh5Var2;
        } else {
            wceVar.w0();
            y3eVar2 = y3eVar;
            f4 = f3;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: bpt
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    this.b.O0(d2, o7lVar, f4, y3eVar2, (rk5) obj, p45.i0(i2 | 1), i3);
                    return Unit.a;
                }
            };
        }
    }

    @Override // defpackage.n410
    public /* bridge */ boolean P(z210 z210Var) {
        return d0f.p0(z210Var);
    }

    @Override // defpackage.tl6
    public Object Q(Object obj) {
        pbt pbtVar = (pbt) obj;
        try {
            fm3 fm3Var = new fm3();
            pbtVar.source().D0(fm3Var);
            return pbt.create(pbtVar.contentType(), pbtVar.contentLength(), fm3Var);
        } finally {
            pbtVar.close();
        }
    }

    @Override // defpackage.n410
    public /* bridge */ s210 R(zmh zmhVar, int i2) {
        return d0f.U(zmhVar, i2);
    }

    @Override // defpackage.n410
    public /* bridge */ r210 S(cut cutVar) {
        return d0f.v(cutVar);
    }

    @Override // defpackage.n410
    public /* bridge */ boolean T(zmh zmhVar) {
        return d0f.A0(zmhVar);
    }

    public Locale T0() {
        Locale locale = Resources.getSystem().getConfiguration().getLocales().get(0);
        locale.getClass();
        return locale;
    }

    @Override // defpackage.n410
    public /* bridge */ zmh U(zmh zmhVar) {
        return d0f.c1(this, zmhVar);
    }

    public ArrayList U0(View view) {
        if (qp6.a.contains(this)) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            if (view instanceof EditText) {
                return arrayList;
            }
            if (view instanceof TextView) {
                String string = ((TextView) view).getText().toString();
                if (string.length() > 0 && string.length() < 100) {
                    String lowerCase = string.toLowerCase();
                    lowerCase.getClass();
                    arrayList.add(lowerCase);
                    return arrayList;
                }
            } else {
                Iterator it = nk20.b(view).iterator();
                while (it.hasNext()) {
                    arrayList.addAll(U0((View) it.next()));
                }
            }
            return arrayList;
        } catch (Throwable th) {
            qp6.a(this, th);
            return null;
        }
    }

    @Override // defpackage.n410
    public /* bridge */ boolean V(zmh zmhVar) {
        return d0f.r0(zmhVar);
    }

    public void V0(int i2, rk5 rk5Var, tfg tfgVar, o7l o7lVar, Function1 function1) {
        int i3;
        o7l o7lVar2;
        tfgVar.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1825721095);
        if ((i2 & 6) == 0) {
            i3 = i2 | (wceVar.h(tfgVar) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.j(function1) ? 32 : 16;
        }
        int i4 = i3 | 384;
        if (wceVar.t0(i4 & 1, (i4 & 147) != 146)) {
            e1i e1iVarA = h1i.a(0, 0, wceVar, 3);
            float f2 = tfgVar.b.size() > 1 ? 0.95f : 1.0f;
            zfx.b.getClass();
            j42 j42Var = new j42(y29.C, true, new b31((byte) 25));
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            float f3 = y29.D;
            o7l o7lVarJ0 = ut3.J0(o7lVarE, 0.0f, 0.0f, 0.0f, f3, 7);
            hpw hpwVarW = oy2.W(e1iVarA, wceVar, 0);
            cso csoVarM = ut3.M(2, f3, 0.0f);
            boolean zE = ((i4 & 14) == 4) | ((i4 & SyslogConstants.LOG_ALERT) == 32) | wceVar.e(f2);
            Object objO0 = wceVar.o0();
            if (zE || objO0 == qk5.a) {
                objO0 = new f51(tfgVar, function1, f2);
                wceVar.R0(objO0);
            }
            p45.f(o7lVarJ0, e1iVarA, csoVarM, j42Var, null, hpwVarW, false, null, (Function1) objO0, wceVar, 0, 424);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new omg((Object) this, (Object) tfgVar, (Object) function1, (Object) o7lVar2, i2, (byte) 18);
        }
    }

    @Override // defpackage.n410
    public /* bridge */ boolean W(v310 v310Var, z210 z210Var) {
        return d0f.j0(v310Var, z210Var);
    }

    public void W0(final tfg tfgVar, final hai haiVar, final jai jaiVar, final o7l o7lVar, final tfg tfgVar2, final tfg tfgVar3, lai laiVar, final zb30 zb30Var, udt udtVar, final tfg tfgVar4, final tfg tfgVar5, final fbi fbiVar, final d0v d0vVar, y3e y3eVar, final y3e y3eVar2, rk5 rk5Var, final int i2, final int i3) {
        int i4;
        int i5;
        final lai laiVar2;
        final udt udtVar2;
        final y3e y3eVar3;
        lai laiVar3;
        y3e y3eVar4;
        int i6;
        udt udtVar3;
        tfgVar.getClass();
        haiVar.getClass();
        jaiVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-699259990);
        if ((i2 & 6) == 0) {
            i4 = (wceVar.h(tfgVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= wceVar.h(haiVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= wceVar.h(jaiVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= wceVar.h(o7lVar) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= wceVar.h(tfgVar2) ? 16384 : 8192;
        }
        int i7 = i2 & 196608;
        int i8 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        if (i7 == 0) {
            i4 |= wceVar.h(tfgVar3) ? 131072 : 65536;
        }
        if ((i2 & 1572864) == 0) {
            i4 |= 524288;
        }
        if ((i2 & 12582912) == 0) {
            i4 |= wceVar.h(zb30Var) ? 8388608 : 4194304;
        }
        int i9 = i4 | 100663296;
        if ((i2 & 805306368) == 0) {
            i9 |= wceVar.h(tfgVar4) ? 536870912 : 268435456;
        }
        if ((i3 & 6) == 0) {
            i5 = i3 | (wceVar.h(tfgVar5) ? 4 : 2);
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= wceVar.h(fbiVar) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= wceVar.h(d0vVar) ? 256 : 128;
        }
        int i10 = i5 | 3072;
        if ((i3 & 24576) == 0) {
            i10 |= wceVar.j(y3eVar2) ? 16384 : 8192;
        }
        if ((i3 & 196608) == 0) {
            if (wceVar.h(this)) {
                i8 = 131072;
            }
            i10 |= i8;
        }
        int i11 = i10;
        if (wceVar.t0(i9 & 1, ((306783379 & i9) == 306783378 && (i11 & 74899) == 74898) ? false : true)) {
            wceVar.y0();
            if ((i2 & 1) == 0 || wceVar.R()) {
                laiVar3 = lai.d;
                udt udtVar4 = tdt.a;
                y3eVar4 = b0f.h;
                i6 = i9 & (-3670017);
                udtVar3 = udtVar4;
            } else {
                wceVar.w0();
                int i12 = i9 & (-3670017);
                udtVar3 = udtVar;
                y3eVar4 = y3eVar;
                i6 = i12;
                laiVar3 = laiVar;
            }
            wceVar.x();
            lai laiVar4 = laiVar3;
            udt udtVar5 = udtVar3;
            int i13 = i6;
            int i14 = i13 & 8176;
            int i15 = i13 >> 9;
            int i16 = (i15 & 3670016) | i14 | (57344 & i15) | (458752 & i15);
            int i17 = i11 << 21;
            y3e y3eVar5 = y3eVar4;
            X0(isg.G(new mai(tfgVar, new iai(haiVar.b, haiVar.f, haiVar.d, haiVar.e), tfgVar2, tfgVar3, laiVar4)), haiVar, jaiVar, o7lVar, zb30Var, udtVar5, tfgVar4, tfgVar5, fbiVar, d0vVar, y3eVar5, y3eVar2, wceVar, i16 | (29360128 & i17) | (234881024 & i17) | (i17 & 1879048192), (i11 >> 9) & 1022, 0);
            udtVar2 = udtVar5;
            y3eVar3 = y3eVar5;
            laiVar2 = laiVar4;
        } else {
            wceVar.w0();
            laiVar2 = laiVar;
            udtVar2 = udtVar;
            y3eVar3 = y3eVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: g0v
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(i2 | 1);
                    int iI1 = p45.i0(i3);
                    this.b.W0(tfgVar, haiVar, jaiVar, o7lVar, tfgVar2, tfgVar3, laiVar2, zb30Var, udtVar2, tfgVar4, tfgVar5, fbiVar, d0vVar, y3eVar3, y3eVar2, (rk5) obj, iI0, iI1);
                    return Unit.a;
                }
            };
        }
    }

    @Override // defpackage.n410
    public /* bridge */ int X(zmh zmhVar) {
        return d0f.u(zmhVar);
    }

    /* JADX WARN: Code duplicated, block: B:195:0x02cc A[PHI: r7
  0x02cc: PHI (r7v34 tfg) = (r7v30 tfg), (r7v35 tfg) binds: [B:194:0x02ca, B:190:0x02c3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:199:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:200:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:211:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:212:0x0301  */
    /* JADX WARN: Code duplicated, block: B:215:0x030a  */
    /* JADX WARN: Code duplicated, block: B:216:0x030d  */
    /* JADX WARN: Code duplicated, block: B:220:0x031d  */
    /* JADX WARN: Code duplicated, block: B:226:0x0335  */
    public void X0(final tfg tfgVar, final hai haiVar, final jai jaiVar, final o7l o7lVar, final zb30 zb30Var, udt udtVar, final tfg tfgVar2, final tfg tfgVar3, final fbi fbiVar, final d0v d0vVar, y3e y3eVar, final y3e y3eVar2, rk5 rk5Var, final int i2, final int i3, final int i4) {
        int i5;
        final udt udtVar2;
        int i6;
        wce wceVar;
        final y3e y3eVar3;
        udt udtVar3;
        y3e y3eVar4;
        tfg tfgVar4;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean zJ;
        Object objO0;
        final udt udtVar4;
        vlf vlfVar = vlf.t;
        haiVar.getClass();
        jaiVar.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1124063622);
        if ((i2 & 6) == 0) {
            i5 = (wceVar2.h(tfgVar) ? 4 : 2) | i2;
        } else {
            i5 = i2;
        }
        if ((i2 & 48) == 0) {
            i5 |= wceVar2.h(haiVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i5 |= wceVar2.h(jaiVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i5 |= wceVar2.h(o7lVar) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i5 |= wceVar2.h(zb30Var) ? 16384 : 8192;
        }
        int i7 = i4 & 32;
        if (i7 != 0) {
            i5 |= 196608;
            udtVar2 = udtVar;
        } else {
            udtVar2 = udtVar;
            if ((i2 & 196608) == 0) {
                i5 |= wceVar2.h(udtVar2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
            }
        }
        if ((i2 & 1572864) == 0) {
            i5 |= wceVar2.h(tfgVar2) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i5 |= wceVar2.h(tfgVar3) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i5 |= wceVar2.h(fbiVar) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            i5 |= wceVar2.h(d0vVar) ? 536870912 : 268435456;
        }
        int i8 = i4 & 1024;
        if (i8 != 0) {
            i6 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i6 = i3 | (wceVar2.j(y3eVar) ? 4 : 2);
        } else {
            i6 = i3;
        }
        if ((i3 & 48) == 0) {
            i6 |= wceVar2.j(y3eVar2) ? 32 : 16;
        }
        int i9 = i6;
        if (wceVar2.t0(i5 & 1, ((i5 & 306783379) == 306783378 && (i9 & 19) == 18) ? false : true)) {
            wceVar2.y0();
            if ((i2 & 1) == 0 || wceVar2.R()) {
                udtVar3 = i7 != 0 ? tdt.a : udtVar2;
                y3eVar4 = i8 != 0 ? b0f.i : y3eVar;
            } else {
                wceVar2.w0();
                y3eVar4 = y3eVar;
                udtVar3 = udtVar2;
            }
            wceVar2.x();
            Object objO1 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (objO1 == pk5Var) {
                objO1 = b.d(null, vlfVar);
                wceVar2.R0(objO1);
            }
            uhl uhlVar = (uhl) objO1;
            float fG0 = ln1.G0(jaiVar.c, wceVar2);
            float fG1 = ln1.G0(jaiVar.d, wceVar2);
            udt udtVar5 = udtVar3;
            Object objO2 = wceVar2.o0();
            if (objO2 == pk5Var) {
                objO2 = cn3.a(fG0);
                wceVar2.R0(objO2);
            }
            final hb1 hb1Var = (hb1) objO2;
            final y3e y3eVar5 = y3eVar4;
            int i10 = (i5 & 234881024) ^ 100663296;
            boolean z5 = (i10 > 67108864 && wceVar2.h(fbiVar)) || (i5 & 100663296) == 67108864;
            Object objO3 = wceVar2.o0();
            if (z5 || objO3 == pk5Var) {
                objO3 = new wbe(fbiVar, uhlVar, null, (byte) 2);
                wceVar2.R0(objO3);
            }
            isg.k(wceVar2, fbiVar, (Function2) objO3);
            boolean zJ2 = ((i10 > 67108864 && wceVar2.h(fbiVar)) || (i5 & 100663296) == 67108864) | wceVar2.j(hb1Var) | wceVar2.e(fG1) | wceVar2.e(fG0);
            Object objO4 = wceVar2.o0();
            if (zJ2 || objO4 == pk5Var) {
                objO4 = new cbi(fbiVar, hb1Var, fG1, fG0, null, (byte) 1);
                wceVar2.R0(objO4);
            }
            isg.k(wceVar2, fbiVar, (Function2) objO4);
            final int iB = (int) (((i2i) ((e430) wceVar2.n(lm5.u))).b() >> 32);
            final ip9 ip9VarA = fbiVar.a(wceVar2);
            tfg tfgVar5 = (tfg) uhlVar.getValue();
            if (tfgVar5 == null || tfgVar5.b.isEmpty()) {
                tfgVar5 = null;
            }
            Object objO5 = wceVar2.o0();
            if (objO5 == pk5Var) {
                objO5 = b.d(null, vlfVar);
                wceVar2.R0(objO5);
            }
            final uhl uhlVar2 = (uhl) objO5;
            Object objO6 = wceVar2.o0();
            if (objO6 == pk5Var) {
                objO6 = new hip(uhlVar2, (byte) 26);
                wceVar2.R0(objO6);
            }
            o7l o7lVarR = nh60.r(o7lVar, (Function1) objO6);
            boolean z6 = ((i5 & 14) == 4) | ((i5 & SyslogConstants.LOG_ALERT) == 32) | ((((57344 & i5) ^ 24576) > 16384 && wceVar2.h(zb30Var)) || (i5 & 24576) == 16384) | ((458752 & i5) == 131072) | ((((3670016 & i5) ^ 1572864) > 1048576 && wceVar2.h(tfgVar2)) || (i5 & 1572864) == 1048576);
            if (((29360128 & i5) ^ 12582912) > 8388608) {
                tfgVar4 = tfgVar3;
                if (wceVar2.h(tfgVar4)) {
                    z = true;
                }
                boolean z7 = z | z6;
                if ((i9 & 14) == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean zH = z7 | z2 | ((i10 <= 67108864 && wceVar2.h(fbiVar)) || (i5 & 100663296) == 67108864) | wceVar2.h(tfgVar5) | wceVar2.h(ip9VarA);
                if ((i9 & SyslogConstants.LOG_ALERT) == 32) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean z8 = zH | z3;
                if ((1879048192 & i5) == 536870912) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                zJ = z8 | z4 | wceVar2.j(hb1Var) | ((i5 & 896) == 256) | wceVar2.f(iB);
                objO0 = wceVar2.o0();
                if (!zJ || objO0 == pk5Var) {
                    final tfg tfgVar6 = tfgVar5;
                    final tfg tfgVar7 = tfgVar4;
                    udtVar4 = udtVar5;
                    Function2 function2 = new Function2() { // from class: e0v
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Object obj3;
                            jdq jdqVarS;
                            fhx fhxVar = (fhx) obj;
                            b96 b96Var = (b96) obj2;
                            fhxVar.getClass();
                            final jdq jdqVarS2 = ((znk) fhxVar.j(k0v.Graph, new gh5(true, 546246407, new ff(tfgVar, haiVar, zb30Var, udtVar4, tfgVar2, tfgVar7, y3eVar5, fbiVar, (byte) 9))).get(0)).S(b96Var.a);
                            final cls clsVar = new cls();
                            final cls clsVar2 = new cls();
                            final cls clsVar3 = new cls();
                            final els elsVar = new els();
                            final els elsVar2 = new els();
                            tfg tfgVar8 = tfgVar6;
                            final ip9 ip9Var = ip9VarA;
                            if (tfgVar8 != null && ip9Var != null) {
                                y3e y3eVar6 = y3eVar2;
                                if (y3eVar6 != null) {
                                    obj3 = null;
                                    jdqVarS = ((znk) fhxVar.j(k0v.Tooltip, new gh5(true, 15044962, new zai(y3eVar6, tfgVar8, (byte) 2))).get(0)).S(e96.b(0, 0, 0, 0, 15));
                                } else {
                                    obj3 = null;
                                    jdqVarS = null;
                                }
                                elsVar.b = jdqVarS;
                                int i11 = jdqVarS != null ? jdqVarS.c : 0;
                                guh guhVar = (guh) uhlVar2.getValue();
                                float fIntBitsToFloat = guhVar != null ? Float.intBitsToFloat((int) (guhVar.V(0L) & 4294967295L)) : 0.0f;
                                if (!(d0vVar instanceof d0v)) {
                                    k530.a();
                                    return obj3;
                                }
                                float f2 = fIntBitsToFloat - 0.0f;
                                int i12 = -i11;
                                int i13 = -((int) (f2 < 0.0f ? 0.0f : f2));
                                if (i12 < i13) {
                                    i12 = i13;
                                }
                                clsVar2.b = i12;
                                int i14 = i11;
                                int iN = fhxVar.N(ip9.a(ip9Var.a));
                                int i15 = iN - (i12 + i11);
                                int i16 = i15 < 0 ? 0 : i15;
                                elsVar2.b = ((znk) fhxVar.j(k0v.IndicatorLine, new gh5(true, 2090641440, new nw2(tfgVar8, i16, iN, hb1Var, jaiVar))).get(0)).S(b96.a(b96Var.a, 0, 0, 0, i16 + i14, 2));
                                clsVar.b = ((jdq) elsVar.b) != null ? (int) (Float.intBitsToFloat((int) (((q0v) CollectionsKt.U(tfgVar8)).e >> 32)) - (((jdq) elsVar.b).b / 2.0f)) : 0;
                                clsVar3.b = (int) (Float.intBitsToFloat((int) (((q0v) CollectionsKt.U(tfgVar8)).e >> 32)) - (((jdq) elsVar2.b).b / 2.0f));
                            }
                            int i17 = jdqVarS2.b;
                            int i18 = jdqVarS2.c;
                            final int i19 = iB;
                            return ook.w0(fhxVar, i17, i18, new Function1() { // from class: h0v
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj4) {
                                    idq idqVar = (idq) obj4;
                                    idqVar.getClass();
                                    idqVar.h(jdqVarS2, 0, 0, 0.0f);
                                    jdq jdqVar = (jdq) elsVar2.b;
                                    if (jdqVar != null) {
                                        int i20 = clsVar3.b;
                                        ip9 ip9Var2 = ip9Var;
                                        idqVar.h(jdqVar, i20, ip9Var2 != null ? idqVar.N(ip9.a(ip9Var2.a)) - jdqVar.c : 0, 0.0f);
                                    }
                                    jdq jdqVar2 = (jdq) elsVar.b;
                                    if (jdqVar2 != null) {
                                        guh guhVarC = idqVar.c();
                                        int iIntBitsToFloat = (int) (guhVarC != null ? Float.intBitsToFloat((int) (guhVarC.V(0L) >> 32)) : 0.0f);
                                        idqVar.h(jdqVar2, ixr.d(clsVar.b, -iIntBitsToFloat, (i19 - iIntBitsToFloat) - jdqVar2.b), clsVar2.b, 0.0f);
                                    }
                                    return Unit.a;
                                }
                            });
                        }
                    };
                    wceVar = wceVar2;
                    wceVar.R0(function2);
                    objO0 = function2;
                } else {
                    udtVar4 = udtVar5;
                    wceVar = wceVar2;
                }
                jq6.k(o7lVarR, (Function2) objO0, wceVar, 0, 0);
                udtVar2 = udtVar4;
                y3eVar3 = y3eVar5;
            } else {
                tfgVar4 = tfgVar3;
            }
            if ((i5 & 12582912) == 8388608) {
                z = true;
            } else {
                z = false;
            }
            boolean z9 = z | z6;
            if ((i9 & 14) == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean zH2 = z9 | z2 | ((i10 <= 67108864 && wceVar2.h(fbiVar)) || (i5 & 100663296) == 67108864) | wceVar2.h(tfgVar5) | wceVar2.h(ip9VarA);
            if ((i9 & SyslogConstants.LOG_ALERT) == 32) {
                z3 = true;
            } else {
                z3 = false;
            }
            boolean z10 = zH2 | z3;
            if ((1879048192 & i5) == 536870912) {
                z4 = true;
            } else {
                z4 = false;
            }
            zJ = z10 | z4 | wceVar2.j(hb1Var) | ((i5 & 896) == 256) | wceVar2.f(iB);
            objO0 = wceVar2.o0();
            if (zJ) {
                final tfg tfgVar8 = tfgVar5;
                final tfg tfgVar9 = tfgVar4;
                udtVar4 = udtVar5;
                Function2 function3 = new Function2() { // from class: e0v
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Object obj3;
                        jdq jdqVarS;
                        fhx fhxVar = (fhx) obj;
                        b96 b96Var = (b96) obj2;
                        fhxVar.getClass();
                        final jdq jdqVarS2 = ((znk) fhxVar.j(k0v.Graph, new gh5(true, 546246407, new ff(tfgVar, haiVar, zb30Var, udtVar4, tfgVar2, tfgVar9, y3eVar5, fbiVar, (byte) 9))).get(0)).S(b96Var.a);
                        final cls clsVar = new cls();
                        final cls clsVar2 = new cls();
                        final cls clsVar3 = new cls();
                        final els elsVar = new els();
                        final els elsVar2 = new els();
                        tfg tfgVar10 = tfgVar8;
                        final ip9 ip9Var = ip9VarA;
                        if (tfgVar10 != null && ip9Var != null) {
                            y3e y3eVar6 = y3eVar2;
                            if (y3eVar6 != null) {
                                obj3 = null;
                                jdqVarS = ((znk) fhxVar.j(k0v.Tooltip, new gh5(true, 15044962, new zai(y3eVar6, tfgVar10, (byte) 2))).get(0)).S(e96.b(0, 0, 0, 0, 15));
                            } else {
                                obj3 = null;
                                jdqVarS = null;
                            }
                            elsVar.b = jdqVarS;
                            int i11 = jdqVarS != null ? jdqVarS.c : 0;
                            guh guhVar = (guh) uhlVar2.getValue();
                            float fIntBitsToFloat = guhVar != null ? Float.intBitsToFloat((int) (guhVar.V(0L) & 4294967295L)) : 0.0f;
                            if (!(d0vVar instanceof d0v)) {
                                k530.a();
                                return obj3;
                            }
                            float f2 = fIntBitsToFloat - 0.0f;
                            int i12 = -i11;
                            int i13 = -((int) (f2 < 0.0f ? 0.0f : f2));
                            if (i12 < i13) {
                                i12 = i13;
                            }
                            clsVar2.b = i12;
                            int i14 = i11;
                            int iN = fhxVar.N(ip9.a(ip9Var.a));
                            int i15 = iN - (i12 + i11);
                            int i16 = i15 < 0 ? 0 : i15;
                            elsVar2.b = ((znk) fhxVar.j(k0v.IndicatorLine, new gh5(true, 2090641440, new nw2(tfgVar10, i16, iN, hb1Var, jaiVar))).get(0)).S(b96.a(b96Var.a, 0, 0, 0, i16 + i14, 2));
                            clsVar.b = ((jdq) elsVar.b) != null ? (int) (Float.intBitsToFloat((int) (((q0v) CollectionsKt.U(tfgVar10)).e >> 32)) - (((jdq) elsVar.b).b / 2.0f)) : 0;
                            clsVar3.b = (int) (Float.intBitsToFloat((int) (((q0v) CollectionsKt.U(tfgVar10)).e >> 32)) - (((jdq) elsVar2.b).b / 2.0f));
                        }
                        int i17 = jdqVarS2.b;
                        int i18 = jdqVarS2.c;
                        final int i19 = iB;
                        return ook.w0(fhxVar, i17, i18, new Function1() { // from class: h0v
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj4) {
                                idq idqVar = (idq) obj4;
                                idqVar.getClass();
                                idqVar.h(jdqVarS2, 0, 0, 0.0f);
                                jdq jdqVar = (jdq) elsVar2.b;
                                if (jdqVar != null) {
                                    int i20 = clsVar3.b;
                                    ip9 ip9Var2 = ip9Var;
                                    idqVar.h(jdqVar, i20, ip9Var2 != null ? idqVar.N(ip9.a(ip9Var2.a)) - jdqVar.c : 0, 0.0f);
                                }
                                jdq jdqVar2 = (jdq) elsVar.b;
                                if (jdqVar2 != null) {
                                    guh guhVarC = idqVar.c();
                                    int iIntBitsToFloat = (int) (guhVarC != null ? Float.intBitsToFloat((int) (guhVarC.V(0L) >> 32)) : 0.0f);
                                    idqVar.h(jdqVar2, ixr.d(clsVar.b, -iIntBitsToFloat, (i19 - iIntBitsToFloat) - jdqVar2.b), clsVar2.b, 0.0f);
                                }
                                return Unit.a;
                            }
                        });
                    }
                };
                wceVar = wceVar2;
                wceVar.R0(function3);
                objO0 = function3;
            } else {
                final tfg tfgVar10 = tfgVar5;
                final tfg tfgVar11 = tfgVar4;
                udtVar4 = udtVar5;
                Function2 function4 = new Function2() { // from class: e0v
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Object obj3;
                        jdq jdqVarS;
                        fhx fhxVar = (fhx) obj;
                        b96 b96Var = (b96) obj2;
                        fhxVar.getClass();
                        final jdq jdqVarS2 = ((znk) fhxVar.j(k0v.Graph, new gh5(true, 546246407, new ff(tfgVar, haiVar, zb30Var, udtVar4, tfgVar2, tfgVar11, y3eVar5, fbiVar, (byte) 9))).get(0)).S(b96Var.a);
                        final cls clsVar = new cls();
                        final cls clsVar2 = new cls();
                        final cls clsVar3 = new cls();
                        final els elsVar = new els();
                        final els elsVar2 = new els();
                        tfg tfgVar12 = tfgVar10;
                        final ip9 ip9Var = ip9VarA;
                        if (tfgVar12 != null && ip9Var != null) {
                            y3e y3eVar6 = y3eVar2;
                            if (y3eVar6 != null) {
                                obj3 = null;
                                jdqVarS = ((znk) fhxVar.j(k0v.Tooltip, new gh5(true, 15044962, new zai(y3eVar6, tfgVar12, (byte) 2))).get(0)).S(e96.b(0, 0, 0, 0, 15));
                            } else {
                                obj3 = null;
                                jdqVarS = null;
                            }
                            elsVar.b = jdqVarS;
                            int i11 = jdqVarS != null ? jdqVarS.c : 0;
                            guh guhVar = (guh) uhlVar2.getValue();
                            float fIntBitsToFloat = guhVar != null ? Float.intBitsToFloat((int) (guhVar.V(0L) & 4294967295L)) : 0.0f;
                            if (!(d0vVar instanceof d0v)) {
                                k530.a();
                                return obj3;
                            }
                            float f2 = fIntBitsToFloat - 0.0f;
                            int i12 = -i11;
                            int i13 = -((int) (f2 < 0.0f ? 0.0f : f2));
                            if (i12 < i13) {
                                i12 = i13;
                            }
                            clsVar2.b = i12;
                            int i14 = i11;
                            int iN = fhxVar.N(ip9.a(ip9Var.a));
                            int i15 = iN - (i12 + i11);
                            int i16 = i15 < 0 ? 0 : i15;
                            elsVar2.b = ((znk) fhxVar.j(k0v.IndicatorLine, new gh5(true, 2090641440, new nw2(tfgVar12, i16, iN, hb1Var, jaiVar))).get(0)).S(b96.a(b96Var.a, 0, 0, 0, i16 + i14, 2));
                            clsVar.b = ((jdq) elsVar.b) != null ? (int) (Float.intBitsToFloat((int) (((q0v) CollectionsKt.U(tfgVar12)).e >> 32)) - (((jdq) elsVar.b).b / 2.0f)) : 0;
                            clsVar3.b = (int) (Float.intBitsToFloat((int) (((q0v) CollectionsKt.U(tfgVar12)).e >> 32)) - (((jdq) elsVar2.b).b / 2.0f));
                        }
                        int i17 = jdqVarS2.b;
                        int i18 = jdqVarS2.c;
                        final int i19 = iB;
                        return ook.w0(fhxVar, i17, i18, new Function1() { // from class: h0v
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj4) {
                                idq idqVar = (idq) obj4;
                                idqVar.getClass();
                                idqVar.h(jdqVarS2, 0, 0, 0.0f);
                                jdq jdqVar = (jdq) elsVar2.b;
                                if (jdqVar != null) {
                                    int i20 = clsVar3.b;
                                    ip9 ip9Var2 = ip9Var;
                                    idqVar.h(jdqVar, i20, ip9Var2 != null ? idqVar.N(ip9.a(ip9Var2.a)) - jdqVar.c : 0, 0.0f);
                                }
                                jdq jdqVar2 = (jdq) elsVar.b;
                                if (jdqVar2 != null) {
                                    guh guhVarC = idqVar.c();
                                    int iIntBitsToFloat = (int) (guhVarC != null ? Float.intBitsToFloat((int) (guhVarC.V(0L) >> 32)) : 0.0f);
                                    idqVar.h(jdqVar2, ixr.d(clsVar.b, -iIntBitsToFloat, (i19 - iIntBitsToFloat) - jdqVar2.b), clsVar2.b, 0.0f);
                                }
                                return Unit.a;
                            }
                        });
                    }
                };
                wceVar = wceVar2;
                wceVar.R0(function4);
                objO0 = function4;
            }
            jq6.k(o7lVarR, (Function2) objO0, wceVar, 0, 0);
            udtVar2 = udtVar4;
            y3eVar3 = y3eVar5;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            y3eVar3 = y3eVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: f0v
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(i2 | 1);
                    int iI1 = p45.i0(i3);
                    this.b.X0(tfgVar, haiVar, jaiVar, o7lVar, zb30Var, udtVar2, tfgVar2, tfgVar3, fbiVar, d0vVar, y3eVar3, y3eVar2, (rk5) obj, iI0, iI1, i4);
                    return Unit.a;
                }
            };
        }
    }

    @Override // defpackage.n410
    public /* bridge */ boolean Y(s210 s210Var) {
        return d0f.F0(s210Var);
    }

    @Override // defpackage.n410
    public /* bridge */ v410 Z(s210 s210Var) {
        return d0f.g0(s210Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public Object Z0(y830 y830Var, ov9 ov9Var, n12 n12Var, yk6 yk6Var) throws Throwable {
        y02 y02Var;
        y830 y830Var2;
        Object objK0;
        p12 p12Var;
        y830 y830Var3;
        long j2;
        ov9 ov9Var2 = ov9Var;
        p12 p12Var2 = n12Var;
        if (yk6Var instanceof y02) {
            y02Var = (y02) yk6Var;
            int i2 = y02Var.n;
            if ((i2 & Level.ALL_INT) != 0) {
                y02Var.n = i2 - Level.ALL_INT;
            } else {
                y02Var = new y02(this, yk6Var);
            }
        } else {
            y02Var = new y02(this, yk6Var);
        }
        Object obj = y02Var.l;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = y02Var.n;
        Continuation continuation = null;
        if (i3 == 0) {
            hzg.W(obj);
            y830Var2 = y830Var;
            y02Var.h = y830Var2;
            y02Var.i = ov9Var2;
            y02Var.j = p12Var2;
            y02Var.n = 1;
            objK0 = ln1.K0((io6) ov9Var2.d, new cbq(ov9Var2, p12Var2, continuation, (byte) 27), y02Var);
            if (objK0 != vo6Var) {
            }
            return vo6Var;
        }
        if (i3 == 1) {
            p12 p12Var3 = y02Var.j;
            ov9 ov9Var3 = y02Var.i;
            y830 y830Var4 = y02Var.h;
            hzg.W(obj);
            p12Var2 = p12Var3;
            ov9Var2 = ov9Var3;
            objK0 = obj;
            y830Var2 = y830Var4;
        } else {
            if (i3 != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            long j3 = y02Var.k;
            p12Var = y02Var.j;
            y830Var3 = y02Var.h;
            hzg.W(obj);
            j2 = j3;
        }
        String name = p12Var.getName();
        m22 m22VarD = p12Var.d();
        List list = m22VarD.b;
        njk njkVar = m22VarD.c;
        y50 y50Var = m22VarD.d;
        njkVar.getClass();
        y50Var.getClass();
        Q0(y830Var3, new n12(name, p12Var.a(), new m22(j2, list, njkVar, y50Var), p12Var.e()));
        return Unit.a;
        long jLongValue = ((Number) CollectionsKt.U((List) objK0)).longValue();
        UUID uuid = new UUID(1L, jLongValue);
        y02Var.h = y830Var2;
        y02Var.i = null;
        y02Var.j = p12Var2;
        y02Var.k = jLongValue;
        y02Var.n = 2;
        if (ov9Var2.s0(jLongValue, uuid, y02Var) != vo6Var) {
            p12Var = p12Var2;
            y830Var3 = y830Var2;
            j2 = jLongValue;
            String name2 = p12Var.getName();
            m22 m22VarD2 = p12Var.d();
            List list2 = m22VarD2.b;
            njk njkVar2 = m22VarD2.c;
            y50 y50Var2 = m22VarD2.d;
            njkVar2.getClass();
            y50Var2.getClass();
            Q0(y830Var3, new n12(name2, p12Var.a(), new m22(j2, list2, njkVar2, y50Var2), p12Var.e()));
            return Unit.a;
        }
        return vo6Var;
    }

    @Override // defpackage.uq3
    public Class a() {
        return InputStream.class;
    }

    @Override // defpackage.n410
    public /* bridge */ boolean a0(zmh zmhVar) {
        return d0f.D0(zmhVar);
    }

    public zmh a1(zmh zmhVar) {
        vcw vcwVarD1;
        zmhVar.getClass();
        vcw vcwVarZ = d0f.z(zmhVar);
        return (vcwVarZ == null || (vcwVarD1 = d0f.d1(vcwVarZ, true)) == null) ? zmhVar : vcwVarD1;
    }

    @Override // defpackage.zv30
    public Object b() {
        throw new IllegalStateException();
    }

    @Override // defpackage.n410
    public /* bridge */ b94 b0(c94 c94Var) {
        return d0f.Z0(c94Var);
    }

    @Override // defpackage.yx3
    public CamcorderProfile c(int i2, int i3) {
        return CamcorderProfile.get(i2, i3);
    }

    @Override // defpackage.n410
    public /* bridge */ cut c0(cut cutVar, q84 q84Var) {
        return d0f.D(cutVar, q84Var);
    }

    public vz3 c1() {
        return c0f.q(false, this, null, 24);
    }

    @Override // defpackage.zn4
    public zkh d() {
        throw new UnsupportedOperationException("Not supported");
    }

    @Override // defpackage.n410
    public cut d0(zmh zmhVar) {
        vcw vcwVarJ0;
        zmhVar.getClass();
        zad zadVarY = d0f.y(zmhVar);
        if (zadVarY != null && (vcwVarJ0 = d0f.J0(zadVarY)) != null) {
            return vcwVarJ0;
        }
        vcw vcwVarZ = d0f.z(zmhVar);
        vcwVarZ.getClass();
        return vcwVarZ;
    }

    public xcw d1(cut cutVar) {
        vcw vcwVar;
        kt8 kt8VarX = d0f.x(cutVar);
        return (kt8VarX == null || (vcwVar = kt8VarX.c) == null) ? (xcw) cutVar : vcwVar;
    }

    @Override // defpackage.n410
    public /* bridge */ cut e(cbd cbdVar) {
        return d0f.J0(cbdVar);
    }

    @Override // defpackage.su
    public Collection e0(x9l x9lVar) {
        return y9a.b;
    }

    @Override // defpackage.n410
    public /* bridge */ cut f(cbd cbdVar) {
        return d0f.b1(cbdVar);
    }

    @Override // defpackage.n410
    public /* bridge */ Collection f0(z210 z210Var) {
        return d0f.X0(z210Var);
    }

    @Override // defpackage.n410
    public boolean g(c94 c94Var) {
        return c94Var instanceof v84;
    }

    @Override // defpackage.n410
    public /* bridge */ boolean g0(z210 z210Var) {
        return d0f.q0(z210Var);
    }

    @Override // defpackage.nfy
    public String getName() {
        switch (this.b) {
            case 3:
                return "CompositePerformanceLogger";
            default:
                return "LogcatPerformanceLogger";
        }
    }

    @Override // defpackage.n410
    public int h(r210 r210Var) {
        r210Var.getClass();
        if (r210Var instanceof cut) {
            return d0f.u((zmh) r210Var);
        }
        if (r210Var instanceof d42) {
            return ((d42) r210Var).size();
        }
        StringBuilder sb = new StringBuilder("unknown type argument list type: ");
        sb.append(r210Var);
        ziq.h(sb, ", ", tos.a.b(r210Var.getClass()));
        return 0;
    }

    @Override // defpackage.n410
    public /* bridge */ z210 h0(cut cutVar) {
        return d0f.a1(cutVar);
    }

    @Override // defpackage.n410
    public /* bridge */ List i(v310 v310Var) {
        return d0f.e0(v310Var);
    }

    @Override // defpackage.n410
    public boolean i0(cut cutVar) {
        return d0f.u0(d0f.a1(cutVar));
    }

    @Override // defpackage.n410
    public void j(zmh zmhVar) {
        zmhVar.getClass();
        d0f.y(zmhVar);
    }

    @Override // defpackage.n410
    public zmh j0(zmh zmhVar) {
        return d0f.L0(zmhVar);
    }

    @Override // defpackage.n410
    public /* bridge */ zmh k(s210 s210Var) {
        return d0f.c0(this, s210Var);
    }

    @Override // defpackage.n410
    public Function2 k0() {
        return null;
    }

    @Override // defpackage.n410
    public /* bridge */ boolean l(z210 z210Var) {
        return d0f.v0(z210Var);
    }

    @Override // defpackage.n410
    public /* bridge */ t2j l0(cut cutVar) {
        return d0f.W0(this, cutVar);
    }

    @Override // defpackage.n410
    public /* bridge */ boolean m(z210 z210Var) {
        return d0f.o0(z210Var);
    }

    @Override // defpackage.n410
    public /* bridge */ Collection m0(cut cutVar) {
        return d0f.Q0(this, cutVar);
    }

    @Override // defpackage.n410
    public boolean n(cut cutVar) {
        cutVar.getClass();
        return d0f.z0(u0(cutVar)) && !d0f.A0(cutVar);
    }

    @Override // defpackage.n410
    public /* bridge */ c94 n0(xcw xcwVar) {
        return d0f.w(this, xcwVar);
    }

    @Override // defpackage.n410
    public boolean o(cut cutVar) {
        cutVar.getClass();
        return d0f.o0(d0f.a1(cutVar));
    }

    @Override // defpackage.zn4
    public /* bridge */ vcw o0(cut cutVar) {
        return d0f.d1(cutVar, true);
    }

    @Override // defpackage.n410
    public s210 p(cut cutVar, int i2) {
        if (i2 < 0 || i2 >= d0f.u(cutVar)) {
            return null;
        }
        return d0f.U(cutVar, i2);
    }

    @Override // defpackage.yx3
    public boolean p0(int i2, int i3) {
        return CamcorderProfile.hasProfile(i2, i3);
    }

    @Override // defpackage.n410
    public /* bridge */ v410 q(v310 v310Var) {
        return d0f.h0(v310Var);
    }

    @Override // defpackage.n410
    public /* bridge */ boolean q0(cut cutVar, cut cutVar2) {
        return d0f.k0(cutVar, cutVar2);
    }

    @Override // defpackage.e710
    public d710 r(ue3 ue3Var, Object obj) {
        q15 q15Var = (q15) obj;
        ue3Var.getClass();
        q15Var.getClass();
        return ue3Var.b(q15Var.getAuthor().getRemoteId()) ? b710.a : c710.a;
    }

    @Override // defpackage.n410
    public /* bridge */ boolean r0(z210 z210Var, z210 z210Var2) {
        return d0f.t(z210Var, z210Var2);
    }

    @Override // defpackage.n410
    public /* bridge */ zmh s(c94 c94Var) {
        return d0f.K0(c94Var);
    }

    @Override // defpackage.n410
    public boolean s0(cut cutVar) {
        vcw vcwVarZ = d0f.z(cutVar);
        return (vcwVarZ != null ? d0f.w(this, d1(vcwVarZ)) : null) != null;
    }

    @Override // defpackage.n410
    public /* bridge */ cut t(cut cutVar, boolean z) {
        return d0f.d1(cutVar, false);
    }

    @Override // defpackage.n410
    public /* bridge */ cbd t0(zmh zmhVar) {
        return d0f.y(zmhVar);
    }

    @Override // defpackage.n410
    public /* bridge */ q84 u(c94 c94Var) {
        return d0f.E(c94Var);
    }

    @Override // defpackage.n410
    public z210 u0(zmh zmhVar) {
        zmhVar.getClass();
        cut cutVarZ = d0f.z(zmhVar);
        if (cutVarZ == null) {
            cutVarZ = d0(zmhVar);
        }
        return d0f.a1(cutVarZ);
    }

    @Override // defpackage.xj20
    public Function0 v(b2 b2Var) {
        i61 i61Var = new i61(b2Var, (byte) 4);
        b2Var.addOnAttachStateChangeListener(i61Var);
        return new ge(b2Var, i61Var, (byte) 21);
    }

    @Override // defpackage.n410
    public /* bridge */ boolean v0(z210 z210Var) {
        return d0f.u0(z210Var);
    }

    @Override // defpackage.n410
    public boolean w(zmh zmhVar) {
        zmhVar.getClass();
        return d0f.x0(d0(zmhVar)) != d0f.x0(E(zmhVar));
    }

    @Override // defpackage.khj
    public vgj w0(String str, String str2) {
        str.getClass();
        return v5n.a;
    }

    @Override // defpackage.n410
    public boolean x(zmh zmhVar) {
        zmhVar.getClass();
        vcw vcwVarZ = d0f.z(zmhVar);
        return (vcwVarZ != null ? d0f.x(vcwVarZ) : null) != null;
    }

    @Override // defpackage.n410
    public c94 x0(cut cutVar) {
        return d0f.w(this, d1(cutVar));
    }

    @Override // defpackage.zn4
    public /* bridge */ vcw y(vmh vmhVar) {
        return d0f.z(vmhVar);
    }

    @Override // defpackage.n410
    public /* bridge */ boolean y0(z210 z210Var) {
        return d0f.l0(z210Var);
    }

    @Override // defpackage.n410
    public boolean z(cut cutVar) {
        cutVar.getClass();
        return d0f.x(cutVar) != null;
    }

    @Override // defpackage.n410
    public /* bridge */ boolean z0(c94 c94Var) {
        return d0f.C0(c94Var);
    }

    @Override // defpackage.zn4, defpackage.n410
    public /* bridge */ vcw e(cbd cbdVar) {
        return d0f.J0(cbdVar);
    }

    @Override // defpackage.zn4, defpackage.n410
    public /* bridge */ vcw f(cbd cbdVar) {
        return d0f.b1(cbdVar);
    }

    @Override // defpackage.n410
    public void E0(cut cutVar, z210 z210Var) {
    }
}
