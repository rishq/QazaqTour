package defpackage;

import android.opengl.EGLContext;
import android.os.Debug;
import com.google.android.filament.Engine;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class gru implements Function1 {
    public final /* synthetic */ byte b;

    public /* synthetic */ gru(byte b) {
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        f9a f9aVar = null;
        f9aVar = null;
        switch (this.b) {
            case 0:
                tsu tsuVar = (tsu) obj;
                tsuVar.getClass();
                return tsu.c(tsuVar, null, null, null, null, false, wqu.a, 31);
            case 1:
                return usu.f((tsu) obj, vqu.a);
            case 2:
                obj.getClass();
                List list = (List) obj;
                Object obj2 = list.get(0);
                Boolean bool = obj2 != null ? (Boolean) obj2 : null;
                bool.getClass();
                boolean zBooleanValue = bool.booleanValue();
                Object obj3 = list.get(1);
                fzq fzqVar = ml6.f;
                if (!Intrinsics.f(obj3, Boolean.FALSE) && obj3 != null) {
                    f9aVar = (f9a) ((Function1) fzqVar.d).invoke(obj3);
                }
                f9aVar.getClass();
                return new kfq(f9aVar.a, zBooleanValue);
            case 3:
                obj.getClass();
                return new f9a(((Integer) obj).intValue());
            case 4:
                obj.getClass();
                return new r9i(((Integer) obj).intValue());
            case 5:
                obj.getClass();
                List list2 = (List) obj;
                Object obj4 = list2.get(0);
                mny mnyVar = (Intrinsics.f(obj4, Boolean.FALSE) || obj4 == null) ? null : (mny) ((Function1) ml6.i.d).invoke(obj4);
                mnyVar.getClass();
                int i = mnyVar.a;
                Object obj5 = list2.get(1);
                Boolean bool2 = obj5 != null ? (Boolean) obj5 : null;
                bool2.getClass();
                return new nny(i, bool2.booleanValue());
            case 6:
                obj.getClass();
                return new mny(((Integer) obj).intValue());
            case 7:
                ((List) obj).getClass();
                return Unit.a;
            case 8:
                ((ivu) obj).getClass();
                return Unit.a;
            case 9:
                ivu ivuVar = (ivu) obj;
                ivuVar.getClass();
                ivuVar.b();
                return Unit.a;
            case 10:
                ((g9i) obj).getClass();
                return Unit.a;
            case 11:
                EGLContext eGLContext = (EGLContext) obj;
                eGLContext.getClass();
                vbd vbdVar = ivu.K;
                Engine engineCreate = Engine.create(eGLContext);
                engineCreate.getClass();
                return engineCreate;
            case 12:
                Map map = (Map) obj;
                if (map != null) {
                    return map.keySet();
                }
                return null;
            case 13:
                String str = (String) obj;
                str.getClass();
                return Debug.getRuntimeStat(str);
            case 14:
                miv mivVar = (miv) obj;
                mivVar.getClass();
                jiv.p(mivVar, 0.0f);
                return Unit.a;
            case 15:
                miv mivVar2 = (miv) obj;
                mivVar2.getClass();
                jiv.p(mivVar2, 1.0f);
                return Unit.a;
            case 16:
                miv mivVar3 = (miv) obj;
                mivVar3.getClass();
                jiv.p(mivVar3, 2.0f);
                return Unit.a;
            case 17:
                miv mivVar4 = (miv) obj;
                mivVar4.getClass();
                jiv.o(mivVar4);
                return Unit.a;
            case 18:
                miv mivVar5 = (miv) obj;
                mivVar5.getClass();
                dgh[] dghVarArr = jiv.a;
                liv livVar = hiv.h;
                Unit unit = Unit.a;
                mivVar5.d(livVar, unit);
                return unit;
            case 19:
                ((miv) obj).getClass();
                return Unit.a;
            case 20:
                ((miv) obj).getClass();
                return Unit.a;
            case 21:
                ((Integer) obj).getClass();
                return gi6.GridRow;
            case 22:
                ((Long) obj).getClass();
                return Unit.a;
            case 23:
                dgh[] dghVarArr2 = jiv.a;
                liv livVar2 = hiv.e;
                Unit unit2 = Unit.a;
                ((miv) obj).d(livVar2, unit2);
                return unit2;
            case 24:
                return new ugv(((Long) obj).longValue());
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                shv shvVar = (shv) obj;
                shvVar.getClass();
                return shvVar.b;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                shv shvVar2 = (shv) obj;
                shvVar2.getClass();
                return shvVar2.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                y.a("loadDebug", "trigger activated");
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                y.a("loadDebug", "refresh signal received");
                return Unit.a;
            default:
                y.a("loadDebug", "sync status signal received");
                return Unit.a;
        }
    }

    public /* synthetic */ gru(jru jruVar, byte b) {
        this.b = b;
    }
}
