package defpackage;

import com.alltrails.invalid.localmunity.service.privacy.PrivacyPreferenceType;
import com.alltrails.invalid.localmunity.service.privacy.a;
import com.alltrails.alltrails.ui.homepage.c;
import com.alltrails.explore.header.ui.ExploreHeaderViewState;
import io.ktor.http.CodecsKt;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class le2 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;

    public /* synthetic */ le2(Object obj, boolean z, byte b) {
        this.b = b;
        this.d = obj;
        this.c = z;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Object value;
        byte b = this.b;
        int i = 3;
        byte b2 = 0;
        byte b3 = 1;
        boolean z = this.c;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                bt10 bt10Var = (bt10) obj;
                bt10Var.getClass();
                ((g0r) ((m930) obj2).b).c = Boolean.valueOf(z);
                bt10Var.k();
                ((ct10) bt10Var.c).Y0(z);
                return bt10Var;
            case 1:
                return CodecsKt.encodeURLParameter$lambda$8$lambda$7((StringBuilder) obj2, z, ((Byte) obj).byteValue());
            case 2:
                fy5 fy5Var = (fy5) obj2;
                b6x b6xVar = fy5Var.d;
                hy5 hy5Var = fy5Var.e;
                if (z) {
                    gy5 gy5Var = (gy5) b6xVar.d.b.getValue();
                    hy5Var.getClass();
                    gy5Var.getClass();
                    return gy5.c(gy5Var, 0, null, fb20.e, null, 11);
                }
                gy5 gy5Var2 = (gy5) b6xVar.d.b.getValue();
                hy5Var.getClass();
                gy5Var2.getClass();
                return gy5.c(gy5Var2, 0, null, gsv.g, null, 11);
            case 3:
                ekb ekbVar = (ekb) obj2;
                laz lazVar = (laz) obj;
                lazVar.getClass();
                y1x y1xVar = ekbVar.t;
                if (y1xVar != null) {
                    y1xVar.a(null);
                }
                b6x b6xVar2 = ekbVar.c;
                b6xVar2.getClass();
                e6x e6xVar = b6xVar2.c;
                do {
                    value = e6xVar.getValue();
                    ((ikb) b6xVar2.U4()).getClass();
                    ekbVar.d.getClass();
                } while (!e6xVar.k(value, gkb.b));
                ekbVar.t = ln1.f0(a930.G(ekbVar), null, null, new ka4(ekbVar, lazVar, z, (Continuation) null), 3);
                return Unit.a;
            case 4:
                c cVar = (c) obj2;
                ga6 ga6Var = cVar.f;
                ExploreHeaderViewState exploreHeaderViewStateC6 = cVar.U4();
                ga6Var.getClass();
                exploreHeaderViewStateC6.getClass();
                return ExploreHeaderViewState.c(exploreHeaderViewStateC6, null, false, 0, false, false, 0.0f, this.c, null, 191);
            case 5:
                bgn bgnVar = (bgn) obj2;
                Boolean bool = (Boolean) obj;
                bool.getClass();
                if (!bool.booleanValue() || z) {
                    return new tew(new rew(new agn(bgnVar, b2), b3), new moi(new xfn(bgnVar, b3), (byte) 27), b2);
                }
                List list = bgnVar.e;
                if (list != null) {
                    return ddw.f(list);
                }
                Intrinsics.l("managerTileStores");
                throw null;
            case 6:
                ((j39) obj).getClass();
                return new mug(z ? ((long) gmk.b(((fqw) obj2).g())) << 32 : 0L);
            case 7:
                wj5 wj5Var = (wj5) obj2;
                wj5Var.x(z);
                return new vx2((y8i) obj, wj5Var, b3);
            case 8:
                k8r k8rVar = (k8r) obj2;
                io6 io6Var = k8rVar.j;
                a aVar = (a) obj;
                if (aVar instanceof a.d) {
                    y.e("PrivacyPreferenceWorker", "getMapOrRecordingLevelFromType: level was 'UNKNOWN'. Using defaults fallback sequence...");
                    if (z) {
                        y.e("PrivacyPreferenceWorker", "getMapOrRecordingLevelFromType: isRecording (true) - falling back to default for recordings");
                        return oo3.S(io6Var, new f8r(k8rVar, PrivacyPreferenceType.RecordingsDefault.INSTANCE, (Continuation) null));
                    }
                    y.e("PrivacyPreferenceWorker", "getMapOrRecordingLevelFromType: isRecording (false) - falling back to default for maps");
                    return oo3.S(io6Var, new f8r(k8rVar, PrivacyPreferenceType.MapsDefault.INSTANCE, (Continuation) null));
                }
                aVar.getClass();
                y.e("PrivacyPreferenceWorker", "getMapOrRecordingLevelFromType: returning privacy level (" + l7r.a(aVar) + ")");
                return ddw.f(aVar);
            case 9:
                c1t c1tVar = (c1t) obj2;
                cv5 cv5Var = c1tVar.f;
                if (!z) {
                    d1t d1tVarB6 = c1tVar.U4();
                    cv5Var.getClass();
                    return cv5.h(d1tVarB6, false);
                }
                d1t d1tVarB7 = c1tVar.U4();
                cv5Var.getClass();
                d1tVarB7.getClass();
                return d1t.c(d1tVarB7, y0t.Offline, false, false, 6);
            case 10:
                w5x w5xVar = (w5x) obj2;
                rdt rdtVar = (rdt) obj;
                rdtVar.getClass();
                float f = z ? 1.15f : 1.0f;
                rdtVar.C(((Number) w5xVar.getValue()).floatValue());
                rdtVar.s(f);
                rdtVar.v(f);
                return Unit.a;
            case 11:
                mnu mnuVar = (mnu) obj2;
                ((nnu) obj).getClass();
                onu onuVar = mnuVar.g;
                nnu nnuVarB6 = mnuVar.B6();
                onuVar.getClass();
                nnuVarB6.getClass();
                return nnu.c(nnuVarB6, umu.a(nnuVarB6.b, null, this.c, null, false, 59), null, null, null, 30);
            case 12:
                miv mivVar = (miv) obj;
                mivVar.getClass();
                int i2 = idw.a[((kl4) obj2).ordinal()];
                if (i2 != 1) {
                    if (i2 != 2) {
                        k530.a();
                        return null;
                    }
                    i = 1;
                }
                jiv.k(mivVar, i);
                jiv.l(mivVar, z);
                return Unit.a;
            case 13:
                axu axuVar = (axu) obj2;
                vb2 vb2Var = (vb2) obj;
                vb2Var.getClass();
                if (z) {
                    vb2Var.s("emb.private", "true");
                }
                axuVar.a.getClass();
                vb2Var.s("emb.type", axuVar.a.a);
                for (Map.Entry entry : axuVar.a().entrySet()) {
                    vb2Var.s((String) entry.getKey(), (String) entry.getValue());
                }
                return Unit.a;
            default:
                iu00 iu00Var = (iu00) obj2;
                ((cih) obj).getClass();
                if (z) {
                    iu00Var.k0();
                }
                return Unit.a;
        }
    }

    public /* synthetic */ le2(boolean z, Object obj, byte b) {
        this.b = b;
        this.c = z;
        this.d = obj;
    }
}
