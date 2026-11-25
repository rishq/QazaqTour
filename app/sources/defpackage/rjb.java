package defpackage;

import com.qazaqtour.model.filter.Filter;
import com.mapbox.maps.interactions.FeatureState;
import io.ktor.http.LinkHeader;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class rjb implements Function1 {
    public final /* synthetic */ byte b;

    public /* synthetic */ rjb(byte b) {
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.b) {
            case 0:
                return Integer.valueOf(((Integer) obj).intValue() / 2);
            case 1:
                return Integer.valueOf(((Integer) obj).intValue() / 2);
            case 2:
                ((Integer) obj).getClass();
                return Unit.a;
            case 3:
                zi8 zi8Var = (zi8) obj;
                zi8Var.c(jg3.c(zi8Var, "screen"), new cj8("explore"));
                zi8Var.d(new cj8("explore"));
                zi8Var.d(gj8.a, new cj8("explore"));
                return Unit.a;
            case 4:
                mfy mfyVar = (mfy) obj;
                mfyVar.getClass();
                mfyVar.c();
                mfyVar.d();
                mfyVar.f();
                mfyVar.a();
                mfyVar.e();
                return mfyVar;
            case 5:
                m0i m0iVar = (m0i) obj;
                m0iVar.getClass();
                m0i.e(m0iVar, null, null, a930.b, 3);
                m0i.g(m0iVar, 2, null, a930.c, 6);
                return Unit.a;
            case 6:
                zfb zfbVar = (zfb) obj;
                zfbVar.getClass();
                return zfbVar.e;
            case 7:
                zfb zfbVar2 = (zfb) obj;
                zfbVar2.getClass();
                return zfbVar2.d;
            case 8:
                l6i l6iVar = (l6i) obj;
                l6iVar.getClass();
                return l6iVar.a;
            case 9:
                ((List) obj).getClass();
                return Unit.a;
            case 10:
                Pair pair = (Pair) obj;
                pair.getClass();
                return ((l6i) pair.b).a;
            case 11:
                zfb zfbVar3 = (zfb) obj;
                zfbVar3.getClass();
                return zfbVar3.e;
            case 12:
                zfb zfbVar4 = (zfb) obj;
                zfbVar4.getClass();
                return zfbVar4.d;
            case 13:
                rvb rvbVar = (rvb) obj;
                rvbVar.getClass();
                return rvb.a(rvbVar, false, false, false, false, true, 15);
            case 14:
                sbb sbbVar = (sbb) obj;
                sbbVar.getClass();
                return sbbVar.a;
            case 15:
                return ((Filter) obj).getDistanceAwayIsochrone();
            case 16:
                y.a("FacebookConnectionViewModel", "get facebook token complete");
                return Unit.a;
            case 17:
                return Double.valueOf(((zer) obj).a / 800.0d);
            case 18:
                bah bahVar = (bah) obj;
                bahVar.getClass();
                return Boolean.valueOf(Intrinsics.f(sx5.s(bahVar, LinkHeader.Parameters.Type), "fill"));
            case 19:
                bah bahVar2 = (bah) obj;
                bahVar2.getClass();
                Object obj2 = bahVar2.get("paint");
                bah bahVar3 = obj2 instanceof bah ? (bah) obj2 : null;
                k9h k9hVar = bahVar3 != null ? (k9h) bahVar3.get("fill-color") : null;
                w8h w8hVar = k9hVar instanceof w8h ? (w8h) k9hVar : null;
                if (w8hVar == null) {
                    return null;
                }
                if (Intrinsics.f(pw5.n(w8hVar), "interpolate")) {
                    ArrayList arrayListF = pw5.f(w8hVar);
                    if (arrayListF != null) {
                        return new t9c(arrayListF, null, null);
                    }
                    return null;
                }
                if (!Intrinsics.f(pw5.n(w8hVar), "case") || w8hVar.b.size() < 4) {
                    return null;
                }
                w8h w8hVarE = pw5.e(3, w8hVar);
                ArrayList arrayListF2 = w8hVarE != null ? pw5.f(w8hVarE) : null;
                if (arrayListF2 == null) {
                    return null;
                }
                w8h w8hVarE2 = pw5.e(2, w8hVar);
                ArrayList arrayListF3 = w8hVarE2 != null ? pw5.f(w8hVarE2) : null;
                k9h k9hVar2 = (k9h) CollectionsKt.W(1, w8hVar);
                return new t9c(arrayListF2, arrayListF3, k9hVar2 != null ? pw5.s(k9hVar2) : null);
            case 20:
                ((miv) obj).getClass();
                return Unit.a;
            case 21:
                miv mivVar = (miv) obj;
                mivVar.getClass();
                jiv.g(mivVar, "Subscription Tier Table");
                return Unit.a;
            case 22:
                ((miv) obj).getClass();
                return Unit.a;
            case 23:
                FeatureState.Builder builder = (FeatureState.Builder) obj;
                builder.getClass();
                builder.addBooleanState("highlighted", false);
                return Unit.a;
            case 24:
                FeatureState.Builder builder2 = (FeatureState.Builder) obj;
                builder2.getClass();
                builder2.addBooleanState("highlighted", false);
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                FeatureState.Builder builder3 = (FeatureState.Builder) obj;
                builder3.getClass();
                builder3.addBooleanState("highlighted", false);
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                FeatureState.Builder builder4 = (FeatureState.Builder) obj;
                builder4.getClass();
                builder4.addBooleanState("highlighted", true);
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ((miv) obj).getClass();
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                miv mivVar2 = (miv) obj;
                mivVar2.getClass();
                jiv.k(mivVar2, 0);
                return Unit.a;
            default:
                miv mivVar3 = (miv) obj;
                mivVar3.getClass();
                jiv.k(mivVar3, 0);
                return Unit.a;
        }
    }

    public /* synthetic */ rjb(sx5 sx5Var, byte b) {
        this.b = b;
    }
}
