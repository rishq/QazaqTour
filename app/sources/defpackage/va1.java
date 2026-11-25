package defpackage;

import android.os.Parcelable;
import com.qazaqtour.qazaqtour.R;
import com.mapbox.geojson.Point;
import com.mapbox.maps.CameraState;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.extension.compose.MapState$Holder;
import com.mapbox.maps.plugin.gestures.generated.GesturesSettings;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.UUID;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import me.saket.telephoto.zoomable.internal.ZoomableSavedState;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class va1 extends unh implements Function2 {
    public static final va1 A;
    public static final va1 B;
    public static final va1 C;
    public static final va1 D;
    public static final va1 E;
    public static final va1 F;
    public static final va1 G;
    public static final va1 H;
    public static final va1 I;
    public static final va1 J;
    public static final va1 K;
    public static final va1 L;
    public static final va1 i;
    public static final va1 j;
    public static final va1 k;
    public static final va1 l;
    public static final va1 m;
    public static final va1 n;
    public static final va1 o;
    public static final va1 p;
    public static final va1 q;
    public static final va1 r;
    public static final va1 s;
    public static final va1 t;
    public static final va1 u;
    public static final va1 v;
    public static final va1 w;
    public static final va1 x;
    public static final va1 y;
    public static final va1 z;
    public final /* synthetic */ byte h;

    static {
        int i2 = 2;
        i = new va1(i2, (byte) 0);
        j = new va1(i2, (byte) 1);
        k = new va1(i2, (byte) 2);
        l = new va1(i2, (byte) 3);
        m = new va1(i2, (byte) 4);
        n = new va1(i2, (byte) 5);
        o = new va1(i2, (byte) 6);
        p = new va1(i2, (byte) 7);
        q = new va1(i2, (byte) 8);
        r = new va1(i2, (byte) 9);
        s = new va1(i2, (byte) 10);
        t = new va1(i2, (byte) 11);
        u = new va1(i2, (byte) 12);
        v = new va1(i2, HttpConstants.CR);
        w = new va1(i2, (byte) 14);
        x = new va1(i2, (byte) 15);
        y = new va1(i2, (byte) 16);
        z = new va1(i2, (byte) 17);
        A = new va1(i2, (byte) 18);
        B = new va1(i2, (byte) 19);
        C = new va1(i2, (byte) 20);
        D = new va1(i2, (byte) 21);
        E = new va1(i2, (byte) 22);
        F = new va1(i2, (byte) 23);
        G = new va1(i2, (byte) 24);
        H = new va1(i2, (byte) 25);
        I = new va1(i2, (byte) 26);
        J = new va1(i2, (byte) 27);
        K = new va1(i2, (byte) 28);
        L = new va1(i2, (byte) 29);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ va1(int i2, byte b) {
        super(i2);
        this.h = b;
    }

    /* JADX WARN: Code duplicated, block: B:110:0x0358  */
    /* JADX WARN: Code duplicated, block: B:119:0x037e  */
    /* JADX WARN: Code duplicated, block: B:128:0x03b4  */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ZoomableSavedState.StateRestorerInfo stateRestorerInfo;
        boolean z2 = false;
        switch (this.h) {
            case 0:
                szr.O((bvh) obj).setResetBlock((Function1) obj2);
                return Unit.a;
            case 1:
                szr.O((bvh) obj).setUpdateBlock((Function1) obj2);
                return Unit.a;
            case 2:
                szr.O((bvh) obj).setReleaseBlock((Function1) obj2);
                return Unit.a;
            case 3:
                roa roaVar = (roa) obj2;
                return Boolean.valueOf(((roa) obj) == roaVar && roaVar == roa.PostExit);
            case 4:
                String str = (String) obj;
                m7l m7lVar = (m7l) obj2;
                if (str.length() == 0) {
                    return m7lVar.toString();
                }
                return str + ", " + m7lVar;
            case 5:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Number) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (!wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    wceVar.w0();
                }
                return Unit.a;
            case 6:
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Number) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (!wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    wceVar2.w0();
                }
                return Unit.a;
            case 7:
                rk5 rk5Var3 = (rk5) obj;
                if ((((Number) obj2).intValue() & 11) == 2) {
                    wce wceVar3 = (wce) rk5Var3;
                    if (wceVar3.W()) {
                        wceVar3.w0();
                    }
                }
                return Unit.a;
            case 8:
                rk5 rk5Var4 = (rk5) obj;
                if ((((Number) obj2).intValue() & 11) == 2) {
                    wce wceVar4 = (wce) rk5Var4;
                    if (wceVar4.W()) {
                        wceVar4.w0();
                    } else {
                        wmy.c(uq50.d0(rk5Var4, R.string.mapbox_attributionsDialogTitle), null, 0L, roy.g(20), grd.k, 0L, 0L, 0, false, 0, null, null, rk5Var4, 199680, 65494);
                    }
                } else {
                    wmy.c(uq50.d0(rk5Var4, R.string.mapbox_attributionsDialogTitle), null, 0L, roy.g(20), grd.k, 0L, 0L, 0, false, 0, null, null, rk5Var4, 199680, 65494);
                }
                return Unit.a;
            case 9:
                rk5 rk5Var5 = (rk5) obj;
                if ((((Number) obj2).intValue() & 11) == 2) {
                    wce wceVar5 = (wce) rk5Var5;
                    if (wceVar5.W()) {
                        wceVar5.w0();
                    } else {
                        oo3.h(cn3.o0(2131232449, rk5Var5, 0), "Mapbox Compass", null, null, null, 0.0f, null, rk5Var5, 56, 124);
                    }
                } else {
                    oo3.h(cn3.o0(2131232449, rk5Var5, 0), "Mapbox Compass", null, null, null, 0.0f, null, rk5Var5, 56, 124);
                }
                return Unit.a;
            case 10:
                rk5 rk5Var6 = (rk5) obj;
                if ((((Number) obj2).intValue() & 11) == 2) {
                    wce wceVar6 = (wce) rk5Var6;
                    if (wceVar6.W()) {
                        wceVar6.w0();
                    } else {
                        fti.j(null, rk5Var6, 0, 31);
                    }
                } else {
                    fti.j(null, rk5Var6, 0, 31);
                }
                return Unit.a;
            case 11:
                rk5 rk5Var7 = (rk5) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                wce wceVar7 = (wce) rk5Var7;
                if (!wceVar7.t0(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    wceVar7.w0();
                }
                return Unit.a;
            case 12:
                rk5 rk5Var8 = (rk5) obj;
                int iIntValue4 = ((Number) obj2).intValue();
                wce wceVar8 = (wce) rk5Var8;
                if (!wceVar8.t0(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    wceVar8.w0();
                }
                return Unit.a;
            case 13:
                xje xjeVar = (xje) obj2;
                ((dju) obj).getClass();
                xjeVar.getClass();
                return xjeVar.h();
            case 14:
                return Boolean.valueOf(((double) Math.abs(((Number) obj).floatValue() - ((Number) obj2).floatValue())) < 0.1d);
            case 15:
                obk obkVar = (obk) obj2;
                ((dju) obj).getClass();
                obkVar.getClass();
                MapState$Holder mapState$Holder = new MapState$Holder(rjk.b(new Pair("GesturesSettings", (GesturesSettings) ((nqw) obkVar.b).getValue())));
                MapboxLogger.logD("MapState", "save: " + mapState$Holder);
                return mapState$Holder;
            case 16:
                rek rekVar = (rek) obj2;
                ((dju) obj).getClass();
                rekVar.getClass();
                return (CameraState) ((nqw) rekVar.b).getValue();
            case 17:
                dik dikVar = (dik) obj;
                o5o o5oVar = (o5o) obj2;
                dikVar.getClass();
                tke tkeVarT0 = ut3.t0(dikVar.b);
                o5o o5oVar2 = dikVar.c;
                if (o5oVar2 != null) {
                    ((fle) tkeVarT0).n.remove(o5oVar2);
                }
                if (o5oVar != null) {
                    ((fle) tkeVarT0).n.add(o5oVar);
                }
                dikVar.c = o5oVar;
                return Unit.a;
            case 18:
                dik dikVar2 = (dik) obj;
                s5o s5oVar = (s5o) obj2;
                dikVar2.getClass();
                tke tkeVarT1 = ut3.t0(dikVar2.b);
                s5o s5oVar2 = dikVar2.d;
                if (s5oVar2 != null) {
                    ((fle) tkeVarT1).o.remove(s5oVar2);
                }
                if (s5oVar != null) {
                    ((fle) tkeVarT1).o.add(s5oVar);
                }
                dikVar2.d = s5oVar;
                return Unit.a;
            case 19:
                csq csqVar = (csq) obj;
                List list = (List) obj2;
                csqVar.getClass();
                list.getClass();
                bsq bsqVar = csqVar.f;
                LinkedHashMap linkedHashMap = bsqVar.g;
                ArrayList<lrq> arrayList = csqVar.g;
                if (!arrayList.isEmpty()) {
                    boolean z3 = false;
                    for (lrq lrqVar : arrayList) {
                        if (linkedHashMap.remove(lrqVar.a) != null) {
                            z2 = true;
                        } else if (bsqVar.h.remove(lrqVar.a) != null) {
                            z3 = true;
                        }
                    }
                    if (z2) {
                        bsqVar.p();
                    }
                    if (z3) {
                        bsqVar.o();
                    }
                    arrayList.clear();
                }
                List<esq> list2 = list;
                ArrayList arrayList2 = new ArrayList(jz4.q(10, list2));
                for (esq esqVar : list2) {
                    String string = UUID.randomUUID().toString();
                    string.getClass();
                    lrq lrqVarA = esqVar.a(string, bsqVar);
                    linkedHashMap.put(lrqVarA.a, lrqVarA);
                    arrayList2.add(lrqVarA);
                }
                bsqVar.p();
                arrayList.addAll(arrayList2);
                return Unit.a;
            case 20:
                dsq dsqVar = (dsq) obj;
                Point point = (Point) obj2;
                dsqVar.getClass();
                point.getClass();
                lrq lrqVar2 = dsqVar.g;
                lrqVar2.c = point;
                dsqVar.f.m(lrqVar2);
                return Unit.a;
            case 21:
                lxr lxrVar = (lxr) obj2;
                ((dju) obj).getClass();
                lxrVar.getClass();
                return lxrVar.h();
            case 22:
                wxr wxrVar = (wxr) obj2;
                ((dju) obj).getClass();
                wxrVar.getClass();
                return wxrVar.h();
            case 23:
                z2s z2sVar = (z2s) obj2;
                ((dju) obj).getClass();
                z2sVar.getClass();
                fzq fzqVar = z2s.o;
                ske skeVarD = z2sVar.d();
                if (skeVarD == null) {
                    return null;
                }
                Parcelable.Creator<ZoomableSavedState> creator = ZoomableSavedState.CREATOR;
                qke qkeVarA = z2sVar.h().a(skeVarD);
                long jH = s9j.H(qkeVarA.a);
                float f = qkeVarA.b;
                long jH2 = s9j.H(qkeVarA.c);
                long j2 = skeVarD.a;
                bhw bhwVar = new bhw(j2);
                if (j2 == 9205357640488583168L || bhw.f(j2)) {
                    bhwVar = null;
                }
                if (bhwVar != null) {
                    long j3 = bhwVar.a;
                    long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(bhw.e(j3))) << 32) | (((long) Float.floatToRawIntBits(bhw.c(j3))) & 4294967295L);
                    n2s n2sVarR = aij.r(skeVarD, qkeVarA);
                    long jY = o41.y(j3);
                    zis zisVar = skeVarD.d;
                    long j4 = n2sVarR.b;
                    long j5 = n2sVarR.d;
                    float f2 = z1o.f(j5) + (fuu.a(j4) * zisVar.a);
                    fuu.a(j4);
                    z1o.f(j5);
                    float fG = z1o.g(j5) + (fuu.b(j4) * zisVar.b);
                    fuu.b(j4);
                    z1o.g(j5);
                    long jH3 = s9j.H(z1o.i(cb60.w(z1o.h(jY, (((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(fG)) & 4294967295L)), j4), zisVar.e()));
                    long jC = fuu.c(skeVarD.b, qkeVarA.b);
                    stateRestorerInfo = new ZoomableSavedState.StateRestorerInfo(jFloatToRawIntBits, jH3, (((long) Float.floatToRawIntBits(fuu.a(jC))) << 32) | (((long) Float.floatToRawIntBits(fuu.b(jC))) & 4294967295L));
                } else {
                    stateRestorerInfo = null;
                }
                return new ZoomableSavedState(jH, f, jH2, stateRestorerInfo);
            case 24:
                Collection collection = (List) obj;
                List list3 = (List) obj2;
                if (collection == null) {
                    collection = y9a.b;
                }
                return CollectionsKt.s0(collection, list3);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return (y41) obj;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return (ii6) obj;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return (x51) obj;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return (Unit) obj;
            default:
                return (Unit) obj;
        }
    }
}
