package defpackage;

import com.mapbox.bindgen.Value;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class agy implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ String c;

    public /* synthetic */ agy(String str, byte b) {
        this.b = b;
        this.c = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        String str = this.c;
        switch (b) {
            case 0:
                wxr wxrVar = (wxr) obj;
                wxrVar.getClass();
                ((nqw) wxrVar.n).setValue(new cdx(str));
                ((nqw) wxrVar.r).setValue(new ujj(256L));
                ((nqw) wxrVar.p).setValue(new ujj(0L));
                ((nqw) wxrVar.q).setValue(new ujj(11L));
                ((nqw) wxrVar.v).setValue(new ujj(0L));
                return Unit.a;
            case 1:
                oxr oxrVar = (oxr) obj;
                oxrVar.getClass();
                List listC = a.c(str);
                listC.getClass();
                j0f j0fVar = new j0f(listC);
                Unit unit = Unit.a;
                Iterator it = new tu9(j0fVar.a).entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    String str2 = (String) entry.getKey();
                    oxrVar.b.put(str2, new skr(str2, (Value) entry.getValue()));
                }
                oxrVar.e();
                oxrVar.c();
                oxrVar.b(11L);
                oxrVar.d();
                return Unit.a;
            case 2:
                miv mivVar = (miv) obj;
                mivVar.getClass();
                if (str != null) {
                    dgh[] dghVarArr = jiv.a;
                    mivVar.d(hiv.M, str);
                }
                return Unit.a;
            case 3:
                miv mivVar2 = (miv) obj;
                mivVar2.getClass();
                dgh[] dghVarArr2 = jiv.a;
                mivVar2.d(hiv.M, str);
                return Unit.a;
            case 4:
                miv mivVar3 = (miv) obj;
                mivVar3.getClass();
                jiv.g(mivVar3, str);
                return Unit.a;
            case 5:
                Throwable th = (Throwable) obj;
                th.getClass();
                y.b("TrackRecorderClient", "updateTurnByTurn send failed for node " + str, th);
                return Unit.a;
            case 6:
                miv mivVar4 = (miv) obj;
                mivVar4.getClass();
                jiv.g(mivVar4, "Trail Card for " + str);
                jiv.o(mivVar4);
                jiv.p(mivVar4, 0.0f);
                return Unit.a;
            case 7:
                miv mivVar5 = (miv) obj;
                mivVar5.getClass();
                jiv.g(mivVar5, "Trail Card for " + str);
                jiv.o(mivVar5);
                jiv.p(mivVar5, 0.0f);
                return Unit.a;
            case 8:
                miv mivVar6 = (miv) obj;
                mivVar6.getClass();
                jiv.c(mivVar6, str, new b97((byte) 0));
                return Unit.a;
            case 9:
                miv mivVar7 = (miv) obj;
                mivVar7.getClass();
                jiv.c(mivVar7, str, new b97((byte) 0));
                return Unit.a;
            case 10:
                miv mivVar8 = (miv) obj;
                mivVar8.getClass();
                jiv.c(mivVar8, str, new b97((byte) 0));
                return Unit.a;
            case 11:
                miv mivVar9 = (miv) obj;
                mivVar9.getClass();
                jiv.c(mivVar9, str, new b97((byte) 0));
                return Unit.a;
            case 12:
                miv mivVar10 = (miv) obj;
                mivVar10.getClass();
                jiv.g(mivVar10, str);
                return Unit.a;
            case 13:
                qk00 qk00Var = (qk00) obj;
                qk00Var.getClass();
                tfg tfgVar = qk00Var.c;
                ArrayList arrayList = new ArrayList(jz4.q(10, tfgVar));
                for (yj00 yj00Var : tfgVar.b) {
                    t3w t3wVar = yj00Var.a;
                    if (t3wVar instanceof q3w) {
                        q3w q3wVar = (q3w) t3wVar;
                        List list = q3wVar.a.b;
                        if (list.contains(str)) {
                            ArrayList arrayList2 = new ArrayList();
                            for (Object obj2 : list) {
                                if (!Intrinsics.f((String) obj2, str)) {
                                    arrayList2.add(obj2);
                                }
                            }
                            yj00Var = new yj00(new q3w(isg.c0(arrayList2), q3wVar.b), yj00Var.b, yj00Var.c, yj00Var.d);
                        }
                    }
                    arrayList.add(yj00Var);
                }
                return qk00.a(qk00Var, isg.c0(arrayList), null, false, null, null, 123);
            case 14:
                bih bihVar = (bih) obj;
                bihVar.getClass();
                bihVar.putString("io.embrace.unity.version", str);
                return Unit.a;
            case 15:
                bih bihVar2 = (bih) obj;
                bihVar2.getClass();
                bihVar2.putString("io.embrace.unity.build.id", str);
                return Unit.a;
            case 16:
                bih bihVar3 = (bih) obj;
                bihVar3.getClass();
                bihVar3.putString("io.embrace.unity.sdk.version", str);
                return Unit.a;
            case 17:
                y.b("UserWorker", "Unable to retrieve user by ".concat(str), (Throwable) obj);
                return Unit.a;
            case 18:
                miv mivVar11 = (miv) obj;
                jiv.g(mivVar11, str);
                jiv.k(mivVar11, 5);
                return Unit.a;
            default:
                miv mivVar12 = (miv) obj;
                mivVar12.getClass();
                jiv.g(mivVar12, str);
                return Unit.a;
        }
    }
}
