package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import ch.qos.logback.classic.Level;
import ch.qos.logback.classic.spi.CallerData;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.invalid.localmunity.feed.community.CommunityFeedConfiguration;
import com.qazaqtour.qazaqtour.ui.saved.SavedActivity;
import com.mapbox.geojson.LineString;
import com.mapbox.geojson.Point;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.math.RoundingMode;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.channels.FileChannel;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class tab implements h46, x4g, bhx, khj, qcg {
    public Object b;
    public Object c;

    public tab(sfk sfkVar, pyx pyxVar) {
        sfkVar.getClass();
        pyxVar.getClass();
        this.b = sfkVar;
        this.c = pyxVar;
    }

    public static es0 H(eab eabVar) {
        int i = sab.a[eabVar.ordinal()];
        if (i == 1) {
            return es0.ExploreListView;
        }
        if (i == 2) {
            return es0.ExploreMapView;
        }
        if (i == 3) {
            return es0.Unknown;
        }
        k530.a();
        return null;
    }

    public static mi0 I(bab babVar) {
        switch (sab.b[babVar.ordinal()]) {
            case 1:
                return mi0.AllFilters;
            case 2:
                return mi0.Difficulty;
            case 3:
                return mi0.Length;
            case 4:
                return mi0.ElevationGain;
            case 5:
                return mi0.Activity;
            case 6:
                return mi0.Features;
            default:
                k530.a();
                return null;
        }
    }

    public static ArrayList J(List list) {
        List list2 = list;
        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((vr7) it.next()).b());
        }
        return arrayList;
    }

    public Object A(pau pauVar, int i, int i2, vie vieVar, List list, s7u s7uVar) {
        b1u b1uVarB = ((vr7) list.get(i)).b();
        if (b1uVarB != null) {
            if ((b1uVarB instanceof w0u) || (b1uVarB instanceof x0u)) {
                ijc ijcVar = (ijc) this.c;
                io6 io6Var = (io6) ijcVar.c;
                List list2 = list;
                ArrayList arrayList = new ArrayList(jz4.q(10, list2));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(((vr7) it.next()).b());
                }
                int i3 = i + 1;
                int i4 = i - 1;
                vr7 vr7Var = (vr7) list.get(i4);
                vr7 vr7Var2 = (vr7) list.get(i);
                vr7 vr7Var3 = (vr7) list.get(i3);
                ur7 type = vr7Var2.getType();
                ur7 ur7Var = ur7.SmartTap;
                if (type == ur7Var && vr7Var3.getType() == ur7Var) {
                    return ln1.K0(io6Var, new nve(i, i3, ijcVar, vieVar, (b1u) arrayList.get(i4), (b1u) arrayList.get(i3), pauVar, null), s7uVar);
                }
                ur7 type2 = vr7Var2.getType();
                ur7 ur7Var2 = ur7.FreeDraw;
                if (type2 == ur7Var2 && vr7Var3.getType() == ur7Var) {
                    return ln1.K0(io6Var, new ove(ijcVar, vieVar, vr7Var3, pauVar, ((vr7) list.get(i4)).b(), i, i3, (Continuation) null), s7uVar);
                }
                return (vr7Var2.getType() == ur7Var && vr7Var3.getType() == ur7Var2) ? ln1.K0(io6Var, new ove(ijcVar, vr7Var, vieVar, pauVar, vr7Var3.b(), i, i3, (Continuation) null), s7uVar) : ln1.K0(io6Var, new ove(i, i3, ijcVar, vieVar, vr7Var.b(), vr7Var3.b(), pauVar, (Continuation) null), s7uVar);
            }
            if (b1uVarB instanceof z0u) {
                return i2 == 0 ? s(pauVar, i2, vieVar, list, s7uVar) : r(pauVar, i, vieVar, list, s7uVar);
            }
            if (b1uVarB instanceof y0u) {
                return l(pauVar, i, vieVar, list, s7uVar);
            }
            if (b1uVarB instanceof a1u) {
                return n(pauVar, i, vieVar, list, s7uVar);
            }
        }
        k530.a();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public Object B(List list, pau pauVar, boolean z, yk6 yk6Var) {
        yve yveVar;
        List list2;
        if (yk6Var instanceof yve) {
            yveVar = (yve) yk6Var;
            int i = yveVar.k;
            if ((i & Level.ALL_INT) != 0) {
                yveVar.k = i - Level.ALL_INT;
            } else {
                yveVar = new yve(this, yk6Var);
            }
        } else {
            yveVar = new yve(this, yk6Var);
        }
        yve yveVar2 = yveVar;
        Object obj = yveVar2.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = yveVar2.k;
        if (i2 == 0) {
            hzg.W(obj);
            List listL = si3.L(list);
            if (listL.isEmpty()) {
                y7u y7uVar = y7u.d;
                List<vr7> list3 = list;
                if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                    for (vr7 vr7Var : list3) {
                        if (vr7Var.getType() != ur7.SmartTap || !si3.H(vr7Var)) {
                        }
                    }
                }
                return y7uVar;
            }
            wu7 wu7Var = (wu7) this.b;
            List list4 = listL;
            ArrayList arrayList = new ArrayList(jz4.q(10, list4));
            Iterator it = list4.iterator();
            while (it.hasNext()) {
                arrayList.add(((vmw) it.next()).a);
            }
            kbu kbuVar = (kbu) ((pbu) this.c).C2().getValue();
            yveVar2.h = listL;
            yveVar2.k = 1;
            Object objB = doe.b(((jv7) wu7Var).k, arrayList, pauVar, z, kbuVar, yveVar2);
            if (objB == vo6Var) {
                return vo6Var;
            }
            obj = objB;
            list2 = listL;
            return null;
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        list2 = (List) yveVar2.h;
        hzg.W(obj);
        uue uueVar = (uue) obj;
        if (uueVar != null) {
            if (!(uueVar instanceof sue)) {
                if (uueVar instanceof tue) {
                    Object obj2 = ((tue) uueVar).a;
                    ArrayList arrayList2 = ((tyt) obj2).a;
                    ArrayList arrayList3 = new ArrayList(jz4.q(10, arrayList2));
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        arrayList3.add(x2j.k0(((cci) it2.next()).a.a));
                    }
                    return new y7u(list2, arrayList3, ((tyt) obj2).c);
                }
            }
            return null;
        }
        k530.a();
        return null;
    }

    public void C(Context context) {
        context.getClass();
        int i = SavedActivity.y1;
        u8h u8hVar = (u8h) this.c;
        qnl qnlVar = qnl.Lists;
        s9 s9Var = (s9) this.b;
        ws10 ws10Var = s9Var.a.k;
        ws10Var.getClass();
        long jP = ws10Var.p();
        ws10 ws10Var2 = s9Var.a.k;
        ws10Var2.getClass();
        context.startActivity(sju.h(context, u8hVar, new itl(qnlVar, new fzi(ws10Var2.r(ws10Var2.p()), jP))));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object D(long j, yk6 yk6Var) {
        hkk hkkVar;
        if (yk6Var instanceof hkk) {
            hkkVar = (hkk) yk6Var;
            int i = hkkVar.j;
            if ((i & Level.ALL_INT) != 0) {
                hkkVar.j = i - Level.ALL_INT;
            } else {
                hkkVar = new hkk(this, yk6Var);
            }
        } else {
            hkkVar = new hkk(this, yk6Var);
        }
        Object obj = hkkVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = hkkVar.j;
        if (i2 == 0) {
            hzg.W(obj);
            de5 de5VarI0 = ((sfk) this.b).i0(j);
            hkkVar.j = 1;
            if (p45.m(de5VarI0, hkkVar) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        ((pyx) this.c).c(p2y.RecordingDeleted);
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object E(yk6 yk6Var) {
        xye xyeVar;
        Object objY;
        if (yk6Var instanceof xye) {
            xyeVar = (xye) yk6Var;
            int i = xyeVar.j;
            if ((i & Level.ALL_INT) != 0) {
                xyeVar.j = i - Level.ALL_INT;
            } else {
                xyeVar = new xye(this, yk6Var);
            }
        } else {
            xyeVar = new xye(this, yk6Var);
        }
        Object obj = xyeVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = xyeVar.j;
        smx smxVar = null;
        if (i2 == 0) {
            hzg.W(obj);
            ov9 ov9Var = (ov9) this.c;
            xyeVar.j = 1;
            objY = ov9.y(ov9Var, 0L, xyeVar, 1);
            if (objY == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            objY = ((gct) obj).b;
        }
        if (gct.b(objY) != null) {
            return Boolean.FALSE;
        }
        j920 j920Var = (j920) objY;
        if (j920Var != null) {
            if (j920Var instanceof z820) {
                smxVar = ((z820) j920Var).a.h;
            } else if (j920Var instanceof d920) {
                smxVar = ((d920) j920Var).a.h;
            } else if (j920Var instanceof i920) {
                smxVar = ((i920) j920Var).a;
            }
        }
        return Boolean.valueOf(smxVar == smx.Web);
    }

    public void F() throws IOException {
        String str = (String) this.b;
        if (((FileChannel) this.c) != null) {
            return;
        }
        try {
            File file = new File(str);
            File parentFile = file.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            FileChannel channel = new FileOutputStream(file).getChannel();
            this.c = channel;
            if (channel != null) {
                channel.lock();
            }
        } catch (Throwable th) {
            FileChannel fileChannel = (FileChannel) this.c;
            if (fileChannel != null) {
                fileChannel.close();
            }
            this.c = null;
            i1f.n(d6e.B("Unable to lock file: '", str, "'."), th);
        }
    }

    public void G(fwt fwtVar, MotionEvent motionEvent) {
        fwtVar.getClass();
        Pair pair = (Pair) this.b;
        if (pair != null) {
            lke lkeVar = (lke) this.c;
            MotionEvent motionEvent2 = (MotionEvent) pair.b;
            l4n l4nVar = (l4n) pair.c;
            if (l4nVar != null) {
                l4nVar.r(fwtVar, motionEvent2);
            }
            jke jkeVar = lkeVar.a;
            if (jkeVar != null) {
                motionEvent2.getClass();
                ((xuu) jkeVar).p.invoke(fwtVar, motionEvent2, l4nVar);
            }
        }
        this.b = null;
    }

    public void K(rab rabVar) {
        hz0 hz0Var = (hz0) this.b;
        if (rabVar instanceof lab) {
            hz0Var.b(new wj9(H(((lab) rabVar).a)));
            return;
        }
        if (rabVar instanceof mab) {
            ((v7b) this.c).a(((mab) rabVar).a ? uh0.FilterApplied : uh0.ClearFilter);
            return;
        }
        if (rabVar instanceof pab) {
            pab pabVar = (pab) rabVar;
            hz0Var.b(nyc.c(pabVar.a, pabVar.b, H(pabVar.c), pabVar.d, null, pabVar.e, pabVar.f, 8));
            return;
        }
        if (rabVar instanceof oab) {
            oab oabVar = (oab) rabVar;
            hz0Var.b(new pbb(I(oabVar.b), H(oabVar.a)));
        } else if (rabVar instanceof nab) {
            nab nabVar = (nab) rabVar;
            bab babVar = nabVar.b;
            hz0Var.b(new cab(I(babVar), Long.valueOf(babVar.ordinal()), H(nabVar.a)));
        } else if (rabVar instanceof qab) {
            hz0Var.b(new vbb(H(((qab) rabVar).a)));
        } else {
            k530.a();
        }
    }

    @Override // defpackage.bhx
    public boolean a(qoi qoiVar) {
        return true;
    }

    @Override // defpackage.bhx
    public chx apply() {
        return ((pvh) this.b).d(this.c);
    }

    @Override // defpackage.bhx
    public boolean b() {
        return true;
    }

    @Override // defpackage.x4g
    public String c(String str) {
        str.getClass();
        try {
            URL url = (URL) this.c;
            String query = url.getQuery();
            if (query != null && !StringsKt.T(query)) {
                str = str + CallerData.NA + url.getQuery();
            }
            String string = new URL(url.getProtocol(), url.getHost(), url.getPort(), str).toString();
            string.getClass();
            return string;
        } catch (MalformedURLException unused) {
            return d();
        }
    }

    @Override // defpackage.x4g
    public String d() {
        String string = ((URL) this.c).toString();
        string.getClass();
        return string;
    }

    public lb10 e(double d) {
        boolean zE = ((g0r) this.b).e();
        if (zE) {
            return new xih(new n3l(d).e());
        }
        if (!zE) {
            return new w3l(new n3l(d).b());
        }
        k530.a();
        return null;
    }

    @Override // defpackage.x4g
    public String f() {
        return (String) ((xef) this.b).invoke("x-emb-path");
    }

    public ycj g(CommunityFeedConfiguration communityFeedConfiguration) {
        communityFeedConfiguration.getClass();
        return new ycj((hz0) this.b, (a5j) this.c, communityFeedConfiguration);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [y9a] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r23v1, types: [java.util.List] */
    public hjd h(LineString lineString, List list, x2a x2aVar, n3l n3lVar) {
        ?? arrayList;
        List<Point> listCoordinates = lineString.coordinates();
        listCoordinates.getClass();
        List<Point> list2 = listCoordinates;
        ArrayList arrayList2 = new ArrayList(jz4.q(10, list2));
        for (Point point : list2) {
            point.getClass();
            arrayList2.add(new l010(point.latitude(), point.longitude()));
        }
        o010 o010Var = o010.METERS;
        o010Var.getClass();
        double dT = fti.T(k010.b(arrayList2), o010Var.resolve());
        axt axtVar = (axt) this.b;
        double dI = n3l.i(dT);
        axtVar.getClass();
        double d = (0.0d > dI || dI > 0.8d) ? ((0.8d > dI || dI > 4.8d) && dI >= 4.8d) ? 0.25d : 0.15d : 0.05d;
        double dI2 = (n3l.i(dT) / d) * 1000.0d;
        double dMin = 17.0d - (Math.min(Math.max(Math.cbrt((n3l.i(dT) - 15.77d) / 46.08d) + 15.0d, 13.0d), 17.0d) - 13.0d);
        double d2 = dI2 / 1000.0d;
        double d3 = d * 1000.0d;
        double d4 = 1.0d / (((dMin / 22.0d) + 1.0d) * d3);
        List<Point> listCoordinates2 = lineString.coordinates();
        listCoordinates2.getClass();
        List<Point> list3 = listCoordinates2;
        ArrayList arrayList3 = new ArrayList(jz4.q(10, list3));
        for (Point point2 : list3) {
            point2.getClass();
            arrayList3.add(new l010(point2.latitude(), point2.longitude()));
        }
        tjd tjdVar = new tjd(lineString, k010.b(k010.a(arrayList3, d4 * 0.1d)), d2, d3, dMin);
        List<Point> listCoordinates3 = lineString.coordinates();
        listCoordinates3.getClass();
        boolean z = listCoordinates3.size() >= 2;
        if (x2aVar != null) {
            s0u s0uVar = (s0u) this.c;
            List list4 = x2aVar.a;
            s0uVar.getClass();
            list4.getClass();
            ArrayList arrayListL = iz4.l(Double.valueOf(0.0d));
            CollectionsKt.S0(list4, new lgt(new als(), arrayListL, (byte) 18));
            arrayList = new ArrayList(jz4.q(10, arrayListL));
            Iterator it = arrayListL.iterator();
            while (it.hasNext()) {
                arrayList.add(new n3l(((Number) it.next()).doubleValue()));
            }
        } else {
            arrayList = 0;
        }
        if (arrayList == 0) {
            arrayList = y9a.b;
        }
        ?? r23 = arrayList;
        if (z) {
            return new hjd(lineString, list, dMin, tjdVar, dI2, r23, n3lVar != null ? n3lVar.a : 0.0d, false, false, false);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object i(long j, yk6 yk6Var) {
        yhi yhiVar;
        Object objA;
        if (yk6Var instanceof yhi) {
            yhiVar = (yhi) yk6Var;
            int i = yhiVar.j;
            if ((i & Level.ALL_INT) != 0) {
                yhiVar.j = i - Level.ALL_INT;
            } else {
                yhiVar = new yhi(this, yk6Var);
            }
        } else {
            yhiVar = new yhi(this, yk6Var);
        }
        Object obj = yhiVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = yhiVar.j;
        if (i2 == 0) {
            hzg.W(obj);
            yza yzaVar = (yza) this.c;
            Continuation continuation = null;
            ii1 ii1Var = new ii1(this, j, continuation, (byte) 17);
            tzf tzfVar = new tzf((Object) this, continuation, (byte) 11);
            yhiVar.j = 1;
            objA = yzaVar.a(ii1Var, tzfVar, yhiVar);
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
        return gct.b(objA) == null ? new dii((qhi) objA) : cii.a;
    }

    public List j() {
        return (ArrayList) this.b;
    }

    public String k() {
        return (String) this.c;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x007a  */
    /* JADX WARN: Code duplicated, block: B:31:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:33:0x00db  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object l(pau pauVar, int i, vie vieVar, List list, yk6 yk6Var) {
        gve gveVar;
        b1u b1uVar;
        b1u b1uVar2;
        b1u b1uVar3;
        b1u b1uVar4;
        fnw fnwVar;
        fnw fnwVar2;
        List list2;
        vei veiVarB;
        if (yk6Var instanceof gve) {
            gveVar = (gve) yk6Var;
            int i2 = gveVar.l;
            if ((i2 & Level.ALL_INT) != 0) {
                gveVar.l = i2 - Level.ALL_INT;
            } else {
                gveVar = new gve(this, yk6Var);
            }
        } else {
            gveVar = new gve(this, yk6Var);
        }
        Object obj = gveVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = gveVar.l;
        n7u n7uVar = null;
        if (i3 == 0) {
            hzg.W(obj);
            ArrayList arrayListJ = J(list);
            b1u b1uVar5 = (b1u) arrayListJ.get(i);
            b1u b1uVar6 = (b1u) arrayListJ.get(i - 1);
            ur7 type = ((vr7) list.get(i)).getType();
            ur7 ur7Var = ur7.FreeDraw;
            zxm zxmVar = (zxm) this.b;
            if (type == ur7Var) {
                gveVar.h = b1uVar5;
                gveVar.i = b1uVar6;
                gveVar.l = 1;
                Object objX = zxmVar.x(vieVar, pauVar, gveVar);
                if (objX != vo6Var) {
                    obj = objX;
                    b1uVar3 = b1uVar6;
                    b1uVar4 = b1uVar5;
                    fnwVar = (fnw) obj;
                    if (fnwVar != null) {
                        hnw hnwVar = fnwVar.a;
                        vie vieVar2 = (vie) CollectionsKt.U(hnwVar.a);
                        List listS = x2j.S(b1uVar3.c(), vieVar2);
                        tr7 tr7Var = vr7.a;
                        b1u b1uVarE = b1uVar4.e(vieVar2);
                        ur7 ur7Var2 = ur7.FreeDraw;
                        tr7Var.getClass();
                        n7uVar = new n7u(a.c(new h7u(tr7.a(b1uVarE, listS, ur7Var2))), hnwVar.b);
                    }
                }
            } else {
                vie vieVarC = b1uVar6.c();
                gveVar.h = b1uVar5;
                gveVar.i = b1uVar6;
                gveVar.l = 2;
                Object objZ = zxmVar.z(vieVarC, vieVar, pauVar, gveVar);
                if (objZ != vo6Var) {
                    obj = objZ;
                    b1uVar = b1uVar6;
                    b1uVar2 = b1uVar5;
                    fnwVar2 = (fnw) obj;
                    if (fnwVar2 != null) {
                        hnw hnwVar2 = fnwVar2.a;
                        list2 = hnwVar2.a;
                        veiVarB = a.b();
                        if (!Intrinsics.f(CollectionsKt.U(list2), b1uVar.c())) {
                            veiVarB.addAll(x2j.S(b1uVar.c(), (vie) CollectionsKt.U(list2)));
                        }
                        veiVarB.addAll(list2);
                        vei veiVarA = a.a(veiVarB);
                        tr7 tr7Var2 = vr7.a;
                        b1u b1uVarE2 = b1uVar2.e((vie) CollectionsKt.d0(veiVarA));
                        ur7 ur7Var3 = ur7.SmartTap;
                        tr7Var2.getClass();
                        n7uVar = new n7u(a.c(new h7u(tr7.a(b1uVarE2, veiVarA, ur7Var3))), hnwVar2.b);
                    }
                }
            }
            return vo6Var;
        }
        if (i3 == 1) {
            b1uVar3 = gveVar.i;
            b1uVar4 = gveVar.h;
            hzg.W(obj);
            fnwVar = (fnw) obj;
            if (fnwVar != null) {
                hnw hnwVar3 = fnwVar.a;
                vie vieVar3 = (vie) CollectionsKt.U(hnwVar3.a);
                List listS2 = x2j.S(b1uVar3.c(), vieVar3);
                tr7 tr7Var3 = vr7.a;
                b1u b1uVarE3 = b1uVar4.e(vieVar3);
                ur7 ur7Var4 = ur7.FreeDraw;
                tr7Var3.getClass();
                n7uVar = new n7u(a.c(new h7u(tr7.a(b1uVarE3, listS2, ur7Var4))), hnwVar3.b);
            }
        } else {
            if (i3 != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b1uVar = gveVar.i;
            b1uVar2 = gveVar.h;
            hzg.W(obj);
            fnwVar2 = (fnw) obj;
            if (fnwVar2 != null) {
                hnw hnwVar4 = fnwVar2.a;
                list2 = hnwVar4.a;
                veiVarB = a.b();
                if (!Intrinsics.f(CollectionsKt.U(list2), b1uVar.c())) {
                    veiVarB.addAll(x2j.S(b1uVar.c(), (vie) CollectionsKt.U(list2)));
                }
                veiVarB.addAll(list2);
                vei veiVarA2 = a.a(veiVarB);
                tr7 tr7Var4 = vr7.a;
                b1u b1uVarE4 = b1uVar2.e((vie) CollectionsKt.d0(veiVarA2));
                ur7 ur7Var5 = ur7.SmartTap;
                tr7Var4.getClass();
                n7uVar = new n7u(a.c(new h7u(tr7.a(b1uVarE4, veiVarA2, ur7Var5))), hnwVar4.b);
            }
        }
        return n7uVar == null ? n7u.c : n7uVar;
    }

    @Override // defpackage.qcg
    public void m(rcg rcgVar, eua euaVar) {
        y.a("MemoriesCarousel", "ImageRequestBuilder: Error loading image: request=" + rcgVar + " result=" + euaVar);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006a  */
    /* JADX WARN: Code duplicated, block: B:29:0x0089  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00ae, code lost:
    
        if (r13 == r0) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00c1, code lost:
    
        if (r13 == r0) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object n(defpackage.pau r9, int r10, defpackage.vie r11, java.util.List r12, defpackage.yk6 r13) {
        /*
            Method dump skipped, instruction units count: 204
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tab.n(pau, int, vie, java.util.List, yk6):java.lang.Object");
    }

    @Override // defpackage.qcg
    public void o(rcg rcgVar, rox roxVar) {
        Function1 function1 = (Function1) this.b;
        Drawable drawable = roxVar.a;
        drawable.getClass();
        Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
        bitmap.getClass();
        function1.invoke(bitmap);
        y.a("MemoriesCarousel", "ImageRequestBuilder: Image loaded successfully: " + this.c);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object p(pau pauVar, vie vieVar, b1u b1uVar, int i, b1u b1uVar2, yk6 yk6Var) {
        ive iveVar;
        if (yk6Var instanceof ive) {
            iveVar = (ive) yk6Var;
            int i2 = iveVar.m;
            if ((i2 & Level.ALL_INT) != 0) {
                iveVar.m = i2 - Level.ALL_INT;
            } else {
                iveVar = new ive(this, yk6Var);
            }
        } else {
            iveVar = new ive(this, yk6Var);
        }
        Object objX = iveVar.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = iveVar.m;
        if (i3 == 0) {
            hzg.W(objX);
            zxm zxmVar = (zxm) this.b;
            iveVar.h = b1uVar;
            iveVar.i = b1uVar2;
            iveVar.j = i;
            iveVar.m = 1;
            objX = zxmVar.x(vieVar, pauVar, iveVar);
            if (objX == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i3 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = iveVar.j;
            b1uVar2 = iveVar.i;
            b1uVar = iveVar.h;
            hzg.W(objX);
        }
        fnw fnwVar = (fnw) objX;
        if (fnwVar == null) {
            return null;
        }
        hnw hnwVar = fnwVar.a;
        vie vieVar2 = (vie) CollectionsKt.U(hnwVar.a);
        List listS = x2j.S(vieVar2, b1uVar.c());
        f7u f7uVar = new f7u(b1uVar2.e(vieVar2));
        tr7 tr7Var = vr7.a;
        ur7 ur7Var = ur7.FreeDraw;
        tr7Var.getClass();
        return new n7u(iz4.j(f7uVar, new d7u(i, tr7.a(b1uVar, listS, ur7Var))), hnwVar.b);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object q(pau pauVar, vie vieVar, b1u b1uVar, int i, b1u b1uVar2, yk6 yk6Var) {
        jve jveVar;
        if (yk6Var instanceof jve) {
            jveVar = (jve) yk6Var;
            int i2 = jveVar.m;
            if ((i2 & Level.ALL_INT) != 0) {
                jveVar.m = i2 - Level.ALL_INT;
            } else {
                jveVar = new jve(this, yk6Var);
            }
        } else {
            jveVar = new jve(this, yk6Var);
        }
        Object objZ = jveVar.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = jveVar.m;
        if (i3 == 0) {
            hzg.W(objZ);
            zxm zxmVar = (zxm) this.b;
            vie vieVarC = b1uVar.c();
            jveVar.h = b1uVar;
            jveVar.i = b1uVar2;
            jveVar.j = i;
            jveVar.m = 1;
            objZ = zxmVar.z(vieVar, vieVarC, pauVar, jveVar);
            if (objZ == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i3 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = jveVar.j;
            b1uVar2 = jveVar.i;
            b1uVar = jveVar.h;
            hzg.W(objZ);
        }
        fnw fnwVar = (fnw) objZ;
        if (fnwVar == null) {
            return null;
        }
        hnw hnwVar = fnwVar.a;
        List list = hnwVar.a;
        vei veiVarB = a.b();
        veiVarB.addAll(list);
        if (!Intrinsics.f(CollectionsKt.d0(list), b1uVar.c())) {
            veiVarB.addAll(x2j.S((vie) CollectionsKt.d0(list), b1uVar.c()));
        }
        vei veiVarA = a.a(veiVarB);
        f7u f7uVar = new f7u(b1uVar2.e((vie) CollectionsKt.U(list)));
        tr7 tr7Var = vr7.a;
        ur7 ur7Var = ur7.SmartTap;
        tr7Var.getClass();
        return new n7u(iz4.j(f7uVar, new d7u(i, tr7.a(b1uVar, veiVarA, ur7Var))), hnwVar.b);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x032d  */
    /* JADX WARN: Code duplicated, block: B:103:0x0333  */
    /* JADX WARN: Code duplicated, block: B:105:0x0337  */
    /* JADX WARN: Code duplicated, block: B:107:0x033b  */
    /* JADX WARN: Code duplicated, block: B:108:0x0340  */
    /* JADX WARN: Code duplicated, block: B:111:0x0383  */
    /* JADX WARN: Code duplicated, block: B:113:0x0393  */
    /* JADX WARN: Code duplicated, block: B:25:0x0099  */
    /* JADX WARN: Code duplicated, block: B:27:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:28:0x00de  */
    /* JADX WARN: Code duplicated, block: B:30:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:31:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:33:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:34:0x0108  */
    /* JADX WARN: Code duplicated, block: B:36:0x0112  */
    /* JADX WARN: Code duplicated, block: B:37:0x011e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0128  */
    /* JADX WARN: Code duplicated, block: B:42:0x0153  */
    /* JADX WARN: Code duplicated, block: B:43:0x015b  */
    /* JADX WARN: Code duplicated, block: B:45:0x0165  */
    /* JADX WARN: Code duplicated, block: B:46:0x016d  */
    /* JADX WARN: Code duplicated, block: B:48:0x0177  */
    /* JADX WARN: Code duplicated, block: B:49:0x017f  */
    /* JADX WARN: Code duplicated, block: B:51:0x0189  */
    /* JADX WARN: Code duplicated, block: B:52:0x018f  */
    /* JADX WARN: Code duplicated, block: B:54:0x0199  */
    /* JADX WARN: Code duplicated, block: B:57:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:58:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:60:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:62:0x0203  */
    /* JADX WARN: Code duplicated, block: B:70:0x0239  */
    /* JADX WARN: Code duplicated, block: B:72:0x0259  */
    /* JADX WARN: Code duplicated, block: B:73:0x0265  */
    /* JADX WARN: Code duplicated, block: B:75:0x026f  */
    /* JADX WARN: Code duplicated, block: B:76:0x027b  */
    /* JADX WARN: Code duplicated, block: B:78:0x0285  */
    /* JADX WARN: Code duplicated, block: B:79:0x028f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0028  */
    /* JADX WARN: Code duplicated, block: B:81:0x0299  */
    /* JADX WARN: Code duplicated, block: B:82:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:84:0x02af  */
    /* JADX WARN: Code duplicated, block: B:87:0x02da  */
    /* JADX WARN: Code duplicated, block: B:88:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:90:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:91:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:93:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:94:0x0306  */
    /* JADX WARN: Code duplicated, block: B:96:0x0310  */
    /* JADX WARN: Code duplicated, block: B:97:0x0316  */
    /* JADX WARN: Code duplicated, block: B:99:0x0320  */
    /* JADX WARN: Multi-variable type inference failed */
    public Object r(pau pauVar, int i, vie vieVar, List list, yk6 yk6Var) {
        kve kveVar;
        Object objZ;
        List list2;
        int i2;
        List list3;
        fnw fnwVar;
        List listS;
        b1u b1uVarB;
        uos uosVar;
        ceh cehVarB;
        a1u a1uVar;
        tr7 tr7Var;
        vie vieVar2;
        ceh cehVarB2;
        y0u y0uVar;
        cuq cuqVar;
        fnw fnwVar2;
        List list4;
        b1u b1uVarB2;
        uos uosVar2;
        ceh cehVarB3;
        a1u a1uVar2;
        tr7 tr7Var2;
        vie vieVar3;
        ur7 ur7Var;
        ceh cehVarB4;
        y0u y0uVar2;
        List list5;
        List listA0;
        cuq cuqVar2;
        Double dValueOf = Double.valueOf(100000.0d);
        if (yk6Var instanceof kve) {
            kveVar = (kve) yk6Var;
            int i3 = kveVar.l;
            if ((i3 & Level.ALL_INT) != 0) {
                kveVar.l = i3 - Level.ALL_INT;
            } else {
                kveVar = new kve(this, yk6Var);
            }
        } else {
            kveVar = new kve(this, yk6Var);
        }
        Object obj = kveVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i4 = kveVar.l;
        Object obj2 = obj;
        int i5 = 1;
        n7u n7uVar = null;
        n7uVar = null;
        if (i4 == 0) {
            hzg.W(obj2);
            ur7 type = ((vr7) list.get(i)).getType();
            ur7 ur7Var2 = ur7.FreeDraw;
            zxm zxmVar = (zxm) this.b;
            if (type == ur7Var2) {
                kveVar.h = list;
                kveVar.i = i;
                i5 = 1;
                kveVar.l = 1;
                Object objX = zxmVar.x(vieVar, pauVar, kveVar);
                if (objX != vo6Var) {
                    obj2 = objX;
                    i2 = i;
                    list3 = list;
                    fnwVar = (fnw) obj2;
                    if (fnwVar != null) {
                        hnw hnwVar = fnwVar.a;
                        listS = x2j.S(((vr7) list3.get(i2 - i5)).b().c(), (vie) CollectionsKt.U(hnwVar.a));
                        b1uVarB = ((vr7) CollectionsKt.U(list3)).b();
                        uosVar = tos.a;
                        cehVarB = uosVar.b(a1u.class);
                        if (cehVarB.equals(uosVar.b(w0u.class))) {
                            a1uVar = (a1u) new w0u(b1uVarB.c());
                        } else if (cehVarB.equals(uosVar.b(x0u.class))) {
                            a1uVar = (a1u) new x0u(b1uVarB.c());
                        } else if (cehVarB.equals(uosVar.b(a1u.class))) {
                            a1uVar = new a1u(b1uVarB.c());
                        } else if (cehVarB.equals(uosVar.b(y0u.class))) {
                            a1uVar = (a1u) new y0u(b1uVarB.c());
                        } else {
                            if (cehVarB.equals(uosVar.b(z0u.class))) {
                                k530.l(rr4.l("Unsupported RouteHandle type: ", uosVar.b(a1u.class).A()));
                                return null;
                            }
                            a1uVar = (a1u) new z0u(b1uVarB.c());
                        }
                        f7u f7uVar = new f7u(a1uVar);
                        tr7Var = vr7.a;
                        vieVar2 = (vie) CollectionsKt.d0(listS);
                        ur7 ur7Var3 = ur7.FreeDraw;
                        vieVar2.getClass();
                        cehVarB2 = uosVar.b(y0u.class);
                        if (cehVarB2.equals(uosVar.b(w0u.class))) {
                            y0uVar = (y0u) new w0u(vieVar2);
                        } else if (cehVarB2.equals(uosVar.b(x0u.class))) {
                            y0uVar = (y0u) new x0u(vieVar2);
                        } else if (cehVarB2.equals(uosVar.b(a1u.class))) {
                            y0uVar = (y0u) new a1u(vieVar2);
                        } else if (cehVarB2.equals(uosVar.b(y0u.class))) {
                            y0uVar = new y0u(vieVar2);
                        } else {
                            if (cehVarB2.equals(uosVar.b(z0u.class))) {
                                k530.l(rr4.l("Unsupported RouteHandle type: ", uosVar.b(y0u.class).A()));
                                return null;
                            }
                            y0uVar = (y0u) new z0u(vieVar2);
                        }
                        if (listS.isEmpty()) {
                            tr7Var.getClass();
                            cuqVar = tr7.b;
                        } else {
                            cuqVar = new cuq(x2j.m0(x2j.a0(listS)), new guq(iz4.j(fg9.LATITUDE, fg9.LONGITUDE), iz4.j(dValueOf, dValueOf)));
                        }
                        n7uVar = new n7u(iz4.j(f7uVar, new h7u(new sr7(y0uVar, cuqVar, listS, ur7Var3))), hnwVar.b);
                    }
                }
            } else {
                vie vieVarC = ((vr7) list.get(i - 1)).b().c();
                kveVar.h = list;
                kveVar.i = i;
                kveVar.l = 2;
                objZ = zxmVar.z(vieVarC, vieVar, pauVar, kveVar);
                if (objZ != vo6Var) {
                    list2 = list;
                    fnwVar2 = (fnw) objZ;
                    if (fnwVar2 != null) {
                        hnw hnwVar2 = fnwVar2.a;
                        list4 = hnwVar2.a;
                        b1uVarB2 = ((vr7) CollectionsKt.U(list2)).b();
                        uosVar2 = tos.a;
                        cehVarB3 = uosVar2.b(a1u.class);
                        if (cehVarB3.equals(uosVar2.b(w0u.class))) {
                            a1uVar2 = (a1u) new w0u(b1uVarB2.c());
                        } else if (cehVarB3.equals(uosVar2.b(x0u.class))) {
                            a1uVar2 = (a1u) new x0u(b1uVarB2.c());
                        } else if (cehVarB3.equals(uosVar2.b(a1u.class))) {
                            a1uVar2 = new a1u(b1uVarB2.c());
                        } else if (cehVarB3.equals(uosVar2.b(y0u.class))) {
                            a1uVar2 = (a1u) new y0u(b1uVarB2.c());
                        } else {
                            if (cehVarB3.equals(uosVar2.b(z0u.class))) {
                                k530.l(rr4.l("Unsupported RouteHandle type: ", uosVar2.b(a1u.class).A()));
                                return null;
                            }
                            a1uVar2 = (a1u) new z0u(b1uVarB2.c());
                        }
                        f7u f7uVar2 = new f7u(a1uVar2);
                        tr7Var2 = vr7.a;
                        vieVar3 = (vie) CollectionsKt.d0(list4);
                        ur7Var = ur7.SmartTap;
                        vieVar3.getClass();
                        cehVarB4 = uosVar2.b(y0u.class);
                        if (cehVarB4.equals(uosVar2.b(w0u.class))) {
                            y0uVar2 = (y0u) new w0u(vieVar3);
                        } else if (cehVarB4.equals(uosVar2.b(x0u.class))) {
                            y0uVar2 = (y0u) new x0u(vieVar3);
                        } else if (cehVarB4.equals(uosVar2.b(a1u.class))) {
                            y0uVar2 = (y0u) new a1u(vieVar3);
                        } else if (cehVarB4.equals(uosVar2.b(y0u.class))) {
                            y0uVar2 = new y0u(vieVar3);
                        } else {
                            if (cehVarB4.equals(uosVar2.b(z0u.class))) {
                                k530.l(rr4.l("Unsupported RouteHandle type: ", uosVar2.b(y0u.class).A()));
                                return null;
                            }
                            y0uVar2 = (y0u) new z0u(vieVar3);
                        }
                        if (list4.isEmpty()) {
                            tr7Var2.getClass();
                            cuqVar2 = tr7.b;
                        } else {
                            if (ur7Var == ur7.FreeDraw) {
                            }
                            if (list5 != null) {
                                listA0 = x2j.a0(list5);
                            } else {
                                listA0 = list4;
                            }
                            cuqVar2 = new cuq(x2j.m0(listA0), new guq(iz4.j(fg9.LATITUDE, fg9.LONGITUDE), iz4.j(dValueOf, dValueOf)));
                        }
                        n7uVar = new n7u(iz4.j(f7uVar2, new h7u(new sr7(y0uVar2, cuqVar2, list4, ur7Var))), hnwVar2.b);
                    }
                }
            }
            return vo6Var;
        }
        if (i4 == 1) {
            i2 = kveVar.i;
            list3 = kveVar.h;
            hzg.W(obj2);
            fnwVar = (fnw) obj2;
            if (fnwVar != null) {
                hnw hnwVar3 = fnwVar.a;
                listS = x2j.S(((vr7) list3.get(i2 - i5)).b().c(), (vie) CollectionsKt.U(hnwVar3.a));
                b1uVarB = ((vr7) CollectionsKt.U(list3)).b();
                uosVar = tos.a;
                cehVarB = uosVar.b(a1u.class);
                if (cehVarB.equals(uosVar.b(w0u.class))) {
                    a1uVar = (a1u) new w0u(b1uVarB.c());
                } else if (cehVarB.equals(uosVar.b(x0u.class))) {
                    a1uVar = (a1u) new x0u(b1uVarB.c());
                } else if (cehVarB.equals(uosVar.b(a1u.class))) {
                    a1uVar = new a1u(b1uVarB.c());
                } else if (cehVarB.equals(uosVar.b(y0u.class))) {
                    a1uVar = (a1u) new y0u(b1uVarB.c());
                } else {
                    if (cehVarB.equals(uosVar.b(z0u.class))) {
                        k530.l(rr4.l("Unsupported RouteHandle type: ", uosVar.b(a1u.class).A()));
                        return null;
                    }
                    a1uVar = (a1u) new z0u(b1uVarB.c());
                }
                f7u f7uVar3 = new f7u(a1uVar);
                tr7Var = vr7.a;
                vieVar2 = (vie) CollectionsKt.d0(listS);
                ur7 ur7Var4 = ur7.FreeDraw;
                vieVar2.getClass();
                cehVarB2 = uosVar.b(y0u.class);
                if (cehVarB2.equals(uosVar.b(w0u.class))) {
                    y0uVar = (y0u) new w0u(vieVar2);
                } else if (cehVarB2.equals(uosVar.b(x0u.class))) {
                    y0uVar = (y0u) new x0u(vieVar2);
                } else if (cehVarB2.equals(uosVar.b(a1u.class))) {
                    y0uVar = (y0u) new a1u(vieVar2);
                } else if (cehVarB2.equals(uosVar.b(y0u.class))) {
                    y0uVar = new y0u(vieVar2);
                } else {
                    if (cehVarB2.equals(uosVar.b(z0u.class))) {
                        k530.l(rr4.l("Unsupported RouteHandle type: ", uosVar.b(y0u.class).A()));
                        return null;
                    }
                    y0uVar = (y0u) new z0u(vieVar2);
                }
                if (listS.isEmpty()) {
                    tr7Var.getClass();
                    cuqVar = tr7.b;
                } else {
                    cuqVar = new cuq(x2j.m0(x2j.a0(listS)), new guq(iz4.j(fg9.LATITUDE, fg9.LONGITUDE), iz4.j(dValueOf, dValueOf)));
                }
                n7uVar = new n7u(iz4.j(f7uVar3, new h7u(new sr7(y0uVar, cuqVar, listS, ur7Var4))), hnwVar3.b);
            }
        } else {
            if (i4 != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            list2 = kveVar.h;
            hzg.W(obj2);
            objZ = obj2;
            fnwVar2 = (fnw) objZ;
            if (fnwVar2 != null) {
                hnw hnwVar4 = fnwVar2.a;
                list4 = hnwVar4.a;
                b1uVarB2 = ((vr7) CollectionsKt.U(list2)).b();
                uosVar2 = tos.a;
                cehVarB3 = uosVar2.b(a1u.class);
                if (cehVarB3.equals(uosVar2.b(w0u.class))) {
                    a1uVar2 = (a1u) new w0u(b1uVarB2.c());
                } else if (cehVarB3.equals(uosVar2.b(x0u.class))) {
                    a1uVar2 = (a1u) new x0u(b1uVarB2.c());
                } else if (cehVarB3.equals(uosVar2.b(a1u.class))) {
                    a1uVar2 = new a1u(b1uVarB2.c());
                } else if (cehVarB3.equals(uosVar2.b(y0u.class))) {
                    a1uVar2 = (a1u) new y0u(b1uVarB2.c());
                } else {
                    if (cehVarB3.equals(uosVar2.b(z0u.class))) {
                        k530.l(rr4.l("Unsupported RouteHandle type: ", uosVar2.b(a1u.class).A()));
                        return null;
                    }
                    a1uVar2 = (a1u) new z0u(b1uVarB2.c());
                }
                f7u f7uVar4 = new f7u(a1uVar2);
                tr7Var2 = vr7.a;
                vieVar3 = (vie) CollectionsKt.d0(list4);
                ur7Var = ur7.SmartTap;
                vieVar3.getClass();
                cehVarB4 = uosVar2.b(y0u.class);
                if (cehVarB4.equals(uosVar2.b(w0u.class))) {
                    y0uVar2 = (y0u) new w0u(vieVar3);
                } else if (cehVarB4.equals(uosVar2.b(x0u.class))) {
                    y0uVar2 = (y0u) new x0u(vieVar3);
                } else if (cehVarB4.equals(uosVar2.b(a1u.class))) {
                    y0uVar2 = (y0u) new a1u(vieVar3);
                } else if (cehVarB4.equals(uosVar2.b(y0u.class))) {
                    y0uVar2 = new y0u(vieVar3);
                } else {
                    if (cehVarB4.equals(uosVar2.b(z0u.class))) {
                        k530.l(rr4.l("Unsupported RouteHandle type: ", uosVar2.b(y0u.class).A()));
                        return null;
                    }
                    y0uVar2 = (y0u) new z0u(vieVar3);
                }
                if (list4.isEmpty()) {
                    tr7Var2.getClass();
                    cuqVar2 = tr7.b;
                } else {
                    list5 = ur7Var == ur7.FreeDraw ? list4 : null;
                    if (list5 != null) {
                        listA0 = x2j.a0(list5);
                    } else {
                        listA0 = list4;
                    }
                    cuqVar2 = new cuq(x2j.m0(listA0), new guq(iz4.j(fg9.LATITUDE, fg9.LONGITUDE), iz4.j(dValueOf, dValueOf)));
                }
                n7uVar = new n7u(iz4.j(f7uVar4, new h7u(new sr7(y0uVar2, cuqVar2, list4, ur7Var))), hnwVar4.b);
            }
        }
        return n7uVar == null ? n7u.c : n7uVar;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x008f  */
    /* JADX WARN: Code duplicated, block: B:26:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:27:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:29:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:30:0x0108  */
    /* JADX WARN: Code duplicated, block: B:32:0x0112  */
    /* JADX WARN: Code duplicated, block: B:33:0x011e  */
    /* JADX WARN: Code duplicated, block: B:35:0x0128  */
    /* JADX WARN: Code duplicated, block: B:36:0x0132  */
    /* JADX WARN: Code duplicated, block: B:38:0x013c  */
    /* JADX WARN: Code duplicated, block: B:41:0x0162  */
    /* JADX WARN: Code duplicated, block: B:49:0x019a  */
    /* JADX WARN: Code duplicated, block: B:51:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:52:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:54:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:55:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:57:0x0205  */
    /* JADX WARN: Code duplicated, block: B:58:0x0211  */
    /* JADX WARN: Code duplicated, block: B:60:0x021b  */
    /* JADX WARN: Code duplicated, block: B:61:0x0225  */
    /* JADX WARN: Code duplicated, block: B:63:0x022f  */
    /* JADX WARN: Code duplicated, block: B:65:0x0255  */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    public Object s(pau pauVar, int i, vie vieVar, List list, yk6 yk6Var) {
        lve lveVar;
        char c;
        int i2;
        List list2;
        int i3;
        List list3;
        fnw fnwVar;
        b1u b1uVarB;
        uos uosVar;
        ceh cehVarB;
        y0u y0uVar;
        n7u n7uVar;
        fnw fnwVar2;
        b1u b1uVarB2;
        uos uosVar2;
        ceh cehVarB2;
        y0u y0uVar2;
        if (yk6Var instanceof lve) {
            lveVar = (lve) yk6Var;
            int i4 = lveVar.l;
            if ((i4 & Level.ALL_INT) != 0) {
                lveVar.l = i4 - Level.ALL_INT;
            } else {
                lveVar = new lve(this, yk6Var);
            }
        } else {
            lveVar = new lve(this, yk6Var);
        }
        Object obj = lveVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i5 = lveVar.l;
        n7u n7uVar2 = null;
        if (i5 == 0) {
            hzg.W(obj);
            int i6 = i + 1;
            ur7 type = ((vr7) list.get(i6)).getType();
            c = 2;
            ur7 ur7Var = ur7.FreeDraw;
            zxm zxmVar = (zxm) this.b;
            if (type == ur7Var) {
                lveVar.h = list;
                lveVar.i = i6;
                lveVar.l = 1;
                Object objX = zxmVar.x(vieVar, pauVar, lveVar);
                if (objX != vo6Var) {
                    obj = objX;
                    i3 = i6;
                    list3 = list;
                    fnwVar = (fnw) obj;
                    if (fnwVar != null) {
                        hnw hnwVar = fnwVar.a;
                        List listS = x2j.S((vie) CollectionsKt.U(hnwVar.a), ((vr7) list3.get(i3)).b().c());
                        d7u d7uVar = new d7u(i3, vr7.c((vr7) list3.get(i3), listS));
                        f7u f7uVar = new f7u(new a1u((vie) CollectionsKt.U(listS)));
                        b1uVarB = ((vr7) CollectionsKt.d0(list3)).b();
                        uosVar = tos.a;
                        cehVarB = uosVar.b(y0u.class);
                        if (cehVarB.equals(uosVar.b(w0u.class))) {
                            y0uVar = (y0u) new w0u(b1uVarB.c());
                        } else if (cehVarB.equals(uosVar.b(x0u.class))) {
                            y0uVar = (y0u) new x0u(b1uVarB.c());
                        } else if (cehVarB.equals(uosVar.b(a1u.class))) {
                            y0uVar = (y0u) new a1u(b1uVarB.c());
                        } else if (cehVarB.equals(uosVar.b(y0u.class))) {
                            y0uVar = new y0u(b1uVarB.c());
                        } else {
                            if (cehVarB.equals(uosVar.b(z0u.class))) {
                                k530.l(rr4.l("Unsupported RouteHandle type: ", uosVar.b(y0u.class).A()));
                                return null;
                            }
                            y0uVar = (y0u) new z0u(b1uVarB.c());
                        }
                        g7u g7uVar = new g7u(y0uVar);
                        j7u[] j7uVarArr = new j7u[3];
                        j7uVarArr[0] = d7uVar;
                        j7uVarArr[1] = f7uVar;
                        j7uVarArr[c] = g7uVar;
                        n7uVar = new n7u(iz4.j(j7uVarArr), hnwVar.b);
                        n7uVar2 = n7uVar;
                    }
                }
            } else {
                vie vieVarC = ((vr7) list.get(i6)).b().c();
                lveVar.h = list;
                lveVar.i = i6;
                lveVar.l = 2;
                Object objZ = zxmVar.z(vieVar, vieVarC, pauVar, lveVar);
                if (objZ != vo6Var) {
                    obj = objZ;
                    i2 = i6;
                    list2 = list;
                    fnwVar2 = (fnw) obj;
                    if (fnwVar2 != null) {
                        hnw hnwVar2 = fnwVar2.a;
                        List list4 = hnwVar2.a;
                        d7u d7uVar2 = new d7u(i2, vr7.c((vr7) list2.get(i2), list4));
                        f7u f7uVar2 = new f7u(new a1u((vie) CollectionsKt.U(list4)));
                        b1uVarB2 = ((vr7) CollectionsKt.d0(list2)).b();
                        uosVar2 = tos.a;
                        cehVarB2 = uosVar2.b(y0u.class);
                        if (cehVarB2.equals(uosVar2.b(w0u.class))) {
                            y0uVar2 = (y0u) new w0u(b1uVarB2.c());
                        } else if (cehVarB2.equals(uosVar2.b(x0u.class))) {
                            y0uVar2 = (y0u) new x0u(b1uVarB2.c());
                        } else if (cehVarB2.equals(uosVar2.b(a1u.class))) {
                            y0uVar2 = (y0u) new a1u(b1uVarB2.c());
                        } else if (cehVarB2.equals(uosVar2.b(y0u.class))) {
                            y0uVar2 = new y0u(b1uVarB2.c());
                        } else {
                            if (cehVarB2.equals(uosVar2.b(z0u.class))) {
                                k530.l(rr4.l("Unsupported RouteHandle type: ", uosVar2.b(y0u.class).A()));
                                return null;
                            }
                            y0uVar2 = (y0u) new z0u(b1uVarB2.c());
                        }
                        n7uVar = new n7u(iz4.j(d7uVar2, f7uVar2, new g7u(y0uVar2)), hnwVar2.b);
                        n7uVar2 = n7uVar;
                    }
                }
            }
            return vo6Var;
        }
        if (i5 == 1) {
            i3 = lveVar.i;
            list3 = lveVar.h;
            hzg.W(obj);
            c = 2;
            fnwVar = (fnw) obj;
            if (fnwVar != null) {
                hnw hnwVar3 = fnwVar.a;
                List listS2 = x2j.S((vie) CollectionsKt.U(hnwVar3.a), ((vr7) list3.get(i3)).b().c());
                d7u d7uVar3 = new d7u(i3, vr7.c((vr7) list3.get(i3), listS2));
                f7u f7uVar3 = new f7u(new a1u((vie) CollectionsKt.U(listS2)));
                b1uVarB = ((vr7) CollectionsKt.d0(list3)).b();
                uosVar = tos.a;
                cehVarB = uosVar.b(y0u.class);
                if (cehVarB.equals(uosVar.b(w0u.class))) {
                    y0uVar = (y0u) new w0u(b1uVarB.c());
                } else if (cehVarB.equals(uosVar.b(x0u.class))) {
                    y0uVar = (y0u) new x0u(b1uVarB.c());
                } else if (cehVarB.equals(uosVar.b(a1u.class))) {
                    y0uVar = (y0u) new a1u(b1uVarB.c());
                } else if (cehVarB.equals(uosVar.b(y0u.class))) {
                    y0uVar = new y0u(b1uVarB.c());
                } else {
                    if (cehVarB.equals(uosVar.b(z0u.class))) {
                        k530.l(rr4.l("Unsupported RouteHandle type: ", uosVar.b(y0u.class).A()));
                        return null;
                    }
                    y0uVar = (y0u) new z0u(b1uVarB.c());
                }
                g7u g7uVar2 = new g7u(y0uVar);
                j7u[] j7uVarArr2 = new j7u[3];
                j7uVarArr2[0] = d7uVar3;
                j7uVarArr2[1] = f7uVar3;
                j7uVarArr2[c] = g7uVar2;
                n7uVar = new n7u(iz4.j(j7uVarArr2), hnwVar3.b);
                n7uVar2 = n7uVar;
            }
        } else {
            if (i5 != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = lveVar.i;
            list2 = lveVar.h;
            hzg.W(obj);
            fnwVar2 = (fnw) obj;
            if (fnwVar2 != null) {
                hnw hnwVar4 = fnwVar2.a;
                List list5 = hnwVar4.a;
                d7u d7uVar4 = new d7u(i2, vr7.c((vr7) list2.get(i2), list5));
                f7u f7uVar4 = new f7u(new a1u((vie) CollectionsKt.U(list5)));
                b1uVarB2 = ((vr7) CollectionsKt.d0(list2)).b();
                uosVar2 = tos.a;
                cehVarB2 = uosVar2.b(y0u.class);
                if (cehVarB2.equals(uosVar2.b(w0u.class))) {
                    y0uVar2 = (y0u) new w0u(b1uVarB2.c());
                } else if (cehVarB2.equals(uosVar2.b(x0u.class))) {
                    y0uVar2 = (y0u) new x0u(b1uVarB2.c());
                } else if (cehVarB2.equals(uosVar2.b(a1u.class))) {
                    y0uVar2 = (y0u) new a1u(b1uVarB2.c());
                } else if (cehVarB2.equals(uosVar2.b(y0u.class))) {
                    y0uVar2 = new y0u(b1uVarB2.c());
                } else {
                    if (cehVarB2.equals(uosVar2.b(z0u.class))) {
                        k530.l(rr4.l("Unsupported RouteHandle type: ", uosVar2.b(y0u.class).A()));
                        return null;
                    }
                    y0uVar2 = (y0u) new z0u(b1uVarB2.c());
                }
                n7uVar = new n7u(iz4.j(d7uVar4, f7uVar4, new g7u(y0uVar2)), hnwVar4.b);
                n7uVar2 = n7uVar;
            }
        }
        return n7uVar2 == null ? n7u.c : n7uVar2;
    }

    public qgn t() {
        egd egdVar = (egd) this.c;
        egdVar.getClass();
        khd khdVar = new khd(egdVar);
        qvu qvuVar = awu.b;
        cn1.d0(TimeUnit.MILLISECONDS, "unit is null");
        cn1.d0(qvuVar, "scheduler is null");
        zmk zmkVar = new zmk(khdVar, qvuVar, (byte) 5);
        byte b = 6;
        return new bfw(new xe5(zmkVar, new cjd(b), null, (byte) 1), new k8c(new ojd(this, b), (byte) 27), (byte) 0).m();
    }

    public z620 u(c720 c720Var) {
        String str;
        Context context = (Context) this.c;
        c720Var.getClass();
        ArrayList arrayList = c720Var.a;
        Iterator it = arrayList.iterator();
        double d = 0.0d;
        while (it.hasNext()) {
            Iterator it2 = ((a720) it.next()).e.iterator();
            while (it2.hasNext()) {
                d += ((n720) it2.next()).f.b;
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            oz4.w(arrayList2, ((a720) it3.next()).e);
        }
        long size = arrayList2.size();
        int i = (int) d;
        Integer numValueOf = Integer.valueOf((int) e(d).getValue());
        String string = context.getString(R.string.user_stats_thousand);
        List listJ = iz4.j("", string, sh5.p(context, R.string.user_stats_million, string));
        long jLongValue = numValueOf.longValue();
        double d2 = jLongValue;
        int iFloor = (int) Math.floor(Math.log10(d2));
        int i2 = iFloor / 3;
        if (iFloor < 3 || i2 >= listJ.size()) {
            str = new DecimalFormat("#,##0").format(jLongValue);
            str.getClass();
        } else {
            DecimalFormat decimalFormat = new DecimalFormat("0.#");
            decimalFormat.setRoundingMode(RoundingMode.DOWN);
            str = decimalFormat.format(d2 / Math.pow(10.0d, i2 * 3)) + listJ.get(i2);
        }
        String str2 = str;
        Serializable serializableH = chj.H(e(d), context, 0);
        ect ectVar = gct.c;
        if (serializableH instanceof fct) {
            serializableH = null;
        }
        String str3 = (String) serializableH;
        if (str3 == null) {
            str3 = "-";
        }
        return new z620(size, str2, str3, i);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object v(long j, yk6 yk6Var) {
        gsc gscVar;
        fb20 fb20Var;
        if (yk6Var instanceof gsc) {
            gscVar = (gsc) yk6Var;
            int i = gscVar.k;
            if ((i & Level.ALL_INT) != 0) {
                gscVar.k = i - Level.ALL_INT;
            } else {
                gscVar = new gsc(this, yk6Var);
            }
        } else {
            gscVar = new gsc(this, yk6Var);
        }
        Object obj = gscVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = gscVar.k;
        if (i2 == 0) {
            hzg.W(obj);
            fb20 fb20Var2 = fb20.m;
            mq50 mq50Var = (mq50) this.b;
            bhp bhpVar = bhp.TopSights;
            gscVar.h = fb20Var2;
            gscVar.k = 1;
            Object objQ = mq50Var.q(j, bhpVar, gscVar);
            if (objQ == vo6Var) {
                return vo6Var;
            }
            obj = objQ;
            fb20Var = fb20Var2;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fb20Var = gscVar.h;
            hzg.W(obj);
        }
        sr1 sr1Var = (sr1) this.c;
        fb20Var.getClass();
        return fb20.F((fjp) obj, sr1Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public Object w(leg legVar, m400 m400Var, yk6 yk6Var) {
        j2h j2hVar;
        leg legVar2;
        if (yk6Var instanceof j2h) {
            j2hVar = (j2h) yk6Var;
            int i = j2hVar.k;
            if ((i & Level.ALL_INT) != 0) {
                j2hVar.k = i - Level.ALL_INT;
            } else {
                j2hVar = new j2h(this, yk6Var);
            }
        } else {
            j2hVar = new j2h(this, yk6Var);
        }
        Object obj = j2hVar.i;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = j2hVar.k;
        if (i2 == 0) {
            hzg.W(obj);
            j2hVar.h = legVar;
            j2hVar.k = 1;
            Object objInvoke = m400Var.invoke(j2hVar);
            if (objInvoke == obj2) {
                return obj2;
            }
            legVar2 = legVar;
            obj = objInvoke;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            leg legVar3 = j2hVar.h;
            hzg.W(obj);
            legVar2 = legVar3;
        }
        m900 m900Var = (m900) obj;
        if (m900Var == null) {
            return Boolean.FALSE;
        }
        ri1 ri1Var = ri1.a;
        Context context = (Context) this.b;
        ri1Var.getClass();
        String strA = ri1.a(context);
        long j = m900Var.a;
        String strA2 = z7v.a("VSVyEmxVWhNSCAQKbj1aG3k0ZlRQJWEbbzV0EX85XAs=");
        legVar2.getClass();
        oeg oegVar = new oeg(strA, d6e.j(j, "photos/", "/image"), legVar2, tdg.b, strA2, false, null, false, false, null, null, null, null, null, null, 65504);
        s1s s1sVar = (s1s) ((u1s) this.c).d.getValue();
        r1s r1sVarA = s1sVar != null ? s1sVar.a(oegVar.p) : null;
        if (r1sVarA != null) {
            r1sVarA.close();
        }
        return Boolean.valueOf(r1sVarA != null);
    }

    @Override // defpackage.khj
    public vgj w0(String str, String str2) {
        str.getClass();
        String str3 = str + str2 + ((String) null);
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.c;
        Object obj = concurrentHashMap.get(str3);
        if (obj == null) {
            ehj ehjVarA = ((c1v) this.b).a(str);
            if (str2 != null) {
                ehjVarA.d(str2);
            }
            ugj ugjVarBuild = ehjVarA.build();
            ugjVarBuild.getClass();
            dhj dhjVar = new dhj(ugjVarBuild);
            Object objPutIfAbsent = concurrentHashMap.putIfAbsent(str3, dhjVar);
            obj = objPutIfAbsent == null ? dhjVar : objPutIfAbsent;
        }
        return (vgj) obj;
    }

    @Override // defpackage.h46
    public ddw x(String str) {
        str.getClass();
        cdo cdoVar = (cdo) this.c;
        cdoVar.getClass();
        ddw<e56> connectionByCursor = cdoVar.a.getConnectionByCursor(str);
        connectionByCursor.getClass();
        return connectionByCursor.l(tvu.a);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object y(s0k s0kVar, yk6 yk6Var) {
        vqe vqeVar;
        Object fctVar;
        if (yk6Var instanceof vqe) {
            vqeVar = (vqe) yk6Var;
            int i = vqeVar.j;
            if ((i & Level.ALL_INT) != 0) {
                vqeVar.j = i - Level.ALL_INT;
            } else {
                vqeVar = new vqe(this, yk6Var);
            }
        } else {
            vqeVar = new vqe(this, yk6Var);
        }
        Object objN = vqeVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = vqeVar.j;
        try {
            if (i2 == 0) {
                hzg.W(objN);
                ect ectVar = gct.c;
                bfw bfwVarC0 = ((v1k) this.b).c0(s0kVar.a);
                vqeVar.j = 1;
                objN = p45.n(bfwVarC0, vqeVar);
                if (objN == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(objN);
            }
            fctVar = (Long) objN;
            ect ectVar2 = gct.c;
        } catch (Throwable th) {
            ect ectVar3 = gct.c;
            fctVar = new fct(th);
        }
        Throwable thB = gct.b(fctVar);
        if (thB == null) {
            return (Long) fctVar;
        }
        tfj.h(((ofy) this.c).a(), "GetMapLayerDownloadSizeUseCase", "Problem getting map layer download size", thB, null, null, 24);
        return null;
    }

    @Override // defpackage.h46
    public ddw z(boolean z) {
        cdo cdoVar = (cdo) this.c;
        long j = ((b46) this.b).b;
        u26 u26Var = u26.Following;
        ddw connectionStatusesForUser$default = p56.getConnectionStatusesForUser$default(cdoVar.a, j, u26Var != null ? u26Var.getApiValue() : null, 0, 4, null);
        connectionStatusesForUser$default.getClass();
        return connectionStatusesForUser$default.l(tvu.a);
    }

    public /* synthetic */ tab(Object obj, Object obj2) {
        this.b = obj;
        this.c = obj2;
    }

    public tab(s9 s9Var, u8h u8hVar) {
        s9Var.getClass();
        u8hVar.getClass();
        this.b = s9Var;
        this.c = u8hVar;
    }

    public tab(haj hajVar, egd egdVar) {
        hajVar.getClass();
        egdVar.getClass();
        this.b = hajVar;
        this.c = egdVar;
    }

    public tab(g0r g0rVar, Context context) {
        g0rVar.getClass();
        context.getClass();
        this.b = g0rVar;
        this.c = context;
    }

    @Override // defpackage.bhx
    public void cancel() {
    }

    @Override // defpackage.qcg
    public void onCancel() {
    }

    public tab(axt axtVar, s0u s0uVar) {
        axtVar.getClass();
        s0uVar.getClass();
        this.b = axtVar;
        this.c = s0uVar;
    }

    public tab(wu7 wu7Var, pbu pbuVar) {
        wu7Var.getClass();
        pbuVar.getClass();
        this.b = wu7Var;
        this.c = pbuVar;
    }

    public tab(hz0 hz0Var, a5j a5jVar) {
        hz0Var.getClass();
        a5jVar.getClass();
        this.b = hz0Var;
        this.c = a5jVar;
    }

    public tab(cqs cqsVar, int[] iArr) {
        this.b = sfg.u(cqsVar);
        this.c = iArr;
    }
}
