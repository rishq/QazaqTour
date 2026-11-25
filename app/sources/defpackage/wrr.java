package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Looper;
import android.os.SystemClock;
import com.alltrails.alltrails.ui.homepage.c;
import com.alltrails.alltrails.ui.map.mapviewcontrols.bottomsheet.mapoptions.MapOptionsArgs;
import com.alltrails.model.MapIdentifier;
import com.alltrails.shared.tooltips.domain.Tooltip;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class wrr implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ wrr(Object obj, Object obj2, Object obj3, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Map mapB;
        Map mapB2;
        Object fctVar;
        Integer num;
        Integer num2;
        Integer num3;
        boolean z = false;
        i = 0;
        int i = 0;
        z = false;
        z = false;
        byte b = 2;
        byte b2 = 1;
        ?? r5 = 0;
        Object obj = null;
        switch (this.b) {
            case 0:
                zrr zrrVar = (zrr) this.c;
                dgn dgnVar = (dgn) this.d;
                djx djxVar = (djx) this.e;
                zrrVar.e.b(((y2r) dgnVar.c).a(), zrrVar.i);
                if (!zrrVar.i) {
                    zrrVar.i = true;
                    zrrVar.j = (kps) dgnVar.d;
                    ln1.f0(zrrVar.f, null, null, new gmq((Object) zrrVar, (Object) dgnVar, (Object) djxVar, (Continuation) null, (byte) 8), 3);
                }
                return Unit.a;
            case 1:
                h4k h4kVar = (h4k) this.c;
                Function0 function0 = (Function0) this.d;
                a2k a2kVar = (a2k) this.e;
                if (h4kVar.f) {
                    function0.invoke();
                } else {
                    ((g4k) a2kVar).P6();
                }
                return Unit.a;
            case 2:
                uhl uhlVar = (uhl) this.c;
                uhl uhlVar2 = (uhl) this.d;
                w5x w5xVar = (w5x) this.e;
                if (!StringsKt.T((String) uhlVar.getValue()) && !StringsKt.T((String) uhlVar2.getValue()) && ((Boolean) w5xVar.getValue()).booleanValue()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 3:
                Context context = (Context) this.c;
                eus eusVar = (eus) this.d;
                uhl uhlVar3 = (uhl) this.e;
                l3j.M(context, Uri.parse(eusVar.a), 60);
                uhlVar3.setValue(null);
                return Unit.a;
            case 4:
                q3c q3cVar = (q3c) this.c;
                Function0 function1 = (Function0) this.d;
                c cVar = (c) this.e;
                es0 es0Var = (es0) function1.invoke();
                q3cVar.getClass();
                es0Var.getClass();
                q3cVar.n.b(new xpb(es0Var));
                cVar.F6("");
                q3cVar.B6(true);
                return Unit.a;
            case 5:
                q5z q5zVar = (q5z) this.c;
                Function0 function2 = (Function0) this.d;
                ybb ybbVar = (ybb) this.e;
                Tooltip.Explore.NewMapLayers newMapLayers = Tooltip.Explore.NewMapLayers.INSTANCE;
                List listJ = iz4.j(Tooltip.Explore.HeatMap.INSTANCE, newMapLayers);
                i5z i5zVar = (i5z) q5zVar.p.b.getValue();
                MapOptionsArgs.InitialTab initialTab = (Intrinsics.f(i5zVar != null ? i5zVar.i : 0, newMapLayers) || ((Boolean) function2.invoke()).booleanValue()) ? MapOptionsArgs.InitialTab.Conditions : MapOptionsArgs.InitialTab.BaseMap;
                q5zVar.E6(listJ);
                ybbVar.invoke(initialTab);
                return Unit.a;
            case 6:
                String str = (String) this.c;
                ket ketVar = (ket) this.d;
                uhl uhlVar4 = (uhl) this.e;
                ketVar.m(new po(b0f.m((qbt) uhlVar4.getValue()), str, b0f.g((qbt) uhlVar4.getValue())));
                return Unit.a;
            case 7:
                Function0 function3 = (Function0) this.c;
                Function1 function4 = (Function1) this.d;
                Function0 function5 = (Function0) this.e;
                function3.invoke();
                function4.invoke(fft.a);
                function5.invoke();
                return Unit.a;
            case 8:
                Function0 function6 = (Function0) this.c;
                Function1 function7 = (Function1) this.d;
                Function1 function8 = (Function1) this.e;
                function6.invoke();
                function7.invoke(ret.a);
                function8.invoke(k7q.a);
                return Unit.a;
            case 9:
                nrt nrtVar = (nrt) this.c;
                Activity activity = (Activity) this.d;
                uhl uhlVar5 = (uhl) this.e;
                nrtVar.F6(new zet(true));
                if (activity != null) {
                    p0n.k(activity);
                }
                uhlVar5.setValue(null);
                return Unit.a;
            case 10:
                foj fojVar = (foj) this.c;
                drh drhVar = (drh) this.d;
                uhl uhlVar6 = (uhl) this.e;
                fojVar.a(drhVar, null);
                uhlVar6.setValue(null);
                return Unit.a;
            case 11:
                Function1 function9 = (Function1) this.c;
                pnt pntVar = (pnt) this.d;
                Function0 function10 = (Function0) this.e;
                function9.invoke(pntVar);
                function10.invoke();
                return Unit.a;
            case 12:
                uhl uhlVar7 = (uhl) this.c;
                imi imiVar = (imi) this.d;
                uhl uhlVar8 = (uhl) this.e;
                uhlVar7.setValue(e250.S((nsw) imiVar.l.getValue()));
                uhlVar8.setValue(Boolean.TRUE);
                return Unit.a;
            case 13:
                Function1 function11 = (Function1) this.c;
                fqw fqwVar = (fqw) this.d;
                w5x w5xVar2 = (w5x) this.e;
                int iB = gmk.b((fqwVar.g() * ((Number) w5xVar2.getValue()).intValue()) + 2.0f);
                if (iB >= 0 && iB < ((Number) w5xVar2.getValue()).intValue()) {
                    i = iB;
                }
                fqwVar.h(i / ((Number) w5xVar2.getValue()).intValue());
                function11.invoke(new kmo(i));
                return Unit.a;
            case 14:
                Map map = (Map) this.c;
                y0v y0vVar = (y0v) this.d;
                bal balVar = (bal) this.e;
                map.getClass();
                Set<Map.Entry> setEntrySet = map.entrySet();
                int iA = rjk.a(jz4.q(10, setEntrySet));
                if (iA < 16) {
                    iA = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
                for (Map.Entry entry : setEntrySet) {
                    linkedHashMap.put(d6e.m((String) entry.getKey(), "-duration-ms"), String.valueOf(((Number) entry.getValue()).longValue()));
                }
                try {
                    bqj bqjVar = new bqj();
                    Long l = y0vVar.i;
                    Long l2 = y0vVar.j;
                    if (l != null && l2 != null && l2.longValue() > l.longValue()) {
                        y0vVar.g(bqjVar, l2.longValue() - l.longValue());
                        y0vVar.f(bqjVar);
                    }
                    mapB = bqjVar.b();
                    break;
                } catch (Throwable unused) {
                    mapB = aaa.b;
                    mapB.getClass();
                }
                LinkedHashMap linkedHashMapH = sjk.h(linkedHashMap, mapB);
                PackageInfo packageInfo = (PackageInfo) ((qtg) balVar.d().c).t.getValue();
                long jD = ((blg) balVar.g()).b.d();
                u0v u0vVar = new u0v(balVar, b2);
                u0v u0vVar2 = new u0v(balVar, b);
                hct hctVar = hct.c;
                try {
                    bqj bqjVar2 = new bqj();
                    k.o(bqjVar2, u0vVar, hctVar);
                    if (packageInfo != null) {
                        long j = packageInfo.firstInstallTime;
                        Long lValueOf = (1 > j || j > jD) ? null : Long.valueOf((jD - j) / 1000);
                        if (lValueOf != null) {
                        }
                        long j2 = packageInfo.lastUpdateTime;
                        Long lValueOf2 = (1 > j2 || j2 > jD) ? null : Long.valueOf((jD - j2) / 1000);
                        if (lValueOf2 != null) {
                        }
                    }
                    k.n(bqjVar2, u0vVar2);
                    bqjVar2.put("seconds-since-boot", String.valueOf(SystemClock.uptimeMillis() / 1000));
                    try {
                        ect ectVar = gct.c;
                        Context context2 = (Context) balVar.e().c;
                        File file = new File(new File(context2.getApplicationInfo().dataDir, "shared_prefs"), context2.getPackageName() + "_preferences.xml");
                        if (!file.exists()) {
                            file = null;
                        }
                        fctVar = file != null ? Long.valueOf(file.length()) : null;
                    } catch (Throwable th) {
                        ect ectVar2 = gct.c;
                        fctVar = new fct(th);
                    }
                    if (!(fctVar instanceof fct)) {
                        obj = fctVar;
                    }
                    Long l3 = (Long) obj;
                    if (l3 != null && l3.longValue() > 0) {
                        bqjVar2.put("prefs-file-bytes", String.valueOf(l3.longValue()));
                    }
                    mapB2 = bqjVar2.b();
                    break;
                } catch (Throwable unused2) {
                    mapB2 = aaa.b;
                    mapB2.getClass();
                }
                return sjk.h(linkedHashMapH, mapB2);
            case 15:
                Function0 function12 = (Function0) this.c;
                Function1 function13 = (Function1) this.d;
                idv idvVar = (idv) this.e;
                function12.invoke();
                function13.invoke(Integer.valueOf(idvVar.a));
                return Unit.a;
            case 16:
                Function1 function14 = (Function1) this.c;
                String str2 = (String) this.d;
                uhl uhlVar9 = (uhl) this.e;
                function14.invoke(str2);
                uhlVar9.setValue(null);
                return Unit.a;
            case 17:
                xd30 xd30Var = (xd30) this.c;
                Function0 function15 = (Function0) this.d;
                hqw hqwVar = (hqw) this.e;
                hqwVar.h(hqwVar.g() + 1);
                if (hqwVar.g() >= xd30Var.a().b.size()) {
                    function15.invoke();
                }
                return Unit.a;
            case 18:
                qtg qtgVar = (qtg) this.c;
                ecf ecfVar = (ecf) this.d;
                v2y v2yVar = (v2y) this.e;
                cr4 cr4Var = qtgVar.d;
                Thread thread = ((Looper) v2yVar.getValue()).getThread();
                thread.getClass();
                vqy vqyVar = (vqy) ecfVar.c;
                int iIntValue = (vqyVar == null || (num3 = vqyVar.e) == null) ? 5 : num3.intValue();
                vqy vqyVar2 = (vqy) ecfVar.c;
                return new zqy(cr4Var, thread, iIntValue, (vqyVar2 == null || (num2 = vqyVar2.c) == null) ? 80 : num2.intValue(), (vqyVar2 == null || (num = vqyVar2.d) == null) ? 200 : num.intValue());
            case 19:
                Function1 function16 = (Function1) this.c;
                Object obj2 = this.d;
                uhl uhlVar10 = (uhl) this.e;
                function16.invoke(obj2);
                uhlVar10.setValue(Boolean.FALSE);
                return Unit.a;
            case 20:
                m3z m3zVar = (m3z) this.c;
                Context context3 = (Context) this.d;
                m7v m7vVar = (m7v) this.e;
                nv5 nv5Var = m3zVar.b;
                g3z g3zVarD = m7vVar.d();
                nv5Var.getClass();
                nv5.B(context3, g3zVarD);
                return Unit.a;
            case 21:
                i5z i5zVar2 = (i5z) this.c;
                Function0 function17 = (Function0) this.d;
                Function1 function18 = (Function1) this.e;
                Object obj3 = i5zVar2.a;
                if ((obj3 instanceof Tooltip.TooltipSequence ? (Tooltip.TooltipSequence) obj3 : null) != null) {
                    function17.invoke();
                } else {
                    Tooltip tooltip = i5zVar2.i;
                    tooltip.getClass();
                    function18.invoke(tooltip instanceof Tooltip.TrailDetail.CustomRouteEditor ? u3z.a : null);
                }
                return Unit.a;
            case 22:
                ygz ygzVar = (ygz) this.c;
                jhz jhzVar = (jhz) this.d;
                y60 y60Var = (y60) this.e;
                tc5 tc5Var = jhzVar.c;
                ygz.H(ygzVar, new MapIdentifier(tc5Var != null ? tc5Var.getMapRemoteId() : null, tc5Var != null ? tc5Var.getMapLocalId() : null, Long.valueOf(y60Var.b), null, 8, null), null, 2);
                return Unit.a;
            case 23:
                Function2 function19 = (Function2) this.c;
                unz unzVar = (unz) this.d;
                uhl uhlVar11 = (uhl) this.e;
                MapIdentifier mapIdentifier = unzVar.a.c;
                vn9 vn9Var = (vn9) uhlVar11.getValue();
                function19.invoke(mapIdentifier, ((vn9Var instanceof rn9) || Intrinsics.f(vn9Var, sn9.a)) ? qc00.Downloading : Intrinsics.f(vn9Var, pn9.a) ? qc00.Downloaded : qc00.Download);
                return Unit.a;
            case 24:
                n500 n500Var = (n500) this.c;
                uhl uhlVar12 = (uhl) this.d;
                d000 d000Var = (d000) this.e;
                kup kupVar = (kup) uhlVar12.getValue();
                if (kupVar != null) {
                    d000Var.a(new qpz(kupVar.a, kupVar.b));
                }
                uhlVar12.setValue(null);
                ln1.f0(a930.G(n500Var), null, null, new ywz(b2, n500Var, r5), 3);
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                Function0 function20 = (Function0) this.c;
                kmd kmdVar = (kmd) this.d;
                dol dolVar = (dol) this.e;
                function20.invoke();
                kmd.a(kmdVar);
                dolVar.e();
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                au00 au00Var = (au00) this.c;
                Function0 function21 = (Function0) this.d;
                uwl uwlVar = (uwl) this.e;
                if (au00Var == au00.Result) {
                    function21.invoke();
                }
                uwlVar.b();
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                Function1 function22 = (Function1) this.c;
                f210 f210Var = (f210) this.d;
                Function1 function23 = (Function1) this.e;
                function22.invoke(mzt.a);
                n03 key = ((z110) f210Var).getKey();
                if (key != null) {
                    function23.invoke(key);
                }
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                Function1 function24 = (Function1) this.c;
                Function2 function25 = (Function2) this.d;
                f210 f210Var2 = (f210) this.e;
                function24.invoke(mzt.a);
                function25.invoke(l03.a, ((b210) f210Var2).a);
                return Unit.a;
            default:
                ccc cccVar = (ccc) this.c;
                uhl uhlVar13 = (uhl) this.d;
                uhl uhlVar14 = (uhl) this.e;
                uhlVar13.setValue(cccVar);
                uhlVar14.setValue(Boolean.FALSE);
                return Unit.a;
        }
    }
}
