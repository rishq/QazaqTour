package defpackage;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.app.Activity;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import android.view.View;
import androidx.compose.runtime.b;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import com.mapbox.maps.MapView;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.http.multipart.HttpPostBodyUtil;
import java.io.Serializable;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class d0f {
    public static final gh5 a = new gh5(false, -1759226344, new xx4((byte) 9));
    public static final gh5 b = new gh5(false, -330338466, new xx4((byte) 10));
    public static final gh5 c = new gh5(false, -1158519889, new xx4((byte) 11));
    public static final gh5 d = new gh5(false, 1235511137, new xx4((byte) 12));
    public static final gh5 e = new gh5(false, -1298184155, new hh5(0));
    public static final gh5 f = new gh5(false, -556312556, new rh5(23));
    public static final gh5 g;
    public static final gh5 h;
    public static final js9 i;
    public static final Serializable[] j;
    public static final v540 k;

    static {
        new gh5(false, 374278548, new qh5((byte) 16));
        g = new gh5(false, -128095559, new zh5((byte) 26));
        h = new gh5(false, 1413529163, new li5((byte) 3));
        i = new js9((byte) 25);
        j = new Serializable[]{"com.facebook.katana", "com.instagram.android", "com.google.android.apps.messaging", "com.android.mms", "com.twitter.android", "com.samruston.twitter", "com.klinker.android.twitter_l", "it.mvilla.android.fenix2.preview", "com.dwdesign.tweetings", "com.handmark.tweetcaster", new Pair("com.google.android.gm", "email"), new Pair("com.google.android.apps.inbox", "email"), "com.google.android.apps.plus", "com.Slack", "com.google.android.apps.photos", "com.evernote"};
        k = new v540((byte) 24);
    }

    public static d410 A(zmh zmhVar) {
        if (zmhVar instanceof vmh) {
            return new d410((vmh) zmhVar);
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(zmhVar);
        sb.append(", ");
        wg3.l(fbu.g(tos.a, zmhVar.getClass(), sb));
        return null;
    }

    public static boolean A0(zmh zmhVar) {
        zmhVar.getClass();
        if (zmhVar instanceof vmh) {
            return t410.e((vmh) zmhVar);
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(zmhVar);
        sb.append(", ");
        wg3.l(fbu.g(tos.a, zmhVar.getClass(), sb));
        return false;
    }

    public static final n83 B(gh5 gh5Var, rk5 rk5Var, int i2) {
        boolean z = (((i2 & 14) ^ 6) > 4 && ((wce) rk5Var).h(gh5Var)) || (i2 & 6) == 4;
        wce wceVar = (wce) rk5Var;
        Object objO0 = wceVar.o0();
        pk5 pk5Var = qk5.a;
        if (z || objO0 == pk5Var) {
            objO0 = new n83(gh5Var);
            wceVar.R0(objO0);
        }
        n83 n83Var = (n83) objO0;
        boolean zH = wceVar.h(n83Var);
        Object objO1 = wceVar.o0();
        if (zH || objO1 == pk5Var) {
            objO1 = new w1(n83Var, (byte) 23);
            wceVar.R0(objO1);
        }
        isg.f(n83Var, (Function1) objO1, wceVar);
        return n83Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean B0(xcw xcwVar) {
        if (xcwVar instanceof vmh) {
            return zkh.H((vmh) xcwVar);
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(xcwVar);
        sb.append(", ");
        wg3.l(fbu.g(tos.a, xcwVar.getClass(), sb));
        return false;
    }

    public static l7h C() {
        if (l7h.c) {
            return new l7h();
        }
        return null;
    }

    public static boolean C0(c94 c94Var) {
        if (c94Var instanceof r0n) {
            return ((r0n) c94Var).h;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(c94Var);
        sb.append(", ");
        wg3.l(fbu.g(tos.a, c94Var.getClass(), sb));
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0024  */
    public static vcw D(cut cutVar, q84 q84Var) {
        ArrayList arrayList;
        q84Var.getClass();
        g79 g79Var = null;
        if (!(cutVar instanceof vcw)) {
            StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb.append(cutVar);
            sb.append(", ");
            wg3.l(fbu.g(tos.a, cutVar.getClass(), sb));
            return null;
        }
        vcw vcwVar = (vcw) cutVar;
        anh anhVar = anh.d;
        if (vcwVar.R().size() != vcwVar.c0().getParameters().size()) {
            arrayList = null;
        } else {
            List listR = vcwVar.R();
            List list = listR;
            if ((list instanceof Collection) && list.isEmpty()) {
                arrayList = null;
            } else {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (((c410) it.next()).a() != sc20.INVARIANT) {
                        List parameters = vcwVar.c0().getParameters();
                        parameters.getClass();
                        ArrayList<Pair> arrayListU0 = CollectionsKt.U0(list, parameters);
                        arrayList = new ArrayList(jz4.q(10, arrayListU0));
                        for (Pair pair : arrayListU0) {
                            c410 d410Var = (c410) pair.b;
                            t310 t310Var = (t310) pair.c;
                            if (d410Var.a() != sc20.INVARIANT) {
                                od10 od10VarG0 = (d410Var.c() || d410Var.a() != sc20.IN_VARIANCE) ? null : d410Var.b().g0();
                                t310Var.getClass();
                                d410Var = new d410(new r0n(q84Var, new s0n(d410Var, g79Var, t310Var, 6), od10VarG0, (t210) null, false, 56));
                            }
                            arrayList.add(d410Var);
                        }
                        m410 m410Var = new m410(a310.b.b(vcwVar.c0(), arrayList));
                        int size = listR.size();
                        for (int i2 = 0; i2 < size; i2++) {
                            c410 c410Var = (c410) listR.get(i2);
                            c410 c410Var2 = (c410) arrayList.get(i2);
                            if (c410Var.a() != sc20.INVARIANT) {
                                List upperBounds = ((t310) vcwVar.c0().getParameters().get(i2)).getUpperBounds();
                                upperBounds.getClass();
                                ArrayList arrayList2 = new ArrayList();
                                Iterator it2 = upperBounds.iterator();
                                while (it2.hasNext()) {
                                    arrayList2.add(anhVar.T(m410Var.f((vmh) it2.next(), sc20.INVARIANT).g0()));
                                }
                                if (!c410Var.c() && c410Var.a() == sc20.OUT_VARIANCE) {
                                    arrayList2.add(anhVar.T(c410Var.b().g0()));
                                }
                                vmh vmhVarB = c410Var2.b();
                                vmhVarB.getClass();
                                s0n s0nVar = ((r0n) vmhVarB).d;
                                s0nVar.getClass();
                                s0nVar.c = new g79(arrayList2, (byte) 2);
                            }
                        }
                    }
                }
                arrayList = null;
            }
        }
        if (arrayList != null) {
            return isg.Z(vcwVar.a0(), vcwVar.c0(), arrayList, vcwVar.d0());
        }
        return null;
    }

    public static boolean D0(zmh zmhVar) {
        zmhVar.getClass();
        if (zmhVar instanceof vmh) {
            return zmhVar instanceof rzr;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(zmhVar);
        sb.append(", ");
        wg3.l(fbu.g(tos.a, zmhVar.getClass(), sb));
        return false;
    }

    public static q84 E(c94 c94Var) {
        if (c94Var instanceof r0n) {
            return ((r0n) c94Var).c;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(c94Var);
        sb.append(", ");
        wg3.l(fbu.g(tos.a, c94Var.getClass(), sb));
        return null;
    }

    public static final boolean E0(x3f x3fVar) {
        x3fVar.getClass();
        return Math.abs(x3fVar.b()) <= Float.MAX_VALUE && Math.abs(x3fVar.c()) <= Float.MAX_VALUE;
    }

    public static boolean F0(s210 s210Var) {
        s210Var.getClass();
        if (s210Var instanceof c410) {
            return ((c410) s210Var).c();
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(s210Var);
        sb.append(", ");
        wg3.l(fbu.g(tos.a, s210Var.getClass(), sb));
        return false;
    }

    public static void G0(cut cutVar) {
        cutVar.getClass();
        if (cutVar instanceof vcw) {
            return;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(cutVar);
        sb.append(", ");
        wg3.l(fbu.g(tos.a, cutVar.getClass(), sb));
    }

    public static void H0(cut cutVar) {
        if (cutVar instanceof vcw) {
            return;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(cutVar);
        sb.append(", ");
        wg3.l(fbu.g(tos.a, cutVar.getClass(), sb));
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00c6  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final yw3 I(emh emhVar, boolean z) {
        och ochVar;
        yw3 nx3Var;
        yw3 fygVar;
        boolean zP;
        omh omhVarH = emhVar.H();
        boolean zW = vzd.w(omhVarH);
        lkh lkhVar = omhVarH.g;
        if (zW) {
            return bsy.a;
        }
        cfh cfhVar = omhVarH.d;
        if (z) {
            lkhVar.getClass();
            ochVar = uwm.z(lkhVar).c;
        } else {
            lkhVar.getClass();
            ochVar = uwm.z(lkhVar).d;
        }
        Method methodM = ochVar != null ? cfhVar.M(ochVar.f, ochVar.g) : null;
        byte b2 = 2;
        int i2 = 6;
        boolean z2 = false;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        Object[] objArr6 = 0;
        if (methodM == null) {
            if (iyi.z(omhVarH) && omhVarH.getVisibility() == sgh.INTERNAL) {
                Class clsN = iyi.N(((vfh) CollectionsKt.x0(omhVarH.getParameters())).getType());
                if (clsN == null) {
                    throw new zo6("Underlying property of inline class " + omhVarH + " should have a field");
                }
                Method methodV = iyi.v(clsN, omhVarH);
                fygVar = fos.H(emhVar) ? new fyg(methodV, fos.y(emhVar.H())) : new gyg(methodV);
            } else {
                Field fieldW = omhVarH.w();
                if (fieldW == null) {
                    ktg.o(omhVarH, "No accessors or field is found for property ");
                    return null;
                }
                boolean z3 = true;
                if ((cfhVar instanceof ieh) && ((ieh) cfhVar).a0() == kn4.COMPANION_OBJECT) {
                    Class<?> enclosingClass = vbh.E((ceh) cfhVar).getEnclosingClass();
                    enclosingClass.getClass();
                    ceh cehVarB = tos.a.b(enclosingClass);
                    ieh iehVar = cehVarB instanceof ieh ? (ieh) cehVarB : null;
                    if (iehVar == null) {
                        zP = false;
                    } else if (iehVar.a0() == kn4.INTERFACE || iehVar.a0() == kn4.ANNOTATION_CLASS) {
                        dgh[] dghVarArr = ebh.a;
                        lkhVar.getClass();
                        zP = ebh.b.p(lkhVar, ebh.a[6]);
                    } else {
                        zP = true;
                    }
                } else {
                    zP = false;
                }
                if (!zP && Modifier.isStatic(fieldW.getModifiers())) {
                    J(emhVar);
                    nx3Var = z ? new fx3(fieldW, z2, b2) : new jx3(fieldW, !xa20.k(omhVarH.getReturnType()), objArr6 == true ? 1 : 0, b2);
                } else if (z) {
                    nx3Var = fos.H(emhVar) ? new dx3(fieldW, fos.y(emhVar.H())) : new fx3(fieldW, z3, objArr5 == true ? 1 : 0);
                } else {
                    nx3Var = fos.H(emhVar) ? new hx3(fieldW, !xa20.k(omhVarH.getReturnType()), fos.y(emhVar.H())) : new jx3(fieldW, !xa20.k(omhVarH.getReturnType()), z3, objArr4 == true ? 1 : 0);
                }
            }
            return iyi.q(fygVar, emhVar, y9a.b, false);
        }
        if (Modifier.isStatic(methodM.getModifiers())) {
            J(emhVar);
            nx3Var = fos.H(emhVar) ? new nx3(methodM, false, fos.y(emhVar.H())) : new ox3(b2, i2, methodM, objArr == true ? 1 : 0);
        } else {
            nx3Var = fos.H(emhVar) ? new lx3(methodM, fos.y(emhVar.H())) : new ox3(objArr3 == true ? 1 : 0, i2, methodM, objArr2 == true ? 1 : 0);
        }
        fygVar = nx3Var;
        return iyi.q(fygVar, emhVar, y9a.b, false);
    }

    public static final boolean I0(vmh vmhVar) {
        vmhVar.getClass();
        do4 do4VarC = vmhVar.c0().C();
        a5e a5eVarX = null;
        if (do4VarC != null && (do4VarC instanceof x9l) && zkh.K(do4VarC)) {
            int i2 = y69.a;
            fvd fvdVarF = w69.f(do4VarC);
            fvdVarF.getClass();
            a5eVarX = X(fvdVarF);
        }
        return Intrinsics.f(a5eVarX, z4e.d);
    }

    public static final void J(emh emhVar) {
        if (emhVar.H().d instanceof tfh) {
            return;
        }
        StringBuilder sb = new StringBuilder("Only top-level properties are supported for now: ");
        sb.append(emhVar.H().d);
        String name = emhVar.getName();
        sb.append('/');
        sb.append(name);
        throw new IllegalArgumentException(sb.toString().toString());
    }

    public static vcw J0(cbd cbdVar) {
        if (cbdVar instanceof zad) {
            return ((zad) cbdVar).c;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(cbdVar);
        sb.append(", ");
        wg3.l(fbu.g(tos.a, cbdVar.getClass(), sb));
        return null;
    }

    public static final boolean K(pp9 pp9Var, long j2) {
        if (!pp9Var.b.o) {
            return false;
        }
        smg smgVar = (smg) ln1.y0(pp9Var).G.d;
        if (!smgVar.T.o) {
            return false;
        }
        long jV = smgVar.V(0L);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jV >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jV & 4294967295L));
        long j3 = pp9Var.r;
        float f2 = ((int) (j3 >> 32)) + fIntBitsToFloat;
        float f3 = ((int) (j3 & 4294967295L)) + fIntBitsToFloat2;
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j2 >> 32));
        if (fIntBitsToFloat > fIntBitsToFloat3 || fIntBitsToFloat3 > f2) {
            return false;
        }
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (j2 & 4294967295L));
        return fIntBitsToFloat2 <= fIntBitsToFloat4 && fIntBitsToFloat4 <= f3;
    }

    public static od10 K0(c94 c94Var) {
        if (c94Var instanceof r0n) {
            return ((r0n) c94Var).e;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(c94Var);
        sb.append(", ");
        wg3.l(fbu.g(tos.a, c94Var.getClass(), sb));
        return null;
    }

    public static final int L(vmh vmhVar) {
        vmhVar.getClass();
        hg1 hg1VarB0 = vmhVar.getAnnotations().B0(j2x.q);
        if (hg1VarB0 == null) {
            return 0;
        }
        z66 z66Var = (z66) sjk.c(k2x.e, hg1VarB0.d());
        z66Var.getClass();
        return ((Number) ((wug) z66Var).a).intValue();
    }

    public static od10 L0(zmh zmhVar) {
        if (zmhVar instanceof od10) {
            return isg.L((od10) zmhVar);
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(zmhVar);
        sb.append(", ");
        wg3.l(fbu.g(tos.a, zmhVar.getClass(), sb));
        return null;
    }

    public static yc3 M(xc3 xc3Var, Drawable drawable, int i2, int i3) {
        Bitmap bitmap;
        Drawable current = drawable.getCurrent();
        boolean z = false;
        if (current instanceof BitmapDrawable) {
            bitmap = ((BitmapDrawable) current).getBitmap();
        } else if (current instanceof Animatable) {
            bitmap = null;
        } else {
            if (i2 != Integer.MIN_VALUE || current.getIntrinsicWidth() > 0) {
                if (i3 != Integer.MIN_VALUE || current.getIntrinsicHeight() > 0) {
                    if (current.getIntrinsicWidth() > 0) {
                        i2 = current.getIntrinsicWidth();
                    }
                    if (current.getIntrinsicHeight() > 0) {
                        i3 = current.getIntrinsicHeight();
                    }
                    Lock lock = so00.d;
                    lock.lock();
                    Bitmap bitmapK = xc3Var.k(i2, i3, Bitmap.Config.ARGB_8888);
                    try {
                        Canvas canvas = new Canvas(bitmapK);
                        current.setBounds(0, 0, i2, i3);
                        current.draw(canvas);
                        canvas.setBitmap(null);
                        lock.unlock();
                        bitmap = bitmapK;
                    } catch (Throwable th) {
                        lock.unlock();
                        throw th;
                    }
                } else if (Log.isLoggable("DrawableToBitmap", 5)) {
                    Log.w("DrawableToBitmap", "Unable to draw " + current + " to Bitmap with Target.SIZE_ORIGINAL because the Drawable has no intrinsic height");
                }
                z = true;
            } else if (Log.isLoggable("DrawableToBitmap", 5)) {
                Log.w("DrawableToBitmap", "Unable to draw " + current + " to Bitmap with Target.SIZE_ORIGINAL because the Drawable has no intrinsic width");
            }
            bitmap = null;
            z = true;
        }
        if (!z) {
            xc3Var = i;
        }
        return yc3.b(xc3Var, bitmap);
    }

    public static void M0(Uri uri) {
        ew7 ew7Var;
        uri.getClass();
        ReentrantLock reentrantLock = vv7.e;
        reentrantLock.lock();
        if (vv7.d == null && (ew7Var = vv7.c) != null) {
            vv7.d = ew7Var.c(null);
        }
        reentrantLock.unlock();
        reentrantLock.lock();
        gw7 gw7Var = vv7.d;
        if (gw7Var != null) {
            try {
                ((k6g) ((m6g) gw7Var.d)).g0((dw7) gw7Var.e, uri, new Bundle());
            } catch (RemoteException unused) {
            }
        }
        vv7.e.unlock();
    }

    public static qin N(qgn qgnVar, yct yctVar) {
        qgnVar.getClass();
        yctVar.getClass();
        return new qin(qgnVar, new au6(new oq9(yctVar, HttpConstants.CR), (byte) 17), (byte) 1);
    }

    public static od10 O(zn4 zn4Var, cut cutVar, cut cutVar2) {
        cutVar.getClass();
        cutVar2.getClass();
        if (!(cutVar instanceof vcw)) {
            StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb.append(zn4Var);
            sb.append(", ");
            wg3.l(fbu.g(tos.a, zn4Var.getClass(), sb));
            return null;
        }
        if (cutVar2 instanceof vcw) {
            return isg.A((vcw) cutVar, (vcw) cutVar2);
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(zn4Var);
        sb2.append(", ");
        wg3.l(fbu.g(tos.a, zn4Var.getClass(), sb2));
        return null;
    }

    public static final vcw P(zkh zkhVar, zg1 zg1Var, vmh vmhVar, List list, ArrayList arrayList, vmh vmhVar2, boolean z) {
        x9l x9lVarK;
        zg1 bh1Var = ofj.d;
        zkhVar.getClass();
        list.getClass();
        vmhVar2.getClass();
        ArrayList arrayList2 = new ArrayList(list.size() + arrayList.size() + (vmhVar != null ? 1 : 0) + 1);
        List<vmh> list2 = list;
        ArrayList arrayList3 = new ArrayList(jz4.q(10, list2));
        for (vmh vmhVar3 : list2) {
            vmhVar3.getClass();
            arrayList3.add(new d410(vmhVar3));
        }
        arrayList2.addAll(arrayList3);
        d410 d410Var = vmhVar != null ? new d410(vmhVar) : null;
        if (d410Var != null) {
            arrayList2.add(d410Var);
        }
        int i2 = 0;
        for (Object obj : arrayList) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                iz4.p();
                throw null;
            }
            vmh vmhVar4 = (vmh) obj;
            vmhVar4.getClass();
            arrayList2.add(new d410(vmhVar4));
            i2 = i3;
        }
        arrayList2.add(new d410(vmhVar2));
        int size = list.size() + arrayList.size() + (vmhVar == null ? 0 : 1);
        if (z) {
            x9lVarK = zkhVar.w(size);
        } else {
            ckl cklVar = k2x.a;
            x9lVarK = zkhVar.k("Function" + size);
        }
        if (vmhVar != null) {
            evd evdVar = j2x.p;
            if (!zg1Var.u0(evdVar)) {
                aaa aaaVar = aaa.b;
                aaaVar.getClass();
                ArrayList arrayListR0 = CollectionsKt.r0(new no3(zkhVar, evdVar, aaaVar), zg1Var);
                zg1Var = arrayListR0.isEmpty() ? bh1Var : new bh1(arrayListR0, (byte) 0);
            }
        }
        if (!list.isEmpty()) {
            int size2 = list.size();
            evd evdVar2 = j2x.q;
            if (!zg1Var.u0(evdVar2)) {
                ArrayList arrayListR1 = CollectionsKt.r0(new no3(zkhVar, evdVar2, rjk.b(new Pair(k2x.e, new wug(size2)))), zg1Var);
                if (!arrayListR1.isEmpty()) {
                    bh1Var = new bh1(arrayListR1, (byte) 0);
                }
                zg1Var = bh1Var;
            }
        }
        return isg.Y(q2j.Y(zg1Var), x9lVarK, arrayList2);
    }

    public static int P0(z210 z210Var) {
        if (z210Var instanceof y210) {
            return ((y210) z210Var).getParameters().size();
        }
        StringBuilder sbH = jg3.h("ClassicTypeSystemContext couldn't handle: ", z210Var, ", ");
        wg3.l(fbu.g(tos.a, z210Var.getClass(), sbH));
        return 0;
    }

    public static final ckl Q(vmh vmhVar) {
        String str;
        vmhVar.getClass();
        hg1 hg1VarB0 = vmhVar.getAnnotations().B0(j2x.r);
        if (hg1VarB0 != null) {
            Object objY0 = CollectionsKt.y0(hg1VarB0.d().values());
            idx idxVar = objY0 instanceof idx ? (idx) objY0 : null;
            if (idxVar != null && (str = (String) idxVar.a) != null) {
                if (!ckl.f(str)) {
                    str = null;
                }
                if (str != null) {
                    return ckl.e(str);
                }
            }
        }
        return null;
    }

    public static Collection Q0(zn4 zn4Var, cut cutVar) {
        z210 z210VarH0 = zn4Var.h0(cutVar);
        if (z210VarH0 instanceof bvg) {
            return ((bvg) z210VarH0).b;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(cutVar);
        sb.append(", ");
        wg3.l(fbu.g(tos.a, cutVar.getClass(), sb));
        return null;
    }

    public static String R(long j2, String str) {
        return new oeg(str, d6e.j(j2, "trails/", "/profile_photo"), eeg.c, tdg.b, null, false, null, false, false, null, null, null, null, null, null, 65520).p;
    }

    public static c410 R0(b94 b94Var) {
        if (b94Var instanceof s0n) {
            return ((s0n) b94Var).b;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(b94Var);
        sb.append(", ");
        wg3.l(fbu.g(tos.a, b94Var.getClass(), sb));
        return null;
    }

    public static s210 U(zmh zmhVar, int i2) {
        zmhVar.getClass();
        if (zmhVar instanceof vmh) {
            return (s210) ((vmh) zmhVar).R().get(i2);
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(zmhVar);
        sb.append(", ");
        wg3.l(fbu.g(tos.a, zmhVar.getClass(), sb));
        return null;
    }

    public static vmh U0(m410 m410Var, zmh zmhVar) {
        m410Var.getClass();
        zmhVar.getClass();
        if (zmhVar instanceof od10) {
            return m410Var.f((vmh) zmhVar, sc20.INVARIANT);
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(zmhVar);
        sb.append(", ");
        wg3.l(fbu.g(tos.a, zmhVar.getClass(), sb));
        return null;
    }

    public static List V(zmh zmhVar) {
        zmhVar.getClass();
        if (zmhVar instanceof vmh) {
            return ((vmh) zmhVar).R();
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(zmhVar);
        sb.append(", ");
        wg3.l(fbu.g(tos.a, zmhVar.getClass(), sb));
        return null;
    }

    public static void V0(Activity activity, String str, String str2, String str3, tnt tntVar, Function1 function1, Function0 function0, int i2) {
        Intent intent;
        if ((i2 & 2) != 0) {
            str = null;
        }
        if ((i2 & 4) != 0) {
            str2 = null;
        }
        if ((i2 & 8) != 0) {
            str3 = null;
        }
        byte b2 = 16;
        if ((i2 & 16) != 0) {
            tntVar = null;
        }
        activity.getClass();
        p8i p8iVar = var.j.g;
        els elsVar = new els();
        fl1 fl1Var = new fl1(new qks(elsVar, function1, p8iVar, b2), false, (byte) 7);
        k5w k5wVar = new k5w(function0, p8iVar, activity, fl1Var);
        elsVar.b = k5wVar;
        p8iVar.a(k5wVar);
        if (tntVar == null || (intent = (Intent) tntVar.b) == null) {
            intent = new Intent();
            intent.setAction("android.intent.action.SEND");
            intent.putExtra("android.intent.extra.SUBJECT", str2);
            intent.putExtra("android.intent.extra.TITLE", str2);
            intent.putExtra("android.intent.extra.TEXT", str3);
            intent.setType(HttpPostBodyUtil.DEFAULT_TEXT_CONTENT_TYPE);
        }
        Parcelable[] parcelableArr = tntVar != null ? (Intent[]) tntVar.c : null;
        Bundle bundle = tntVar != null ? (Bundle) tntVar.d : null;
        Intent intent2 = new Intent();
        intent2.setAction("com.alltrails.share.SHARE_ACTION");
        intent2.setPackage(activity.getPackageName());
        Unit unit = Unit.a;
        Intent intentCreateChooser = Intent.createChooser(intent, str, PendingIntent.getBroadcast(activity, 0, intent2, 167772160).getIntentSender());
        if (parcelableArr != null) {
            intentCreateChooser.putExtra("android.intent.extra.INITIAL_INTENTS", parcelableArr);
        }
        if (bundle != null) {
            intentCreateChooser.putExtra("android.intent.extra.REPLACEMENT_EXTRAS", bundle);
        }
        intentCreateChooser.getClass();
        activity.registerReceiver(fl1Var, new IntentFilter("com.alltrails.share.SHARE_ACTION"), 2);
        activity.startActivity(intentCreateChooser);
    }

    public static final List W(vmh vmhVar) {
        vmhVar.getClass();
        n0(vmhVar);
        int iL = L(vmhVar);
        if (iL == 0) {
            return y9a.b;
        }
        List listSubList = vmhVar.R().subList(0, iL);
        ArrayList arrayList = new ArrayList(jz4.q(10, listSubList));
        Iterator it = listSubList.iterator();
        while (it.hasNext()) {
            arrayList.add(((c410) it.next()).b());
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static yn4 W0(zn4 zn4Var, cut cutVar) {
        if (cutVar instanceof vcw) {
            vmh vmhVar = (vmh) cutVar;
            return new yn4(zn4Var, new m410(a310.b.b(vmhVar.c0(), vmhVar.R())));
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(cutVar);
        sb.append(", ");
        wg3.l(fbu.g(tos.a, cutVar.getClass(), sb));
        return null;
    }

    public static final a5e X(fvd fvdVar) {
        if (!fvdVar.d() || fvdVar.c()) {
            return null;
        }
        c5e c5eVar = c5e.b;
        evd evdVarB = fvdVar.i().b();
        String strB = fvdVar.g().b();
        strB.getClass();
        c5eVar.getClass();
        b5e b5eVarA = c5eVar.a(evdVarB, strB);
        if (b5eVarA != null) {
            return b5eVarA.a;
        }
        return null;
    }

    public static Collection X0(z210 z210Var) {
        z210Var.getClass();
        if (z210Var instanceof y210) {
            Collection collectionC = ((y210) z210Var).c();
            collectionC.getClass();
            return collectionC;
        }
        StringBuilder sbH = jg3.h("ClassicTypeSystemContext couldn't handle: ", z210Var, ", ");
        wg3.l(fbu.g(tos.a, z210Var.getClass(), sbH));
        return null;
    }

    public static v310 Y(z210 z210Var, int i2) {
        if (z210Var instanceof y210) {
            Object obj = ((y210) z210Var).getParameters().get(i2);
            obj.getClass();
            return (v310) obj;
        }
        StringBuilder sbH = jg3.h("ClassicTypeSystemContext couldn't handle: ", z210Var, ", ");
        wg3.l(fbu.g(tos.a, z210Var.getClass(), sbH));
        return null;
    }

    public static final x8g Y0(to5 to5Var) {
        gx8 gx8Var = gx8.k;
        switch (uo5.a[to5Var.ordinal()]) {
            case 1:
                zfx.a.getClass();
                mx8 mx8Var = mx8.a;
                return ax8.k;
            case 2:
                zfx.a.getClass();
                mx8 mx8Var2 = mx8.a;
                return bx8.r;
            case 3:
                zfx.a.getClass();
                mx8 mx8Var3 = mx8.a;
                return ex8.A;
            case 4:
                zfx.a.getClass();
                mx8 mx8Var4 = mx8.a;
                return ex8.C;
            case 5:
                zfx.a.getClass();
                mx8 mx8Var5 = mx8.a;
                return gx8.E;
            case 6:
                zfx.a.getClass();
                mx8 mx8Var6 = mx8.a;
                return ex8.B;
            case 7:
                zfx.a.getClass();
                mx8 mx8Var7 = mx8.a;
                return gx8Var;
            case 8:
                zfx.a.getClass();
                mx8 mx8Var8 = mx8.a;
                return fx8.B;
            case 9:
                zfx.a.getClass();
                mx8 mx8Var9 = mx8.a;
                return gx8Var;
            case 10:
                zfx.a.getClass();
                mx8 mx8Var10 = mx8.a;
                return kx8.w;
            case 11:
                zfx.a.getClass();
                mx8 mx8Var11 = mx8.a;
                return gx8.r;
            case 12:
                zfx.a.getClass();
                mx8 mx8Var12 = mx8.a;
                return hx8.p;
            default:
                k530.a();
                return null;
        }
    }

    public static final vmh Z(vmh vmhVar) {
        vmhVar.getClass();
        n0(vmhVar);
        if (vmhVar.getAnnotations().B0(j2x.p) == null) {
            return null;
        }
        return ((c410) vmhVar.R().get(L(vmhVar))).b();
    }

    public static s0n Z0(c94 c94Var) {
        if (c94Var instanceof r0n) {
            return ((r0n) c94Var).d;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(c94Var);
        sb.append(", ");
        wg3.l(fbu.g(tos.a, c94Var.getClass(), sb));
        return null;
    }

    public static final void a(e1i e1iVar, b42 b42Var, u22 u22Var, ahz ahzVar, int i2, Function1 function1, rk5 rk5Var, int i3) {
        int i4;
        b42 b42Var2;
        u22 u22Var2;
        Function1 function2;
        wce wceVar;
        b42Var.getClass();
        u22Var.getClass();
        ahzVar.getClass();
        function1.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-102856107);
        if ((i3 & 6) == 0) {
            i4 = (wceVar2.h(e1iVar) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            b42Var2 = b42Var;
            i4 |= wceVar2.h(b42Var2) ? 32 : 16;
        } else {
            b42Var2 = b42Var;
        }
        if ((i3 & 384) == 0) {
            u22Var2 = u22Var;
            i4 |= wceVar2.h(u22Var2) ? 256 : 128;
        } else {
            u22Var2 = u22Var;
        }
        if ((i3 & 3072) == 0) {
            i4 |= (i3 & 4096) == 0 ? wceVar2.h(ahzVar) : wceVar2.j(ahzVar) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= wceVar2.f(i2) ? 16384 : 8192;
        }
        if ((196608 & i3) == 0) {
            function2 = function1;
            i4 |= wceVar2.j(function2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        } else {
            function2 = function1;
        }
        int i5 = i4;
        if (wceVar2.t0(i5 & 1, (74899 & i5) != 74898)) {
            o7l o7lVarC = phw.c(l7l.b, 1.0f);
            float fB0 = cn1.b0(wceVar2, i2);
            WeakHashMap weakHashMap = p530.x;
            cso csoVarN = ut3.N(0.0f, fB0, 0.0f, uq50.j(wsy.a(wceVar2).g, wceVar2).a(), 5);
            boolean z = ((i5 & SyslogConstants.LOG_ALERT) == 32) | ((458752 & i5) == 131072) | ((i5 & 896) == 256) | ((i5 & 7168) == 2048 || ((i5 & 4096) != 0 && wceVar2.j(ahzVar)));
            Object objO0 = wceVar2.o0();
            if (z || objO0 == qk5.a) {
                ai aiVar = new ai((Object) b42Var2, (Object) function2, (Object) u22Var2, (Object) ahzVar, (byte) 2);
                wceVar2.R0(aiVar);
                objO0 = aiVar;
            }
            wceVar = wceVar2;
            p45.d(o7lVarC, e1iVar, csoVarN, null, null, null, false, null, (Function1) objO0, wceVar, ((i5 << 3) & SyslogConstants.LOG_ALERT) | 6, 504);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yl(e1iVar, b42Var, u22Var, ahzVar, i2, function1, i3);
        }
    }

    public static vmh a0(v310 v310Var) {
        v310Var.getClass();
        if (v310Var instanceof t310) {
            return z7j.M((t310) v310Var);
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(v310Var);
        sb.append(", ");
        wg3.l(fbu.g(tos.a, v310Var.getClass(), sb));
        return null;
    }

    public static y210 a1(cut cutVar) {
        cutVar.getClass();
        if (cutVar instanceof vcw) {
            return ((vcw) cutVar).c0();
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(cutVar);
        sb.append(", ");
        wg3.l(fbu.g(tos.a, cutVar.getClass(), sb));
        return null;
    }

    public static final void b(a32 a32Var, u22 u22Var, rk5 rk5Var, int i2) {
        u22 u22Var2;
        wce wceVar;
        pk5 pk5Var;
        int i3;
        u22Var.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1594364872);
        int i4 = (wceVar2.h(a32Var) ? 4 : 2) | i2 | (wceVar2.h(u22Var) ? 32 : 16);
        if (!wceVar2.t0(i4 & 1, (i4 & 19) != 18)) {
            u22Var2 = u22Var;
            wceVar = wceVar2;
            wceVar.w0();
        } else if (a32Var.equals(y22.a)) {
            wceVar2.F0(-1118677012);
            wceVar2.w(false);
            u22Var2 = u22Var;
            wceVar = wceVar2;
        } else {
            if (!(a32Var instanceof z22)) {
                throw yjx.p(wceVar2, -1118678141, false);
            }
            wceVar2.F0(-1118674024);
            gsv gsvVar = gsv.e;
            zz1 zz1Var = zz1.RemoveArea;
            int i5 = i4 & SyslogConstants.LOG_ALERT;
            boolean z = i5 == 32;
            Object objO0 = wceVar2.o0();
            pk5 pk5Var2 = qk5.a;
            if (z || objO0 == pk5Var2) {
                pk5Var = pk5Var2;
                i3 = i5;
                ha haVar = new ha(0, u22Var, u22.class, "onRemoveDownloadDialogConfirm", "onRemoveDownloadDialogConfirm()V", 0, (byte) 22);
                wceVar2.R0(haVar);
                objO0 = haVar;
            } else {
                i3 = i5;
                pk5Var = pk5Var2;
            }
            Function0 function0 = (Function0) ((dfh) objO0);
            boolean z2 = i3 == 32;
            Object objO1 = wceVar2.o0();
            if (z2 || objO1 == pk5Var) {
                ha haVar2 = new ha(0, u22Var, u22.class, "onRemoveDownloadDialogDismiss", "onRemoveDownloadDialogDismiss()V", 0, (byte) 23);
                wceVar2.R0(haVar2);
                objO1 = haVar2;
            }
            Function0 function1 = (Function0) ((dfh) objO1);
            boolean z3 = i3 == 32;
            Object objO2 = wceVar2.o0();
            if (z3 || objO2 == pk5Var) {
                objO2 = new ha(0, u22Var, u22.class, "onRemoveDownloadDialogDismiss", "onRemoveDownloadDialogDismiss()V", 0, (byte) 24);
                u22Var2 = u22Var;
                wceVar2.R0(objO2);
            } else {
                u22Var2 = u22Var;
            }
            wceVar = wceVar2;
            gsvVar.p("", zz1Var, function0, function1, (Function0) ((dfh) objO2), wceVar, 196662);
            wceVar.w(false);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new vc(a32Var, u22Var2, i2, (byte) 23);
        }
    }

    public static final vmh b0(vmh vmhVar) {
        vmhVar.getClass();
        n0(vmhVar);
        vmh vmhVarB = ((c410) CollectionsKt.d0(vmhVar.R())).b();
        vmhVarB.getClass();
        return vmhVarB;
    }

    public static vcw b1(cbd cbdVar) {
        if (cbdVar instanceof zad) {
            return ((zad) cbdVar).d;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(cbdVar);
        sb.append(", ");
        wg3.l(fbu.g(tos.a, cbdVar.getClass(), sb));
        return null;
    }

    public static final void c(b32 b32Var, Function0 function0, o7l o7lVar, rk5 rk5Var, int i2) {
        b32Var.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1514359539);
        int i3 = i2 | (wceVar.h(b32Var) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | (wceVar.h(o7lVar) ? 256 : 128);
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            idu iduVarA = hdu.a(al6.b, jy9.l, wceVar, 0);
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
            uvh uvhVar = new uvh(1.0f, true);
            zfx.b.getClass();
            o7l o7lVarJ0 = ut3.J0(uvhVar, 0.0f, 0.0f, y29.G, 0.0f, 11);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarJ0);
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
            vlfVar.y(dpy.f(b32Var.a), null, null, null, riy.Size400, null, null, 0, 0, null, wceVar, 24576, 0, 1006);
            e78.d(wceVar, phw.g(l7l.b, y29.C));
            int i4 = b32Var.b;
            vlfVar.I(dpy.f(uq50.V(R.plurals.area_card_trails_text, i4, new Object[]{Integer.valueOf(i4)}, wceVar)), null, null, o29.d, uiy.Size200, 0, 0, null, null, null, wceVar, 24576, 0, 998);
            wceVar.w(true);
            yg8.f(b32Var.c, ry8.d, a8g.MEDIUM, function0, null, false, wceVar, ((i3 << 6) & 7168) | 384, 48);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new me(b32Var, function0, o7lVar, i2, HttpConstants.CR);
        }
    }

    public static od10 c0(zn4 zn4Var, s210 s210Var) {
        s210Var.getClass();
        if (zn4Var.Y(s210Var)) {
            return null;
        }
        if (s210Var instanceof c410) {
            return ((c410) s210Var).b().g0();
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(s210Var);
        sb.append(", ");
        wg3.l(fbu.g(tos.a, s210Var.getClass(), sb));
        return null;
    }

    public static zmh c1(zn4 zn4Var, zmh zmhVar) {
        if (zmhVar instanceof cut) {
            return zn4Var.o0((cut) zmhVar);
        }
        if (zmhVar instanceof cbd) {
            cbd cbdVar = (cbd) zmhVar;
            return zn4Var.F0(zn4Var.o0(zn4Var.e(cbdVar)), zn4Var.o0(zn4Var.f(cbdVar)));
        }
        k530.f("sealed");
        return null;
    }

    public static final void d(b42 b42Var, u22 u22Var, ahz ahzVar, rk5 rk5Var, int i2) {
        b42 b42Var2;
        u22 u22Var2;
        wce wceVar;
        pk5 pk5Var;
        int i3;
        Object objB;
        b42Var.getClass();
        u22Var.getClass();
        ahzVar.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-168959154);
        int i4 = i2 | (wceVar2.h(b42Var) ? 4 : 2) | (wceVar2.h(u22Var) ? 32 : 16) | (wceVar2.h(ahzVar) ? 256 : 128);
        byte b2 = 1;
        boolean z = false;
        if (wceVar2.t0(i4 & 1, (i4 & 147) != 146)) {
            int i5 = i4 & SyslogConstants.LOG_ALERT;
            boolean z2 = i5 == 32;
            Object objO0 = wceVar2.o0();
            pk5 pk5Var2 = qk5.a;
            if (z2 || objO0 == pk5Var2) {
                pk5Var = pk5Var2;
                ha haVar = new ha(0, u22Var, u22.class, "onBackClick", "onBackClick()V", 0, (byte) 25);
                wceVar2.R0(haVar);
                objO0 = haVar;
            } else {
                pk5Var = pk5Var2;
            }
            yg8.b(z, 1, wceVar2, (Function0) ((dfh) objO0), z);
            l7l l7lVar = l7l.b;
            o7l o7lVarY = o41.Y(phw.d(l7lVar, 1.0f));
            mx8 mx8Var = zfx.a;
            o7l o7lVarN = yg8.n(o7lVarY, py8.d.d(wceVar2), bb20.k);
            mok mokVarC = rj3.c(jy9.c, z);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarN);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, mokVarC, ik5.g);
            h7z.f(wceVar2, q2qVarP, ik5.f);
            h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar2, ik5.k);
            h7z.f(wceVar2, o7lVarF, ik5.d);
            e1i e1iVarA = h1i.a(z, z, wceVar2, 3);
            Object objO1 = wceVar2.o0();
            if (objO1 == pk5Var) {
                objO1 = b.b(z);
                wceVar2.R0(objO1);
            }
            hqw hqwVar = (hqw) objO1;
            Object objO2 = wceVar2.o0();
            if (objO2 == pk5Var) {
                objO2 = pqw.b(new sd1(e1iVarA, (byte) 2));
                wceVar2.R0(objO2);
            }
            w5x w5xVar = (w5x) objO2;
            w5x w5xVarO = ghj.O(e1iVarA, wceVar2, z);
            Object objO3 = wceVar2.o0();
            if (objO3 == pk5Var) {
                objO3 = b.b(z);
                wceVar2.R0(objO3);
            }
            hqw hqwVar2 = (hqw) objO3;
            boolean zF = wceVar2.f(b42Var.f.b.size());
            Object objO4 = wceVar2.o0();
            if (zF || objO4 == pk5Var) {
                i3 = i5;
                objB = pqw.b(new f32(b42Var, hqwVar2, hqwVar, w5xVarO, (byte) 0));
                wceVar2.R0(objB);
            } else {
                i3 = i5;
                objB = objO4;
            }
            w5x w5xVar2 = (w5x) objB;
            int iG = hqwVar.g();
            Object objO5 = wceVar2.o0();
            if (objO5 == pk5Var) {
                objO5 = new g32(hqwVar2, z);
                wceVar2.R0(objO5);
            }
            Function1 function1 = (Function1) objO5;
            int i6 = i4 << 3;
            a(e1iVarA, b42Var, u22Var, ahzVar, iG, function1, wceVar2, (i6 & 7168) | (i6 & SyslogConstants.LOG_ALERT) | 196608 | (i6 & 896));
            b42Var2 = b42Var;
            lpu lpuVar = b42Var2.e;
            float fFloatValue = ((Number) w5xVar2.getValue()).floatValue();
            Object objO6 = wceVar2.o0();
            if (objO6 == pk5Var) {
                objO6 = new g32(hqwVar, b2);
                wceVar2.R0(objO6);
            }
            int i7 = i3;
            r9j.s(lpuVar, u22Var, fFloatValue, (Function1) objO6, null, null, wceVar2, i3 | 3072, 48);
            if (b42Var2.i) {
                wceVar2.F0(-1149673261);
                boolean z3 = !((Boolean) w5xVar.getValue()).booleanValue();
                boolean z4 = i7 == 32 ? true : z;
                Object objO7 = wceVar2.o0();
                if (z4 || objO7 == pk5Var) {
                    objO7 = new ha(0, u22Var, u22.class, "onMapCtaClick", "onMapCtaClick()V", 0, (byte) 26);
                    u22Var2 = u22Var;
                    wceVar2.R0(objO7);
                } else {
                    u22Var2 = u22Var;
                }
                Function0 function0 = (Function0) ((dfh) objO7);
                zfx.b.getClass();
                float f2 = y29.H;
                o7l o7lVarA = fk3.a.a(l7lVar, jy9.j);
                WeakHashMap weakHashMap = p530.x;
                sao.n(z3, function0, f2, ut3.J0(o7lVarA, 0.0f, 0.0f, 0.0f, uq50.j(wsy.a(wceVar2).g, wceVar2).a(), 7), wceVar2, 6, 0);
                wceVar = wceVar2;
                wceVar.w(z);
            } else {
                u22Var2 = u22Var;
                wceVar = wceVar2;
                wceVar.F0(-1149266758);
                wceVar.w(z);
            }
            b(b42Var2.h, u22Var2, wceVar, i7);
            wceVar.w(true);
        } else {
            b42Var2 = b42Var;
            u22Var2 = u22Var;
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new h32(b42Var2, u22Var2, ahzVar, i2, (byte) 0);
        }
    }

    public static t310 d0(z210 z210Var) {
        z210Var.getClass();
        if (z210Var instanceof y210) {
            do4 do4VarC = ((y210) z210Var).C();
            if (do4VarC instanceof t310) {
                return (t310) do4VarC;
            }
            return null;
        }
        StringBuilder sbH = jg3.h("ClassicTypeSystemContext couldn't handle: ", z210Var, ", ");
        wg3.l(fbu.g(tos.a, z210Var.getClass(), sbH));
        return null;
    }

    public static vcw d1(cut cutVar, boolean z) {
        cutVar.getClass();
        if (cutVar instanceof vcw) {
            return ((vcw) cutVar).h0(z);
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(cutVar);
        sb.append(", ");
        wg3.l(fbu.g(tos.a, cutVar.getClass(), sb));
        return null;
    }

    public static final void e(final boolean z, final long j2, float f2, rk5 rk5Var, final int i2) {
        final float f3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(741189166);
        byte b2 = 4;
        int i3 = i2 | (wceVar.i(z) ? 4 : 2) | (wceVar.g(j2) ? 32 : 16) | 384;
        byte b3 = 0;
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            ipa ipaVarF = bpa.f(null, 3);
            w1b w1bVarG = bpa.g(null, 3);
            boolean z2 = (i3 & SyslogConstants.LOG_ALERT) == 32;
            Object objO0 = wceVar.o0();
            if (z2 || objO0 == qk5.a) {
                objO0 = new n9(j2, b2);
                wceVar.R0(objO0);
            }
            j740.g(z, ln1.p0(ln1.o0(l7l.b, (Function1) objO0), -36.0f, -36.0f), ipaVarF, w1bVarG, null, szr.K(-1504096506, wceVar, new z24(72.0f, b3)), wceVar, (i3 & 14) | 200064, 16);
            f3 = 72.0f;
        } else {
            wceVar.w0();
            f3 = f2;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2(j2, f3, i2, z) { // from class: a34
                public final /* synthetic */ boolean b;
                public final /* synthetic */ long c;
                public final /* synthetic */ float d;

                {
                    this.b = z;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(1);
                    d0f.e(this.b, this.c, this.d, (rk5) obj, iI0);
                    return Unit.a;
                }
            };
        }
    }

    public static List e0(v310 v310Var) {
        v310Var.getClass();
        if (v310Var instanceof t310) {
            List upperBounds = ((t310) v310Var).getUpperBounds();
            upperBounds.getClass();
            return upperBounds;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(v310Var);
        sb.append(", ");
        wg3.l(fbu.g(tos.a, v310Var.getClass(), sb));
        return null;
    }

    public static final void f(final ay6 ay6Var, uad uadVar, o7l o7lVar, rk5 rk5Var, int i2) {
        uadVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1523336605);
        int i3 = i2 | (wceVar.h(ay6Var) ? 4 : 2) | (wceVar.j(uadVar) ? 32 : 16) | (wceVar.h(o7lVar) ? 256 : 128);
        final byte b2 = 0;
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            uhl uhlVarU = hvo.u(uadVar.c.a, wceVar, 0);
            final byte b3 = 1;
            String str = (String) hvo.t(uadVar.h.g, "", null, null, null, wceVar, 48, 14).getValue();
            cik cikVar = uadVar.p;
            int i4 = i3 & 14;
            boolean z = i4 == 4;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                objO0 = new Function0() { // from class: xx6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        byte b4 = b2;
                        ay6 ay6Var2 = ay6Var;
                        switch (b4) {
                            case 0:
                                return ay6Var2.c;
                            default:
                                return ay6Var2.b;
                        }
                    }
                };
                wceVar.R0(objO0);
            }
            Function0 function0 = (Function0) objO0;
            boolean z2 = i4 == 4;
            Object objO1 = wceVar.o0();
            if (z2 || objO1 == pk5Var) {
                objO1 = new Function0() { // from class: xx6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        byte b4 = b3;
                        ay6 ay6Var2 = ay6Var;
                        switch (b4) {
                            case 0:
                                return ay6Var2.c;
                            default:
                                return ay6Var2.b;
                        }
                    }
                };
                wceVar.R0(objO1);
            }
            Function0 function1 = (Function0) objO1;
            Object objO2 = wceVar.o0();
            byte b4 = 21;
            if (objO2 == pk5Var) {
                objO2 = new nj5(b4);
                wceVar.R0(objO2);
            }
            Function0 function2 = (Function0) objO2;
            if ((i3 & SyslogConstants.LOG_ALERT) != 32 && !wceVar.j(uadVar)) {
                b3 = 0;
            }
            Object objO3 = wceVar.o0();
            if (b3 != 0 || objO3 == pk5Var) {
                objO3 = new yx6(uadVar, b2);
                wceVar.R0(objO3);
            }
            Function0 function3 = (Function0) objO3;
            Object objO4 = wceVar.o0();
            if (objO4 == pk5Var) {
                objO4 = new ys6((byte) 2);
                wceVar.R0(objO4);
            }
            Function1 function4 = (Function1) objO4;
            gh5 gh5VarK = szr.K(325463168, wceVar, new r0(ay6Var, (byte) 29));
            int i5 = uad.t;
            shj.c(uhlVarU, function0, function1, str, uadVar, function2, function3, function4, o7lVar, null, cikVar, null, null, gh5VarK, wceVar, ((i3 << 12) & 458752) | 102498304 | ((i3 << 21) & 1879048192));
            wceVar = wceVar;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new me((Object) ay6Var, (Object) uadVar, (Object) o7lVar, i2, (byte) 26);
        }
    }

    public static final List f0(vmh vmhVar) {
        vmhVar.getClass();
        n0(vmhVar);
        List listR = vmhVar.R();
        return listR.subList((m0(vmhVar) ? 1 : 0) + L(vmhVar), listR.size() - 1);
    }

    public static final void g(ntw ntwVar, String str, iyc iycVar, rk5 rk5Var, int i2) {
        ntwVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1758922530);
        b1 b1Var = wceVar.a;
        boolean z = b1Var instanceof toj;
        toj tojVar = z ? (toj) b1Var : null;
        if (tojVar == null) {
            k530.f("Illegal use of FillLayer inside unsupported composable function");
            return;
        }
        MapView mapView = tojVar.f;
        Object objD = d6e.d(773894976, -492369756, wceVar);
        pk5 pk5Var = qk5.a;
        if (objD == pk5Var) {
            mm5 mm5Var = new mm5(isg.y(h.b, wceVar));
            wceVar.R0(mm5Var);
            objD = mm5Var;
        }
        byte b2 = 0;
        wceVar.w(false);
        to6 to6Var = ((mm5) objD).b;
        wceVar.w(false);
        wceVar.G0(-492369756);
        Object objO0 = wceVar.o0();
        if (objO0 == pk5Var) {
            objO0 = new nth(mapView.getMapboxMapDeprecated(), "fill", str, ntwVar, to6Var);
            wceVar.R0(objO0);
        }
        wceVar.w(false);
        nth nthVar = (nth) objO0;
        wceVar.G0(1157296644);
        boolean zH = wceVar.h(nthVar);
        Object objO1 = wceVar.o0();
        byte b3 = 1;
        if (zH || objO1 == pk5Var) {
            objO1 = new hm4(nthVar, b3);
            wceVar.R0(objO1);
        }
        wceVar.w(false);
        Function0 function0 = (Function0) objO1;
        wceVar.G0(-548224868);
        if (!z) {
            al6.s0();
            throw null;
        }
        wceVar.B0();
        if (wceVar.S) {
            wceVar.o(function0);
        } else {
            wceVar.U0();
        }
        h7z.h(wceVar, ntwVar, new hyc(ntwVar, b2));
        h7z.h(wceVar, str, new jm4(str, b3));
        wceVar.G0(-1240606939);
        wceVar.A0(903417598, iycVar);
        iycVar.a(nthVar, wceVar, 6);
        uhl uhlVar = iycVar.a;
        wceVar.w(false);
        wceVar.w(false);
        wceVar.w(true);
        wceVar.w(false);
        ntwVar.a(wceVar, 8);
        wceVar.A0(-1120164527, (vsh) ((nqw) uhlVar).getValue());
        ((vsh) ((nqw) uhlVar).getValue()).f(mapView.getMapboxMapDeprecated(), str, wceVar, 8 | (i2 & SyslogConstants.LOG_ALERT));
        wceVar.w(false);
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new km4(ntwVar, str, iycVar, i2, (byte) 1);
    }

    public static v410 g0(s210 s210Var) {
        s210Var.getClass();
        if (s210Var instanceof c410) {
            sc20 sc20VarA = ((c410) s210Var).a();
            sc20VarA.getClass();
            return s7j.z(sc20VarA);
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(s210Var);
        sb.append(", ");
        wg3.l(fbu.g(tos.a, s210Var.getClass(), sb));
        return null;
    }

    public static final void h(j7i j7iVar, l8i l8iVar, Function0 function0, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-709389590);
        int i3 = i2 | 16 | (wceVar.j(function0) ? 256 : 128);
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            wceVar.y0();
            if ((i2 & 1) == 0 || wceVar.R()) {
                l8iVar = (l8i) wceVar.n(s5j.a);
            } else {
                wceVar.w0();
            }
            wceVar.x();
            if (j7iVar == j7i.ON_DESTROY) {
                k530.l("LifecycleEventEffect cannot be used to listen for Lifecycle.Event.ON_DESTROY, since Compose disposes of the composition before ON_DESTROY observers are invoked.");
                return;
            }
            uhl uhlVarN0 = al6.N0(function0, wceVar);
            boolean zH = wceVar.h(uhlVarN0) | wceVar.j(l8iVar);
            Object objO0 = wceVar.o0();
            if (zH || objO0 == qk5.a) {
                objO0 = new gd8((Object) l8iVar, (Object) j7iVar, (Object) uhlVarN0, (byte) 25);
                wceVar.R0(objO0);
            }
            isg.f(l8iVar, (Function1) objO0, wceVar);
        } else {
            wceVar.w0();
        }
        l8i l8iVar2 = l8iVar;
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zfc(j7iVar, l8iVar2, function0, i2, (byte) 19);
        }
    }

    public static v410 h0(v310 v310Var) {
        v310Var.getClass();
        if (v310Var instanceof t310) {
            sc20 sc20VarS = ((t310) v310Var).s();
            sc20VarS.getClass();
            return s7j.z(sc20VarS);
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(v310Var);
        sb.append(", ");
        wg3.l(fbu.g(tos.a, v310Var.getClass(), sb));
        return null;
    }

    public static final void i(Object obj, l8i l8iVar, Function1 function1, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1220373486);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.j(obj) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.j(function1) ? 256 : 128;
        }
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            wceVar.y0();
            if ((i2 & 1) == 0 || wceVar.R()) {
                l8iVar = (l8i) wceVar.n(s5j.a);
            } else {
                wceVar.w0();
            }
            int i4 = i3 & (-113);
            wceVar.x();
            boolean zH = wceVar.h(obj) | wceVar.h(l8iVar);
            Object objO0 = wceVar.o0();
            if (zH || objO0 == qk5.a) {
                objO0 = new r8i(l8iVar.getLifecycle());
                wceVar.R0(objO0);
            }
            k(l8iVar, (r8i) objO0, function1, wceVar, i4 & 896);
        } else {
            wceVar.w0();
        }
        l8i l8iVar2 = l8iVar;
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new x0a(obj, (Object) l8iVar2, (Object) function1, i2, (byte) 20);
        }
    }

    public static boolean i0(vmh vmhVar, evd evdVar) {
        evdVar.getClass();
        return vmhVar.getAnnotations().u0(evdVar);
    }

    public static final void j(Object obj, Object obj2, l8i l8iVar, Function1 function1, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(752680142);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.j(obj) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.j(obj2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar.j(function1) ? 2048 : 1024;
        }
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            wceVar.y0();
            if ((i2 & 1) == 0 || wceVar.R()) {
                l8iVar = (l8i) wceVar.n(s5j.a);
            } else {
                wceVar.w0();
            }
            int i4 = i3 & (-897);
            wceVar.x();
            boolean zH = wceVar.h(obj) | wceVar.h(obj2) | wceVar.h(l8iVar);
            Object objO0 = wceVar.o0();
            if (zH || objO0 == qk5.a) {
                objO0 = new r8i(l8iVar.getLifecycle());
                wceVar.R0(objO0);
            }
            k(l8iVar, (r8i) objO0, function1, wceVar, (i4 >> 3) & 896);
        } else {
            wceVar.w0();
        }
        l8i l8iVar2 = l8iVar;
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new omg(obj, obj2, (Object) l8iVar2, (Object) function1, i2, (byte) 7);
        }
    }

    public static boolean j0(v310 v310Var, z210 z210Var) {
        if (!(v310Var instanceof t310)) {
            StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb.append(v310Var);
            sb.append(", ");
            wg3.l(fbu.g(tos.a, v310Var.getClass(), sb));
            return false;
        }
        t310 t310Var = (t310) v310Var;
        if (z210Var == null ? true : z210Var instanceof y210) {
            return z7j.N(t310Var, (y210) z210Var, null);
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(t310Var);
        sb2.append(", ");
        wg3.l(fbu.g(tos.a, t310Var.getClass(), sb2));
        return false;
    }

    public static final void k(l8i l8iVar, r8i r8iVar, Function1 function1, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(912823238);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.j(l8iVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.j(r8iVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.j(function1) ? 256 : 128;
        }
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            boolean zJ = wceVar.j(r8iVar) | ((i3 & 896) == 256) | wceVar.j(l8iVar);
            Object objO0 = wceVar.o0();
            if (zJ || objO0 == qk5.a) {
                objO0 = new gd8((Object) l8iVar, (Object) r8iVar, (Object) function1, (byte) 24);
                wceVar.R0(objO0);
            }
            isg.e(l8iVar, r8iVar, (Function1) objO0, wceVar);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new x0a((Object) l8iVar, (Object) r8iVar, (Object) function1, i2, (byte) 22);
        }
    }

    public static boolean k0(cut cutVar, cut cutVar2) {
        cutVar.getClass();
        cutVar2.getClass();
        if (!(cutVar instanceof vcw)) {
            StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb.append(cutVar);
            sb.append(", ");
            wg3.l(fbu.g(tos.a, cutVar.getClass(), sb));
            return false;
        }
        if (cutVar2 instanceof vcw) {
            return ((vcw) cutVar).R() == ((vcw) cutVar2).R();
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(cutVar2);
        sb2.append(", ");
        wg3.l(fbu.g(tos.a, cutVar2.getClass(), sb2));
        return false;
    }

    public static final void l(Boolean bool, Object obj, l8i l8iVar, Function1 function1, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(696924721);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.j(bool) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.j(obj) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar.j(function1) ? 2048 : 1024;
        }
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            wceVar.y0();
            if ((i2 & 1) == 0 || wceVar.R()) {
                l8iVar = (l8i) wceVar.n(s5j.a);
            } else {
                wceVar.w0();
            }
            int i4 = i3 & (-897);
            wceVar.x();
            boolean zH = wceVar.h(bool) | wceVar.h(obj) | wceVar.h(l8iVar);
            Object objO0 = wceVar.o0();
            if (zH || objO0 == qk5.a) {
                objO0 = new y8i(l8iVar.getLifecycle());
                wceVar.R0(objO0);
            }
            m(l8iVar, (y8i) objO0, function1, wceVar, (i4 >> 3) & 896);
        } else {
            wceVar.w0();
        }
        l8i l8iVar2 = l8iVar;
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new omg((Object) bool, obj, (Object) l8iVar2, (Object) function1, i2, (byte) 6);
        }
    }

    public static boolean l0(z210 z210Var) {
        if (z210Var instanceof y210) {
            return zkh.J((y210) z210Var, j2x.a);
        }
        StringBuilder sbH = jg3.h("ClassicTypeSystemContext couldn't handle: ", z210Var, ", ");
        wg3.l(fbu.g(tos.a, z210Var.getClass(), sbH));
        return false;
    }

    public static final void m(l8i l8iVar, y8i y8iVar, Function1 function1, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(228371534);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.j(l8iVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.j(y8iVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.j(function1) ? 256 : 128;
        }
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            boolean zJ = wceVar.j(y8iVar) | ((i3 & 896) == 256) | wceVar.j(l8iVar);
            Object objO0 = wceVar.o0();
            if (zJ || objO0 == qk5.a) {
                objO0 = new gd8((Object) l8iVar, (Object) y8iVar, (Object) function1, (byte) 26);
                wceVar.R0(objO0);
            }
            isg.e(l8iVar, y8iVar, (Function1) objO0, wceVar);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new x0a((Object) l8iVar, (Object) y8iVar, (Object) function1, i2, (byte) 21);
        }
    }

    public static final boolean m0(vmh vmhVar) {
        vmhVar.getClass();
        return n0(vmhVar) && vmhVar.getAnnotations().B0(j2x.p) != null;
    }

    public static final void n(o7l o7lVar, bor borVar, gh5 gh5Var, rk5 rk5Var, int i2) {
        int i3;
        gh5 gh5Var2 = wv7.d;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-714464401);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(o7lVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.h(borVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.j(gh5Var2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar.j(gh5Var) ? 2048 : 1024;
        }
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = b.d(null, jy9.B);
                wceVar.R0(objO0);
            }
            n83 n83VarB = B(gh5Var2, wceVar, (i3 >> 6) & 14);
            isg.b(borVar.a(n83VarB), szr.K(274270255, wceVar, new oa(o7lVar, objO0, (Object) gh5Var, (Object) n83VarB, (byte) 8)), wceVar, 56);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new fe((Object) o7lVar, (Object) borVar, (Object) gh5Var, i2, (byte) 12);
        }
    }

    public static final boolean n0(vmh vmhVar) {
        a5e a5eVarX;
        vmhVar.getClass();
        do4 do4VarC = vmhVar.c0().C();
        if (do4VarC == null) {
            return false;
        }
        if ((do4VarC instanceof x9l) && zkh.K(do4VarC)) {
            int i2 = y69.a;
            fvd fvdVarF = w69.f(do4VarC);
            fvdVarF.getClass();
            a5eVarX = X(fvdVarF);
        } else {
            a5eVarX = null;
        }
        return Intrinsics.f(a5eVarX, w4e.d) || Intrinsics.f(a5eVarX, z4e.d);
    }

    public static boolean o0(z210 z210Var) {
        z210Var.getClass();
        if (z210Var instanceof y210) {
            return ((y210) z210Var).C() instanceof x9l;
        }
        StringBuilder sbH = jg3.h("ClassicTypeSystemContext couldn't handle: ", z210Var, ", ");
        wg3.l(fbu.g(tos.a, z210Var.getClass(), sbH));
        return false;
    }

    public static final void p(pp9 pp9Var, mpd mpdVar) {
        pp9Var.d1();
        pp9Var.f1(mpdVar);
    }

    public static boolean p0(z210 z210Var) {
        if (z210Var instanceof y210) {
            do4 do4VarC = ((y210) z210Var).C();
            x9l x9lVar = do4VarC instanceof x9l ? (x9l) do4VarC : null;
            return (x9lVar == null || !s2j.X(x9lVar) || x9lVar.L() == ln4.ENUM_ENTRY || x9lVar.L() == ln4.ANNOTATION_CLASS) ? false : true;
        }
        wg3.l(fbu.g(tos.a, z210Var.getClass(), jg3.h("ClassicTypeSystemContext couldn't handle: ", z210Var, ", ")));
        return false;
    }

    public static final int q(LogRecord logRecord) {
        int iIntValue = logRecord.getLevel().intValue();
        Level level = Level.INFO;
        if (iIntValue > level.intValue()) {
            return 5;
        }
        return logRecord.getLevel().intValue() == level.intValue() ? 4 : 3;
    }

    public static boolean q0(z210 z210Var) {
        if (z210Var instanceof y210) {
            return ((y210) z210Var).E();
        }
        StringBuilder sbH = jg3.h("ClassicTypeSystemContext couldn't handle: ", z210Var, ", ");
        wg3.l(fbu.g(tos.a, z210Var.getClass(), sbH));
        return false;
    }

    public static final void r(fr00 fr00Var, Function1 function1) {
        if (function1.invoke(fr00Var) != er00.ContinueTraversal) {
            return;
        }
        gr00.g(fr00Var, function1);
    }

    public static boolean r0(zmh zmhVar) {
        zmhVar.getClass();
        if (zmhVar instanceof vmh) {
            return hzg.D((vmh) zmhVar);
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(zmhVar);
        sb.append(", ");
        wg3.l(fbu.g(tos.a, zmhVar.getClass(), sb));
        return false;
    }

    public static final void s(View view) {
        Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(view.getContext(), R.animator.heart_beat_animator);
        animatorLoadAnimator.setStartDelay(700L);
        animatorLoadAnimator.setTarget(view);
        animatorLoadAnimator.start();
    }

    public static final boolean s0(vcw vcwVar) {
        vcwVar.getClass();
        do4 do4VarC = vcwVar.c0().C();
        a5e a5eVarX = null;
        if (do4VarC != null && (do4VarC instanceof x9l) && zkh.K(do4VarC)) {
            int i2 = y69.a;
            fvd fvdVarF = w69.f(do4VarC);
            fvdVarF.getClass();
            a5eVarX = X(fvdVarF);
        }
        return Intrinsics.f(a5eVarX, w4e.d);
    }

    public static boolean t(z210 z210Var, z210 z210Var2) {
        z210Var.getClass();
        z210Var2.getClass();
        if (!(z210Var instanceof y210)) {
            StringBuilder sbH = jg3.h("ClassicTypeSystemContext couldn't handle: ", z210Var, ", ");
            wg3.l(fbu.g(tos.a, z210Var.getClass(), sbH));
            return false;
        }
        if (z210Var2 instanceof y210) {
            return z210Var.equals(z210Var2);
        }
        StringBuilder sbH2 = jg3.h("ClassicTypeSystemContext couldn't handle: ", z210Var2, ", ");
        wg3.l(fbu.g(tos.a, z210Var2.getClass(), sbH2));
        return false;
    }

    public static boolean t0(z210 z210Var) {
        z210Var.getClass();
        if (z210Var instanceof y210) {
            do4 do4VarC = ((y210) z210Var).C();
            x9l x9lVar = do4VarC instanceof x9l ? (x9l) do4VarC : null;
            return (x9lVar != null ? x9lVar.k0() : null) instanceof kmg;
        }
        wg3.l(fbu.g(tos.a, z210Var.getClass(), jg3.h("ClassicTypeSystemContext couldn't handle: ", z210Var, ", ")));
        return false;
    }

    public static int u(zmh zmhVar) {
        zmhVar.getClass();
        if (zmhVar instanceof vmh) {
            return ((vmh) zmhVar).R().size();
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(zmhVar);
        sb.append(", ");
        wg3.l(fbu.g(tos.a, zmhVar.getClass(), sb));
        return 0;
    }

    public static boolean u0(z210 z210Var) {
        z210Var.getClass();
        if (z210Var instanceof y210) {
            return z210Var instanceof bvg;
        }
        StringBuilder sbH = jg3.h("ClassicTypeSystemContext couldn't handle: ", z210Var, ", ");
        wg3.l(fbu.g(tos.a, z210Var.getClass(), sbH));
        return false;
    }

    public static r210 v(cut cutVar) {
        cutVar.getClass();
        if (cutVar instanceof vcw) {
            return (r210) cutVar;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(cutVar);
        sb.append(", ");
        wg3.l(fbu.g(tos.a, cutVar.getClass(), sb));
        return null;
    }

    public static boolean v0(z210 z210Var) {
        if (z210Var instanceof y210) {
            return z210Var instanceof iyg;
        }
        StringBuilder sbH = jg3.h("ClassicTypeSystemContext couldn't handle: ", z210Var, ", ");
        wg3.l(fbu.g(tos.a, z210Var.getClass(), sbH));
        return false;
    }

    public static c94 w(zn4 zn4Var, xcw xcwVar) {
        if (xcwVar instanceof vcw) {
            if (xcwVar instanceof zcw) {
                return zn4Var.n0(((zcw) xcwVar).c);
            }
            if (xcwVar instanceof r0n) {
                return (r0n) xcwVar;
            }
            return null;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(xcwVar);
        sb.append(", ");
        wg3.l(fbu.g(tos.a, xcwVar.getClass(), sb));
        return null;
    }

    public static boolean w0(vrb vrbVar) {
        vrbVar.getClass();
        return vrbVar.j.contains(rrb.List);
    }

    public static kt8 x(cut cutVar) {
        cutVar.getClass();
        if (cutVar instanceof vcw) {
            if (cutVar instanceof kt8) {
                return (kt8) cutVar;
            }
            return null;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(cutVar);
        sb.append(", ");
        wg3.l(fbu.g(tos.a, cutVar.getClass(), sb));
        return null;
    }

    public static boolean x0(zmh zmhVar) {
        zmhVar.getClass();
        return (zmhVar instanceof vcw) && ((vcw) zmhVar).d0();
    }

    public static zad y(zmh zmhVar) {
        zmhVar.getClass();
        if (zmhVar instanceof vmh) {
            od10 od10VarG0 = ((vmh) zmhVar).g0();
            if (od10VarG0 instanceof zad) {
                return (zad) od10VarG0;
            }
            return null;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(zmhVar);
        sb.append(", ");
        wg3.l(fbu.g(tos.a, zmhVar.getClass(), sb));
        return null;
    }

    public static final boolean y0(Constructor constructor) {
        Class<?>[] parameterTypes = constructor.getParameterTypes();
        parameterTypes.getClass();
        for (Class<?> cls : parameterTypes) {
            if (cls.getName().equals(pdh.a.a.a)) {
                return true;
            }
        }
        return false;
    }

    public static vcw z(zmh zmhVar) {
        zmhVar.getClass();
        if (zmhVar instanceof vmh) {
            od10 od10VarG0 = ((vmh) zmhVar).g0();
            if (od10VarG0 instanceof vcw) {
                return (vcw) od10VarG0;
            }
            return null;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(zmhVar);
        sb.append(", ");
        wg3.l(fbu.g(tos.a, zmhVar.getClass(), sb));
        return null;
    }

    public static boolean z0(z210 z210Var) {
        z210Var.getClass();
        if (z210Var instanceof y210) {
            return zkh.J((y210) z210Var, j2x.b);
        }
        StringBuilder sbH = jg3.h("ClassicTypeSystemContext couldn't handle: ", z210Var, ", ");
        wg3.l(fbu.g(tos.a, z210Var.getClass(), sbH));
        return false;
    }

    public boolean F(g3 g3Var, t2 t2Var, t2 t2Var2) {
        synchronized (g3Var) {
            try {
                if (g3Var.c != t2Var) {
                    return false;
                }
                g3Var.c = t2Var2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean G(g3 g3Var, Object obj, Object obj2) {
        synchronized (g3Var) {
            try {
                if (g3Var.b != obj) {
                    return false;
                }
                g3Var.b = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean H(g3 g3Var, e3 e3Var, e3 e3Var2) {
        synchronized (g3Var) {
            try {
                if (g3Var.d != e3Var) {
                    return false;
                }
                g3Var.d = e3Var2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract void N0(ryi ryiVar);

    public abstract void O0(Object obj);

    public t2 S(g3 g3Var) {
        t2 t2Var;
        t2 t2Var2 = t2.d;
        synchronized (g3Var) {
            try {
                t2Var = g3Var.c;
                if (t2Var != t2Var2) {
                    g3Var.c = t2Var2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return t2Var;
    }

    public void S0(e3 e3Var, e3 e3Var2) {
        e3Var.b = e3Var2;
    }

    public e3 T(g3 g3Var) {
        e3 e3Var;
        e3 e3Var2 = e3.c;
        synchronized (g3Var) {
            try {
                e3Var = g3Var.d;
                if (e3Var != e3Var2) {
                    g3Var.d = e3Var2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return e3Var;
    }

    public void T0(e3 e3Var, Thread thread) {
        e3Var.a = thread;
    }
}
