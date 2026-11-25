package defpackage;

import androidx.fragment.app.q;
import com.alltrails.infra.plus.upsell.domain.UpsellTrigger;
import io.embrace.android.embracesdk.internal.api.delegate.UnityInternalInterfaceImpl;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class sxs implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ sxs(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        float f = 0.0f;
        int iA = -1;
        byte b2 = 10;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                gvl gvlVar = (gvl) obj4;
                ((nqw) gvlVar.c).setValue((ouu) obj3);
                ((nqw) gvlVar.b).setValue((List) obj2);
                ((nqw) gvlVar.d).setValue((List) obj);
                return Unit.a;
            case 1:
                Function2 function2 = (Function2) obj3;
                uhl uhlVar = (uhl) obj2;
                uhl uhlVar2 = (uhl) obj;
                if (!(((x5t) obj4) instanceof w5t)) {
                    function2.invoke((String) uhlVar.getValue(), (List) uhlVar2.getValue());
                }
                return Unit.a;
            case 2:
                ((nrt) obj4).F6(new zet(false));
                ((foj) obj3).a((drh) obj2, null);
                ((uhl) obj).setValue(null);
                return Unit.a;
            case 3:
                tfg tfgVar = (tfg) obj3;
                uhl uhlVar3 = (uhl) obj2;
                uhl uhlVar4 = (uhl) obj;
                List list = ((e1i) obj4).h().k;
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    Object obj5 = ((t0i) it.next()).k;
                    String str = obj5 instanceof String ? (String) obj5 : null;
                    if (str != null) {
                        arrayList.add(str);
                    }
                }
                Set setQ0 = CollectionsKt.Q0(arrayList);
                ArrayList arrayList2 = new ArrayList();
                for (Object obj6 : tfgVar.b) {
                    if (((Boolean) ((Function2) uhlVar3.getValue()).invoke(obj6, setQ0)).booleanValue()) {
                        arrayList2.add(obj6);
                    }
                }
                ArrayList arrayList3 = new ArrayList(jz4.q(10, arrayList2));
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    a9v a9vVar = (a9v) ((Function1) uhlVar4.getValue()).invoke(it2.next());
                    String str2 = a9vVar.a;
                    arrayList3.add(a9vVar);
                }
                return CollectionsKt.Q0(arrayList3);
            case 4:
                fr9 fr9Var = (fr9) obj4;
                lcv lcvVar = (lcv) obj3;
                mcv mcvVar = (mcv) obj2;
                w5x w5xVar = (w5x) obj;
                if (fr9Var.a() >= 0 && ((Number) w5xVar.getValue()).intValue() >= 0 && ((Number) w5xVar.getValue()).intValue() != fr9Var.a()) {
                    lcvVar.d.invoke(Long.valueOf(mcvVar.a), Integer.valueOf(((Number) w5xVar.getValue()).intValue()));
                }
                fr9Var.a.h(0.0f);
                fr9Var.b.h(-1);
                return Unit.a;
            case 5:
                fr9 fr9Var2 = (fr9) obj4;
                sqw sqwVar = (sqw) obj3;
                int iIntValue = ((Number) ((w5x) obj2).getValue()).intValue();
                int size = ((tfg) ((uhl) obj).getValue()).b.size();
                if (fr9Var2.a() >= 0 && iIntValue > 0 && size != 0) {
                    int iA2 = fr9Var2.a();
                    float fG = fr9Var2.a.g();
                    if (fG > 0.0f) {
                        int i = iA2 + 1;
                        while (i < size) {
                            int iIntValue2 = ((Number) sqwVar.getOrDefault(Integer.valueOf(i), 0)).intValue();
                            float f2 = iIntValue2;
                            float f3 = (f2 * 0.5f) + f;
                            if (iIntValue2 <= 0 || fG <= f3) {
                                iA = iA2;
                            } else {
                                f += f2;
                                int i2 = i;
                                i++;
                                iA2 = i2;
                            }
                        }
                        iA = iA2;
                    } else {
                        float f4 = -fG;
                        int i3 = iA2;
                        float f5 = 0.0f;
                        for (int i4 = iA2 - 1; -1 < i4; i4--) {
                            int iIntValue3 = ((Number) sqwVar.getOrDefault(Integer.valueOf(i4), 0)).intValue();
                            float f6 = iIntValue3;
                            float f7 = (f6 * 0.5f) + f5;
                            if (iIntValue3 <= 0 || f4 <= f7) {
                                iA = i3;
                            } else {
                                f5 += f6;
                                i3 = i4;
                            }
                        }
                        iA = i3;
                    }
                } else if (fr9Var2.a() >= 0) {
                    iA = fr9Var2.a();
                }
                return Integer.valueOf(iA);
            case 6:
                l8i l8iVar = (l8i) obj4;
                ln1.f0(vbh.B(l8iVar.getLifecycle()), null, null, new djq(obj3, obj2, obj, (Object) l8iVar, (Continuation) null, (byte) 17), 3);
                return Unit.a;
            case 7:
                yhz yhzVar = (yhz) obj2;
                ((Function1) obj4).invoke(new hlw(((ArrayList) obj3).indexOf(yhzVar), yhzVar.a));
                long j = yhzVar.a;
                q qVarRequireActivity = ((gdb) obj).a.requireActivity();
                qVarRequireActivity.getClass();
                gn.n(qVarRequireActivity, j);
                return Unit.a;
            case 8:
                hax haxVar = (hax) obj3;
                xxg xxgVar = (xxg) obj2;
                Function0 function0 = (Function0) obj;
                try {
                    File file = new File((File) ((Function0) obj4).invoke(), haxVar.getDir());
                    file.mkdirs();
                    return file;
                } catch (Throwable th) {
                    if (xxgVar != null) {
                        ((zxg) xxgVar).c(gxg.d, th);
                    }
                    File file2 = new File((File) function0.invoke(), haxVar.getDir());
                    file2.mkdirs();
                    return file2;
                }
            case 9:
                ((uhl) obj2).setValue(Boolean.FALSE);
                ((ozq) obj4).f((t1z) obj3, CollectionsKt.b0((List) ((uhl) obj).getValue(), ",", null, null, new fmy(b2), 30), kzq.Apply);
                return Unit.a;
            case 10:
                return (((clv) ((w5x) obj4).getValue()).a.a || ((wjv) ((w5x) obj3).getValue()).a.a || ((fqw) obj2).g() >= 0.95f || !((o500) ((w5x) obj).getValue()).n) ? x7g.b : y7g.b;
            case 11:
                return UnityInternalInterfaceImpl.setUnityMetaData$lambda$0((UnityInternalInterfaceImpl) obj4, (String) obj3, (String) obj2, (String) obj);
            case 12:
                ((uhl) obj2).setValue(new Pair((i1r) obj4, (UpsellTrigger) obj3));
                ((uhl) obj).setValue(Boolean.FALSE);
                return Unit.a;
            case 13:
                trw trwVar = (trw) obj4;
                kmd kmdVar = (kmd) obj3;
                nr20 nr20Var = (nr20) obj2;
                ur20 ur20Var = (ur20) obj;
                if (trwVar != null) {
                    ((ou8) trwVar).a();
                }
                kmd.a(kmdVar);
                nr20Var.X4(ur20Var.b.a);
                return Unit.a;
            default:
                ((Function1) obj4).invoke(qc30.a);
                ((je30) obj3).b.size();
                egj.a0((uwl) obj2, (yc30) obj, new xc30(null));
                return Unit.a;
        }
    }
}
