package defpackage;

import android.content.ComponentName;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Debug;
import androidx.fragment.app.y;
import com.alltrails.alltrails.ui.activityMap.ActivityMapActivity;
import com.alltrails.alltrails.ui.map.MapPageContext;
import com.alltrails.alltrails.ui.map.mapviewcontrols.bottomsheet.mapoptions.l;
import com.alltrails.alltrails.ui.map.mapviewcontrols.bottomsheet.mapoptions.m;
import com.alltrails.alltrails.ui.sharing.BaseShareFragment;
import com.alltrails.ar.finder.data.android.worker.ArPoiDownloadWorker;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.regex.Pattern;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class z0 extends v4e implements Function1 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(BaseShareFragment baseShareFragment) {
        super(1, baseShareFragment, BaseShareFragment.class, "handleOverlayImage", "handleOverlayImage(Landroid/graphics/Bitmap;)V", 0);
        this.b = (byte) 22;
    }

    /* JADX WARN: Code duplicated, block: B:165:0x05a8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:166:0x05aa A[LOOP:5: B:154:0x055c->B:166:0x05aa, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:211:0x05af A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v9, types: [java.util.Map] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        agl aglVar;
        Object value;
        qg8 qg8Var;
        Object value2;
        xsk xskVar;
        Object value3;
        String packageName;
        ca10 ca10Var;
        byte b = 7;
        byte b2 = 2;
        byte b3 = 0;
        ?? r9 = 0;
        tl5 tl5Var = null;
        switch (this.b) {
            case 0:
                obj.getClass();
                a1 a1Var = (a1) this.receiver;
                evd evdVarD = a1Var.d(obj);
                if (evdVarD == null) {
                    return null;
                }
                if (cbh.n.contains(evdVarD)) {
                    aglVar = agl.READ_ONLY;
                } else {
                    if (!cbh.o.contains(evdVarD)) {
                        return null;
                    }
                    aglVar = agl.MUTABLE;
                }
                z5t z5tVar = (z5t) ((c1) a1Var.a.e).invoke(evdVarD);
                if (z5tVar.isIgnore()) {
                    return null;
                }
                if (!z5tVar.isWarning() || a1Var.h()) {
                    return new l730(aglVar, z5tVar.isWarning());
                }
                return null;
            case 1:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                v1 v1Var = (v1) this.receiver;
                qgl qglVar = v1Var.E;
                if (zBooleanValue) {
                    v1Var.m1();
                } else {
                    if (v1Var.r != null) {
                        Object[] objArr = qglVar.c;
                        long[] jArr = qglVar.a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i = 0;
                            while (true) {
                                long j = jArr[i];
                                if ((((~j) << b) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i2 = 8;
                                    int i3 = 8 - ((~(i - length)) >>> 31);
                                    int i4 = 0;
                                    while (i4 < i3) {
                                        if ((j & 255) < 128) {
                                            ln1.f0(v1Var.Q0(), null, null, new t1(v1Var, (c4r) objArr[(i << 3) + i4], r9, b3), 3);
                                        }
                                        j >>= i2;
                                        i4++;
                                        i2 = i2;
                                    }
                                    if (i3 == i2) {
                                        if (i != length) {
                                            i++;
                                            b = 7;
                                        }
                                    }
                                } else if (i != length) {
                                    i++;
                                    b = 7;
                                }
                            }
                        }
                        c4r c4rVar = v1Var.G;
                        if (c4rVar != null) {
                            ln1.f0(v1Var.Q0(), null, null, new t1(v1Var, c4rVar, r9, (byte) 1), 3);
                        }
                    }
                    qglVar.a();
                    v1Var.G = null;
                    v1Var.n1();
                }
                return Unit.a;
            case 2:
                ((pks) this.receiver).a(((Number) obj).intValue());
                return Unit.a;
            case 3:
                fbd fbdVar = (fbd) obj;
                fbdVar.getClass();
                ActivityMapActivity activityMapActivity = (ActivityMapActivity) this.receiver;
                int i5 = ActivityMapActivity.w;
                wvh wvhVar = activityMapActivity.r;
                if (wvhVar == null) {
                    Intrinsics.l("showMapOptionsBottomSheetDialog");
                    throw null;
                }
                Object obj2 = wvhVar.get();
                obj2.getClass();
                l lVar = (l) obj2;
                y supportFragmentManager = activityMapActivity.getSupportFragmentManager();
                supportFragmentManager.getClass();
                Resources resources = activityMapActivity.getResources();
                resources.getClass();
                fio fioVar = new fio(resources, (xak) activityMapActivity.H().e, (kho) activityMapActivity.H().d, -1L, (g4y) activityMapActivity.H().j);
                String layerUid = fbdVar.a;
                if (layerUid == null) {
                    y50.Companion.getClass();
                    layerUid = y50.h.getLayerUid();
                }
                ((m) lVar).a(supportFragmentManager, -1L, fioVar, null, layerUid, false, false, MapPageContext.ListView, true, null, false);
                return Unit.a;
            case 4:
                aa9.a(((kk8) ((cl) this.receiver)).d.j, ((Boolean) obj).booleanValue());
                return Unit.a;
            case 5:
                qw8 qw8Var = (qw8) obj;
                qw8Var.getClass();
                ((jw8) this.receiver).b(qw8Var);
                return Unit.a;
            case 6:
                h01 h01Var = (h01) obj;
                h01Var.getClass();
                n01 n01Var = (n01) this.receiver;
                n01Var.getClass();
                sg8 sg8Var = n01Var.c;
                qg8 qg8Var2 = qg8.AnalyticsEvents;
                boolean z = h01Var.a;
                sg8Var.getClass();
                qg8Var2.getClass();
                e6x e6xVar = sg8Var.a;
                do {
                    value = e6xVar.getValue();
                    qg8Var = (qg8) value;
                    if (z) {
                        qg8Var = qg8Var2;
                    } else if (qg8Var == qg8Var2) {
                        qg8Var = qg8.None;
                    }
                } while (!e6xVar.k(value, qg8Var));
                return Unit.a;
            case 7:
                y60 y60Var = (y60) obj;
                y60Var.getClass();
                wxs wxsVar = (wxs) this.receiver;
                wxsVar.getClass();
                wxsVar.b.invoke(y60Var);
                return Unit.a;
            case 8:
                y60 y60Var2 = (y60) obj;
                y60Var2.getClass();
                wxs wxsVar2 = (wxs) this.receiver;
                wxsVar2.getClass();
                wxsVar2.c.invoke(y60Var2);
                return Unit.a;
            case 9:
                String str = (String) obj;
                str.getClass();
                ((cps) this.receiver).getClass();
                String strQuote = Pattern.quote(str);
                strQuote.getClass();
                return strQuote;
            case 10:
                djl djlVar = (djl) obj;
                djlVar.getClass();
                cv1 cv1Var = (cv1) this.receiver;
                cv1Var.getClass();
                cv1Var.c.z(djlVar);
                return Unit.a;
            case 11:
                long j2 = ((v30) obj).a;
                boq boqVar = (boq) this.receiver;
                boqVar.getClass();
                ln1.f0(a930.G(boqVar), null, null, new pa1(boqVar, j2, null, (byte) 27), 3);
                return Unit.a;
            case 12:
                ((boq) this.receiver).G6(((Boolean) obj).booleanValue());
                return Unit.a;
            case 13:
                String str2 = (String) obj;
                str2.getClass();
                boq boqVar2 = (boq) this.receiver;
                boqVar2.getClass();
                ln1.f0(a930.G(boqVar2), null, null, new riq(boqVar2, str2, (Continuation) r9, b2), 3);
                return Unit.a;
            case 14:
                ((boq) this.receiver).c6(((v30) obj).a);
                return Unit.a;
            case 15:
                py1 py1Var = (py1) obj;
                py1Var.getClass();
                qy1 qy1Var = (qy1) this.receiver;
                qy1Var.getClass();
                if (!py1Var.equals(py1.a)) {
                    k530.a();
                    return null;
                }
                ox50 ox50Var = qy1Var.c;
                oh9 oh9Var = new oh9(ArPoiDownloadWorker.class);
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                l0n l0nVar = l0n.CONNECTED;
                l0nVar.getClass();
                ((t930) oh9Var.b).j = new a96(l0nVar, false, false, false, false, -1L, -1L, CollectionsKt.Q0(linkedHashSet));
                HashMap map = new HashMap();
                map.put("WORKER_CLASS_KEY", "ArPoiDownloadWorker");
                z58 z58Var = new z58(map);
                z58.e(z58Var);
                ((t930) oh9Var.b).e = z58Var;
                ((Set) oh9Var.d).add("ArPoiDownloadWorker");
                ((y830) ((wvh) ox50Var.c).get()).c("ArPoiDownloadWorker", v1b.REPLACE, oh9Var.b());
                return Unit.a;
            case 16:
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                zpk zpkVar = (zpk) this.receiver;
                zpkVar.getClass();
                b6x b6xVar = zpkVar.d;
                b6xVar.getClass();
                e6x e6xVar2 = b6xVar.c;
                do {
                    value2 = e6xVar2.getValue();
                    ((xsk) b6xVar.U4()).getClass();
                    ysk yskVar = zpkVar.g;
                    xskVar = (xsk) b6xVar.d.b.getValue();
                    yskVar.getClass();
                    xskVar.getClass();
                } while (!e6xVar2.k(value2, xsk.c(xskVar, false, zBooleanValue2, false, 5)));
                return Unit.a;
            case 17:
                mm2 mm2Var = (mm2) obj;
                mm2Var.getClass();
                zpk zpkVar2 = (zpk) this.receiver;
                hz0 hz0Var = zpkVar2.f;
                dl20 dl20Var = zpkVar2.c;
                b3 = mm2Var instanceof km2 ? (byte) 0 : mm2Var instanceof lm2 ? (byte) 1 : (byte) -2;
                byte b4 = 29;
                if (b3 == 0) {
                    dl20Var.getClass();
                    aqy aqyVar = new aqy(((xsk) zpkVar2.d.d.b.getValue()).c);
                    qxa qxaVar = dl20Var.c;
                    if (qxaVar != null) {
                        ((p8b) qxaVar).b(aqyVar);
                    }
                    ln1.f0(a930.G(dl20Var), null, null, new qs00(dl20Var, aqyVar, (Continuation) r9, b4), 3);
                    hz0Var.b(new bbw(gt0.Facebook));
                } else {
                    if (b3 != 1) {
                        k530.a();
                        return null;
                    }
                    dl20Var.getClass();
                    qxa qxaVar2 = dl20Var.c;
                    bqy bqyVar = bqy.a;
                    if (qxaVar2 != null) {
                        ((p8b) qxaVar2).b(bqyVar);
                    }
                    ln1.f0(a930.G(dl20Var), null, null, new qs00(dl20Var, bqyVar, (Continuation) r9, b4), 3);
                    String strZ = s39.z("Login Google Attempt");
                    HashMap map2 = new HashMap();
                    r01.d(fbu.k("automatic", map2, "false", strZ), map2.isEmpty() ? 0 : new HashMap(map2));
                    hz0Var.b(new bbw(gt0.Google));
                }
                return Unit.a;
            case 18:
                v13 v13Var = (v13) obj;
                v13Var.getClass();
                ((pk2) this.receiver).B6(v13Var);
                return Unit.a;
            case 19:
                ((yk2) obj).getClass();
                al2 al2Var = (al2) this.receiver;
                al2Var.getClass();
                hjf hjfVar = al2Var.c;
                hjfVar.a.setValue(hjfVar, hjf.b[0], Boolean.TRUE);
                jjf jjfVar = al2Var.d;
                jjfVar.a.setValue(jjfVar, jjf.b[0], Boolean.FALSE);
                e6x e6xVar3 = al2Var.e;
                do {
                    value3 = e6xVar3.getValue();
                } while (!e6xVar3.k(value3, new zk2(((Boolean) hjfVar.a.getValue(hjfVar, hjf.b[0])).booleanValue(), ((Boolean) jjfVar.a.getValue(jjfVar, jjf.b[0])).booleanValue())));
                return Unit.a;
            case 20:
                ym ymVar = (ym) obj;
                ymVar.getClass();
                ((ip2) this.receiver).c(ymVar);
                return Unit.a;
            case 21:
                ComponentName componentName = (ComponentName) obj;
                BaseShareFragment baseShareFragment = (BaseShareFragment) this.receiver;
                dgh[] dghVarArr = BaseShareFragment.r;
                hz0 hz0VarE0 = baseShareFragment.e0();
                if (componentName == null || (packageName = componentName.getPackageName()) == null) {
                    packageName = "Unknown";
                }
                hz0VarE0.b(new lyv(packageName, null, null, null, baseShareFragment.g0(), 466));
                return Unit.a;
            case 22:
                Bitmap bitmap = (Bitmap) obj;
                bitmap.getClass();
                BaseShareFragment baseShareFragment2 = (BaseShareFragment) this.receiver;
                dgh[] dghVarArr2 = BaseShareFragment.r;
                baseShareFragment2.h0().e.setImageBitmap(bitmap);
                return Unit.a;
            case 23:
                boolean zBooleanValue3 = ((Boolean) obj).booleanValue();
                r93 r93Var = (r93) this.receiver;
                for (ggc ggcVar : r93Var.d) {
                    Iterator it = ((ea10) r93Var.e.b.getValue()).a.b.iterator();
                    do {
                        if (!it.hasNext()) {
                            wg3.r("Collection contains no element matching the predicate.");
                            return null;
                        }
                        ca10Var = (ca10) it.next();
                    } while (ca10Var.a != ggcVar);
                    boolean z2 = ca10Var.c == da10.Low;
                    if (zBooleanValue3 && z2) {
                        r93Var.B6(ggcVar, zBooleanValue3);
                    } else if (!zBooleanValue3) {
                        r93Var.B6(ggcVar, zBooleanValue3);
                    }
                }
                return Unit.a;
            case 24:
                long jLongValue = ((Number) obj).longValue();
                te3 te3Var = (te3) this.receiver;
                te3Var.k.set(jLongValue);
                if (!Debug.isDebuggerConnected() && !Debug.waitingForDebugger() && te3Var.i.getAndSet(false)) {
                    te3Var.d.d(rqy.UNBLOCKED, jLongValue);
                }
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                String str3 = (String) obj;
                str3.getClass();
                ((ap3) this.receiver).getClass();
                return ap3.a(str3);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return ((vf4) this.receiver).a((Continuation) obj);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ngv ngvVar = (ngv) obj;
                ngvVar.getClass();
                lg4 lg4Var = (lg4) this.receiver;
                lg4Var.getClass();
                ln1.f0(a930.G(lg4Var), null, null, new le3(lg4Var, ngvVar, (Continuation) r9, b), 3);
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                z8v z8vVar = (z8v) obj;
                z8vVar.getClass();
                ((lg4) this.receiver).C6(z8vVar);
                return Unit.a;
            default:
                jt3 jt3Var = (jt3) obj;
                jt3Var.getClass();
                xq4 xq4Var = (xq4) this.receiver;
                xq4Var.getClass();
                hw hwVar = jt3Var.e;
                hwVar.getClass();
                m4f m4fVarB = ((l4f) hwVar.invoke()).b();
                tl5 tl5Var2 = xq4Var.A;
                if (tl5Var2 != null) {
                    hw hwVar2 = jt3Var.e;
                    hwVar2.getClass();
                    m4f m4fVarB2 = ((l4f) hwVar2.invoke()).b();
                    o4f o4fVar = m4fVarB2.a;
                    if (o4fVar.g() != 2) {
                        o4fVar.M(2);
                    }
                    tl5Var2.q = m4fVarB2;
                    tl5Var = tl5Var2;
                }
                p45 p45VarA = xq4Var.s.a(jt3Var.b.e(), jt3Var.b.getLayoutDirection(), jt3Var);
                khg.B0(m4fVarB, p45VarA);
                xi4 xi4Var = new xi4((byte) 5);
                huh layoutDirection = jt3Var.b.getLayoutDirection();
                long jE = jt3Var.b.e();
                long jIntBitsToFloat = (((long) ((int) Float.intBitsToFloat((int) (jE >> 32)))) << 32) | (((long) ((int) Float.intBitsToFloat((int) (jE & 4294967295L)))) & 4294967295L);
                dvh dvhVar = jt3Var.d;
                dvhVar.getClass();
                rt60 rt60Var = dvhVar.b.c;
                dvhVar.l(jIntBitsToFloat, m4fVarB, new it3(xi4Var, dvhVar, jt3Var, layoutDirection, rt60Var.m(), rt60Var.n()));
                v71 v71Var = xq4Var.B;
                v71Var.a.rewind();
                o41.d(v71Var, p45VarA);
                xq4Var.w = xq4Var.s;
                return jt3Var.a(new lr((Object) m4fVarB, (Object) xq4Var, (Object) tl5Var, (byte) 17));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(v1 v1Var) {
        super(1, v1Var, v1.class, "onFocusChange", "onFocusChange(Z)V", 0);
        this.b = (byte) 1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z0(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.b = b;
    }
}
