package defpackage;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class s2n implements Function1 {
    public final /* synthetic */ byte b;

    public /* synthetic */ s2n(byte b) {
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.b) {
            case 0:
                mfy mfyVar = (mfy) obj;
                mfyVar.getClass();
                mfyVar.c();
                mfyVar.d();
                mfyVar.f();
                mfyVar.a();
                mfyVar.e();
                return mfyVar;
            case 1:
                ((Long) obj).getClass();
                return Unit.a;
            case 2:
                ((Throwable) obj).getClass();
                return null;
            case 3:
                ((ya30) obj).getClass();
                return Boolean.TRUE;
            case 4:
                List list = (List) obj;
                list.getClass();
                return qgn.t(list);
            case 5:
                ((miv) obj).getClass();
                return Unit.a;
            case 6:
                return Integer.valueOf(((Integer) obj).intValue() / 2);
            case 7:
                return Integer.valueOf(((Integer) obj).intValue() / 2);
            case 8:
                ((miv) obj).getClass();
                return Unit.a;
            case 9:
                ((miv) obj).getClass();
                return Unit.a;
            case 10:
                miv mivVar = (miv) obj;
                mivVar.getClass();
                jiv.k(mivVar, 0);
                return Unit.a;
            case 11:
                ((miv) obj).getClass();
                return Unit.a;
            case 12:
                ((Boolean) obj).getClass();
                return Unit.a;
            case 13:
                return Unit.a;
            case 14:
                return Unit.a;
            case 15:
                ((Long) obj).getClass();
                return Unit.a;
            case 16:
                ((String) obj).getClass();
                return Unit.a;
            case 17:
                return Unit.a;
            case 18:
                ((Boolean) obj).getClass();
                return Unit.a;
            case 19:
                ((String) obj).getClass();
                return Unit.a;
            case 20:
                ((miv) obj).getClass();
                return Unit.a;
            case 21:
                ((twh) obj).getClass();
                return new d5f(pjf.m(2));
            case 22:
                ((miv) obj).getClass();
                return Unit.a;
            case 23:
                ((miv) obj).getClass();
                return Unit.a;
            case 24:
                ((miv) obj).getClass();
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                miv mivVar2 = (miv) obj;
                mivVar2.getClass();
                jiv.p(mivVar2, 1.0f);
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                miv mivVar3 = (miv) obj;
                mivVar3.getClass();
                dgh[] dghVarArr = jiv.a;
                liv livVar = hiv.h;
                Unit unit = Unit.a;
                mivVar3.d(livVar, unit);
                jiv.p(mivVar3, 0.0f);
                return unit;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                miv mivVar4 = (miv) obj;
                mivVar4.getClass();
                jiv.p(mivVar4, 2.0f);
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ((qc1) obj).getClass();
                return ipa.b;
            default:
                ((qc1) obj).getClass();
                return w1b.b;
        }
    }
}
