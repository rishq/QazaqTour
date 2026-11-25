package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Region;
import android.net.Uri;
import ch.qos.logback.classic.Level;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.model.MapIdentifier;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import io.embrace.android.embracesdk.internal.api.delegate.FlutterInternalInterfaceImpl;
import io.embrace.android.embracesdk.internal.api.delegate.UnityInternalInterfaceImpl;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Stack;
import java.util.concurrent.ScheduledFuture;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class kvf implements qlv, pyj, tl6, vfy, b5o, mat, pfu, mr1 {
    public Object b;

    public kvf(byte b) {
        switch (b) {
            case 9:
                this.b = new HashMap();
                break;
            case 21:
                this.b = new ub2(Integer.MAX_VALUE, (LinkedHashMap) null, 6);
                break;
            case 22:
                this.b = new Stack();
                break;
            case 24:
                this.b = new Region();
                break;
            default:
                yvv yvvVar = yvv.UNKNOWN;
                yvvVar.getClass();
                this.b = yvvVar;
                break;
        }
    }

    public static as3 k(kvf kvfVar, as3 as3Var, as3 as3Var2) {
        kvfVar.m(as3Var);
        kvfVar.m(as3Var2);
        Stack stack = (Stack) kvfVar.b;
        as3 dwtVar = (as3) stack.pop();
        while (!stack.isEmpty()) {
            dwtVar = new dwt((as3) stack.pop(), dwtVar);
        }
        return dwtVar;
    }

    public static void q(Context context, jo joVar, to toVar, ktr ktrVar) {
        xa40.a(context);
        if (((Boolean) ac40.h.e()).booleanValue()) {
            if (((Boolean) qb40.d.c.a(xa40.Oa)).booleanValue()) {
                z740.b.execute(new hb4(context, joVar, toVar, false, ktrVar, (byte) 5));
                return;
            }
        }
        new pl40(context, joVar, toVar.a, (byte) 0).C(ktrVar);
    }

    public static uuo z(tix tixVar) {
        String str;
        String str2;
        qix qixVar = tixVar.a;
        mrd mrdVar = tixVar.b;
        if (qixVar == null || (str = qixVar.a) == null || StringsKt.T(str)) {
            str = null;
        }
        if (mrdVar == null || (str2 = mrdVar.a) == null || StringsKt.T(str2)) {
            str2 = null;
        }
        if (str == null || str2 == null) {
            return null;
        }
        return new uuo(str, str2, mrdVar != null ? mrdVar.b : null);
    }

    @Override // defpackage.tl6
    public Object Q(Object obj) {
        return Optional.ofNullable(((tl6) this.b).Q((pbt) obj));
    }

    @Override // defpackage.pfu
    public ofu a(String str) {
        str.getClass();
        lsx lsxVar = (lsx) this.b;
        String databaseName = lsxVar.getDatabaseName();
        if (databaseName == null) {
            if (!str.equals(":memory:")) {
                wg3.l(d6e.B("This driver is configured to open an in-memory database but a file-based named '", str, "' was requested."));
                return null;
            }
        } else if (!databaseName.equals(str) && !StringsKt.k0('/', databaseName, databaseName).equals(StringsKt.k0('/', str, str))) {
            wg3.l(u.k("This driver is configured to open a database named '", lsxVar.getDatabaseName(), "' but '", str, "' was requested."));
            return null;
        }
        return new isx(lsxVar.L0());
    }

    @Override // defpackage.qlv
    public void b(rlv rlvVar) {
        lvf lvfVar = (lvf) this.b;
        lvfVar.r.b(lvfVar);
    }

    @Override // defpackage.mr1
    public Object c(xyu xyuVar, Float f, Float f2, Function1 function1, gpw gpwVar) {
        float fFloatValue = f.floatValue();
        float fFloatValue2 = f2.floatValue();
        Object objI = x2j.I(xyuVar, Math.signum(fFloatValue2) * Math.abs(fFloatValue), fFloatValue, p45.a(28, 0.0f, fFloatValue2), (te1) this.b, function1, gpwVar);
        return objI == vo6.COROUTINE_SUSPENDED ? objI : (oe1) objI;
    }

    @Override // defpackage.pyj
    public void d(MapIdentifier mapIdentifier) {
        if (mapIdentifier != null) {
            ((xrj) this.b).h.d(mapIdentifier);
        }
    }

    @Override // defpackage.mat
    public void f(fco fcoVar) {
        fcoVar.invoke((ub2) this.b);
    }

    @Override // defpackage.vfy
    public void g(eaz eazVar, ruw ruwVar, ivw ivwVar) {
        eazVar.getClass();
        ruwVar.getClass();
        i7a i7aVar = (i7a) this.b;
        String name = ivwVar.getName();
        name.getClass();
        String strO = d6e.o(ruwVar.a(), "#", name);
        int eazVar2 = eazVar.getInstance();
        String strK = sdx.K(ModuleDescriptor.MODULE_VERSION, eazVar2 == 0 ? "at:".concat(strO) : coi.g("at:", eazVar2, "-", strO));
        s21 s21Var = (s21) ((d92) i7aVar.c);
        if (s21Var.d()) {
            s21Var.c(strK);
        }
    }

    @Override // defpackage.pfu
    public boolean j() {
        return true;
    }

    public void l() {
        try {
            ect ectVar = gct.c;
            ((ScheduledFuture) this.b).cancel(false);
        } catch (Throwable unused) {
            ect ectVar2 = gct.c;
        }
    }

    public void m(as3 as3Var) {
        if (!as3Var.p()) {
            if (!(as3Var instanceof dwt)) {
                String strValueOf = String.valueOf(as3Var.getClass());
                k530.l(u.p(new StringBuilder(strValueOf.length() + 49), "Has a new type of ByteString been created? Found ", strValueOf));
                return;
            } else {
                dwt dwtVar = (dwt) as3Var;
                m(dwtVar.d);
                m(dwtVar.e);
                return;
            }
        }
        int size = as3Var.size();
        int[] iArr = dwt.i;
        int iBinarySearch = Arrays.binarySearch(iArr, size);
        if (iBinarySearch < 0) {
            iBinarySearch = (-(iBinarySearch + 1)) - 1;
        }
        int i = iArr[iBinarySearch + 1];
        Stack stack = (Stack) this.b;
        if (stack.isEmpty() || ((as3) stack.peek()).size() >= i) {
            stack.push(as3Var);
            return;
        }
        int i2 = iArr[iBinarySearch];
        as3 dwtVar2 = (as3) stack.pop();
        while (!stack.isEmpty() && ((as3) stack.peek()).size() < i2) {
            dwtVar2 = new dwt((as3) stack.pop(), dwtVar2);
        }
        dwt dwtVar3 = new dwt(dwtVar2, as3Var);
        while (!stack.isEmpty()) {
            int[] iArr2 = dwt.i;
            int iBinarySearch2 = Arrays.binarySearch(iArr2, dwtVar3.c);
            if (iBinarySearch2 < 0) {
                iBinarySearch2 = (-(iBinarySearch2 + 1)) - 1;
            }
            if (((as3) stack.peek()).size() >= iArr2[iBinarySearch2 + 1]) {
                break;
            } else {
                dwtVar3 = new dwt((as3) stack.pop(), dwtVar3);
            }
        }
        stack.push(dwtVar3);
    }

    @Override // defpackage.vfy
    public void n(eaz eazVar, ruw ruwVar, hvw hvwVar) {
        eazVar.getClass();
        ruwVar.getClass();
        i7a i7aVar = (i7a) this.b;
        String strA = ruwVar.a();
        String strA2 = ruwVar.a();
        int eazVar2 = eazVar.getInstance();
        yup yupVar = new yup(eazVar, strA, sdx.K(ModuleDescriptor.MODULE_VERSION, eazVar2 == 0 ? rr4.l("at:", strA2) : coi.g("at:", eazVar2, "-", strA2)));
        String strA3 = ruwVar.a();
        int eazVar3 = eazVar.getInstance();
        i7aVar.p(yupVar, sdx.K(ModuleDescriptor.MODULE_VERSION, eazVar3 == 0 ? rr4.l("at:", strA3) : coi.g("at:", eazVar3, "-", strA3)));
    }

    public LinkedHashMap o(Map map, long j) {
        map.getClass();
        long jA = ((duy) ((g4y) this.b)).a();
        int i = xty.b;
        long jM = wu9.m(jA, j);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (Intrinsics.h(((ovy) entry.getValue()).b, wu9.f(jM)) > 0) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap;
    }

    @Override // defpackage.b5o
    public void p(Exception exc) {
        exc.getClass();
        ((tw3) ((dgn) this.b).d).b(exc);
    }

    public jat r() {
        return new jat(new ub2(Integer.MAX_VALUE, new LinkedHashMap(sjk.m(((ub2) this.b).c)), 2), null);
    }

    public Object s(yk6 yk6Var) {
        return ((mgq) this.b).i(yk6Var);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    public Object t(eez eezVar, boolean z, ggz ggzVar, q9k q9kVar, wm9 wm9Var, bb9 bb9Var, boolean z2, yk6 yk6Var) {
        r1m r1mVar;
        z1m z1mVar;
        t1m t1mVar;
        wm9 wm9Var2;
        Object objJ;
        t1m t1mVar2;
        boolean z3;
        Pair pair;
        rxq rxqVar;
        q9k q9kVar2 = q9kVar;
        if (yk6Var instanceof r1m) {
            r1mVar = (r1m) yk6Var;
            int i = r1mVar.o;
            if ((i & Level.ALL_INT) != 0) {
                r1mVar.o = i - Level.ALL_INT;
            } else {
                r1mVar = new r1m(this, yk6Var);
            }
        } else {
            r1mVar = new r1m(this, yk6Var);
        }
        r1m r1mVar2 = r1mVar;
        Object obj = r1mVar2.m;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = r1mVar2.o;
        if (i2 == 0) {
            hzg.W(obj);
            r30 r30Var = q9kVar2.a;
            long j = r30Var != null ? r30Var.a : 0L;
            String name = null;
            if (ggzVar != null) {
                name = ggzVar.getName();
            }
            if (name == null) {
                name = "";
            }
            z1mVar = new z1m(name, ggzVar != null ? fti.f0(ggzVar) : R.drawable.ic_denali_hiking);
            if (eezVar.isPaused()) {
                t1mVar = t1m.Paused;
            } else {
                t1mVar = eezVar.isRecording() ? t1m.InProgress : t1m.PreStart;
            }
            ykg ykgVar = (ykg) this.b;
            long j2 = j;
            boolean z4 = q9kVar2.b;
            boolean z5 = j2 > 0;
            r1mVar2.h = q9kVar2;
            wm9Var2 = wm9Var;
            r1mVar2.i = wm9Var2;
            r1mVar2.j = z1mVar;
            r1mVar2.k = t1mVar;
            r1mVar2.l = z2;
            r1mVar2.o = 1;
            objJ = ykgVar.J(z1mVar, z, j2, z4, z2, bb9Var, z5, r1mVar2);
            if (objJ == vo6Var) {
                return vo6Var;
            }
            t1mVar2 = t1mVar;
            z3 = z2;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            boolean z6 = r1mVar2.l;
            t1m t1mVar3 = r1mVar2.k;
            z1m z1mVar2 = r1mVar2.j;
            wm9 wm9Var3 = r1mVar2.i;
            q9k q9kVar3 = r1mVar2.h;
            hzg.W(obj);
            z3 = z6;
            wm9Var2 = wm9Var3;
            objJ = obj;
            t1mVar2 = t1mVar3;
            q9kVar2 = q9kVar3;
            z1mVar = z1mVar2;
        }
        List list = (List) objJ;
        boolean z7 = q9kVar2.b;
        if (wm9Var2.e) {
            txq txqVar = new txq(wm9Var2);
            bpy bpyVar = new bpy(R.string.navigator_bottom_sheet_activation_start);
            kxq kxqVar = new kxq(h1m.Start);
            mx8 mx8Var = mx8.a;
            pair = new Pair(txqVar, new rxq(bpyVar, kxqVar, ex8.k));
        } else {
            pair = new Pair(new uxq(), new qxq(wm9Var2));
        }
        vxq vxqVar = (vxq) pair.b;
        sxq sxqVar = (sxq) pair.c;
        if (z7) {
            rxqVar = new rxq(new bpy(R.string.navigator_bottom_sheet_activity), new mxq(tom.Activity), new w8g(z1mVar.b));
        } else {
            bpy bpyVar2 = new bpy(R.string.navigator_bottom_sheet_directions);
            mxq mxqVar = new mxq(tom.PersistentFooterDrivingDirections);
            mx8 mx8Var2 = mx8.a;
            rxqVar = new rxq(bpyVar2, mxqVar, bx8.p);
        }
        tfg tfgVarC0 = isg.c0(w52.v(new sxq[]{rxqVar, sxqVar}));
        bpy bpyVar3 = new bpy(R.string.navigator_bottom_sheet_more);
        mx8 mx8Var3 = mx8.a;
        return new kpl(t1mVar2, z3, new wxq(tfgVarC0, list, vxqVar, new efo(bpyVar3)));
    }

    public void u(erh erhVar) {
        Object fctVar;
        WeakReference weakReference = ((ki) this.b).d;
        Activity activity = weakReference != null ? (Activity) weakReference.get() : null;
        if (activity != null) {
            String str = erhVar.a;
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + str));
            intent.addFlags(1207959552);
            try {
                ect ectVar = gct.c;
                activity.startActivity(intent, null);
                fctVar = Unit.a;
            } catch (Throwable th) {
                ect ectVar2 = gct.c;
                fctVar = new fct(th);
            }
            if (gct.b(fctVar) == null) {
                return;
            }
            activity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/apps/details?id=" + str)), null);
        }
    }

    public void v() {
        lvf lvfVar = (lvf) this.b;
        int i = lvfVar.s - 1;
        lvfVar.s = i;
        if (i > 0) {
            return;
        }
        int i2 = 0;
        for (jwf jwfVar : lvfVar.u) {
            jwfVar.v();
            i2 += jwfVar.J.a;
        }
        gbz[] gbzVarArr = new gbz[i2];
        int i3 = 0;
        for (jwf jwfVar2 : lvfVar.u) {
            jwfVar2.v();
            int i4 = jwfVar2.J.a;
            int i5 = 0;
            while (i5 < i4) {
                jwfVar2.v();
                gbzVarArr[i3] = jwfVar2.J.a(i5);
                i5++;
                i3++;
            }
        }
        lvfVar.t = new hbz(gbzVarArr);
        lvfVar.r.i(lvfVar);
    }

    public void w(qug qugVar) {
        ((Region) this.b).set(qugVar.a, qugVar.b, qugVar.c, qugVar.d);
    }

    public LinkedHashMap x(LinkedHashMap linkedHashMap) {
        long jA = ((duy) ((g4y) this.b)).a();
        vu9 vu9Var = wu9.c;
        long jG0 = bb20.G0(7, cv9.DAYS);
        int i = xty.b;
        long jM = wu9.m(jA, jG0);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (((ovy) entry.getValue()).b > wu9.f(jM)) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap2;
    }

    @Override // defpackage.vfy
    public void y(eaz eazVar, ruw ruwVar, hvw hvwVar) {
        eazVar.getClass();
        ruwVar.getClass();
        i7a i7aVar = (i7a) this.b;
        String strA = ruwVar.a();
        String strA2 = ruwVar.a();
        int eazVar2 = eazVar.getInstance();
        yup yupVar = new yup(eazVar, strA, sdx.K(ModuleDescriptor.MODULE_VERSION, eazVar2 == 0 ? rr4.l("at:", strA2) : coi.g("at:", eazVar2, "-", strA2)));
        String strA3 = ruwVar.a();
        int eazVar3 = eazVar.getInstance();
        i7aVar.r(yupVar, sdx.K(ModuleDescriptor.MODULE_VERSION, eazVar3 == 0 ? rr4.l("at:", strA3) : coi.g("at:", eazVar3, "-", strA3)));
    }

    public /* synthetic */ kvf(Object obj) {
        this.b = obj;
    }

    public kvf(g4y g4yVar) {
        g4yVar.getClass();
        this.b = g4yVar;
    }

    public kvf(final zkg zkgVar, xs5 xs5Var, final itp itpVar, final y6a y6aVar, cal calVar) {
        zkgVar.getClass();
        xs5Var.getClass();
        itpVar.getClass();
        y6aVar.getClass();
        calVar.getClass();
        this.b = myh.b(new y2e((Object) xs5Var, (Object) itpVar, (byte) 19));
        myh.b(new n9e(y6aVar, this, calVar, itpVar, zkgVar, (byte) 3));
        final byte b = 0;
        myh.b(new Function0() { // from class: uxg
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b2 = b;
                zkg zkgVar2 = zkgVar;
                itp itpVar2 = itpVar;
                kvf kvfVar = this;
                y6a y6aVar2 = y6aVar;
                switch (b2) {
                    case 0:
                        return new UnityInternalInterfaceImpl(y6aVar2, (a7a) ((v2y) kvfVar.b).getValue(), ((ktp) itpVar2).b, ((blg) zkgVar2).a);
                    default:
                        return new FlutterInternalInterfaceImpl(y6aVar2, (a7a) ((v2y) kvfVar.b).getValue(), ((ktp) itpVar2).b, ((blg) zkgVar2).a);
                }
            }
        });
        final byte b2 = 1;
        myh.b(new Function0() { // from class: uxg
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b2;
                zkg zkgVar2 = zkgVar;
                itp itpVar2 = itpVar;
                kvf kvfVar = this;
                y6a y6aVar2 = y6aVar;
                switch (b3) {
                    case 0:
                        return new UnityInternalInterfaceImpl(y6aVar2, (a7a) ((v2y) kvfVar.b).getValue(), ((ktp) itpVar2).b, ((blg) zkgVar2).a);
                    default:
                        return new FlutterInternalInterfaceImpl(y6aVar2, (a7a) ((v2y) kvfVar.b).getValue(), ((ktp) itpVar2).b, ((blg) zkgVar2).a);
                }
            }
        });
    }

    public kvf(lsx lsxVar) {
        lsxVar.getClass();
        this.b = lsxVar;
    }
}
