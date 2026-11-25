package defpackage;

import com.qazaqtour.qazaqtour.ui.guides.GuideActivity;
import com.qazaqtour.qazaqtour.ui.guides.GuidesLandingPageActivity;
import com.qazaqtour.infra.ui.exoplayer.FullScreenVideoActivity;
import io.embrace.android.embracesdk.internal.config.instrumented.schema.InstrumentedConfig;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class q2e extends v4e implements Function0 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q2e(w4x w4xVar, byte b) {
        super(0, w4xVar, w4x.class, "getAppVersionStartupCounter", "getAppVersionStartupCounter()Ljava/lang/Integer;", 0);
        this.b = b;
        switch (b) {
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                super(0, w4xVar, w4x.class, "getSdkStartupDuration", "getSdkStartupDuration()Ljava/lang/Long;", 0);
                break;
            default:
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:90:0x01b2  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v8 */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object value;
        h4k h4kVarF6;
        List list;
        cef cefVar;
        y1x y1xVar;
        String str;
        boolean z = true;
        byte b = 3;
        ?? r5 = 0;
        switch (this.b) {
            case 0:
                d0e d0eVar = ((r2e) this.receiver).c;
                d0eVar.getClass();
                cl20 cl20Var = d0eVar.d;
                ((n2e) d0eVar.c).getClass();
                cl20Var.b(o2e.b);
                return Unit.a;
            case 1:
                d0e d0eVar2 = ((r2e) this.receiver).c;
                d0eVar2.getClass();
                cl20 cl20Var2 = d0eVar2.d;
                ((n2e) d0eVar2.c).getClass();
                cl20Var2.b(o2e.c);
                return Unit.a;
            case 2:
                ((FullScreenVideoActivity) this.receiver).finish();
                return Unit.a;
            case 3:
                b9e b9eVar = (b9e) this.receiver;
                String str2 = (String) b9eVar.g.getValue();
                if (str2 != null) {
                    b9eVar.d.a((String) b9eVar.f.getValue(), str2, r6q.TrailDetails);
                }
                e6x e6xVar = b9eVar.j;
                Boolean bool = Boolean.TRUE;
                e6xVar.getClass();
                e6xVar.m(null, bool);
                ln1.f0(a930.G(b9eVar), null, null, new ea(b9eVar, r5, (byte) 8), 3);
                return Unit.a;
            case 4:
                b9e b9eVar2 = (b9e) this.receiver;
                String str3 = (String) b9eVar2.h.getValue();
                if (str3 != null) {
                    b9eVar2.e.a(new hce(str3), a930.G(b9eVar2));
                }
                return Unit.a;
            case 5:
                ((s9e) this.receiver).z1();
                return Unit.a;
            case 6:
                ((m1i) this.receiver).c.e();
                return Unit.a;
            case 7:
                g4k g4kVar = (g4k) ((a2k) this.receiver);
                b6x b6xVar = g4kVar.c;
                b6xVar.getClass();
                e6x e6xVar2 = b6xVar.c;
                do {
                    value = e6xVar2.getValue();
                    ((h4k) b6xVar.U4()).getClass();
                    j4k j4kVar = g4kVar.e;
                    h4kVarF6 = g4kVar.U4();
                    j4kVar.getClass();
                } while (!e6xVar2.k(value, j4k.d(h4kVarF6, false)));
                return Unit.a;
            case 8:
                g4k g4kVar2 = (g4k) ((a2k) this.receiver);
                g4kVar2.getClass();
                ln1.f0(a930.G(g4kVar2), null, null, new s3k(g4kVar2, r5, (byte) 7), 3);
                return Unit.a;
            case 9:
                GuideActivity guideActivity = (GuideActivity) this.receiver;
                int i = GuideActivity.C;
                guideActivity.finish();
                return Unit.a;
            case 10:
                idf idfVar = (idf) ((v8f) this.receiver);
                gaf gafVar = ((jdf) idfVar.c.d.b.getValue()).b;
                Continuation continuation = null;
                faf fafVar = gafVar instanceof faf ? (faf) gafVar : null;
                if (fafVar != null) {
                    r9f r9fVar = fafVar.b;
                    idfVar.j.c(new zaf(idfVar.C6(), xaf.a));
                    ln1.f0(a930.G(idfVar), null, null, new z1c((Object) idfVar, continuation, (Object) idfVar, (Object) r9fVar, (byte) 16), 3);
                }
                return Unit.a;
            case 11:
                idf idfVar2 = (idf) ((v8f) this.receiver);
                idfVar2.getClass();
                ln1.f0(a930.G(idfVar2), null, null, new c2f((Object) idfVar2, (Continuation) r5, (Object) idfVar2, (byte) 4), 3);
                return Unit.a;
            case 12:
                idf idfVar3 = (idf) ((v8f) this.receiver);
                idfVar3.j.c(new zaf(idfVar3.C6(), maf.a));
                ln1.f0(a930.G(idfVar3), null, null, new edf(idfVar3, r5, (byte) 2), 3);
                return Unit.a;
            case 13:
                ((idf) ((v8f) this.receiver)).G6();
                return Unit.a;
            case 14:
                ((idf) ((v8f) this.receiver)).G6();
                return Unit.a;
            case 15:
                ((GuidesLandingPageActivity) this.receiver).finish();
                return Unit.a;
            case 16:
                nff nffVar = (nff) this.receiver;
                nffVar.getClass();
                ln1.f0(a930.G(nffVar), null, null, new h2f(nffVar, r5, b), 3);
                return Unit.a;
            case 17:
                nff nffVar2 = (nff) this.receiver;
                def defVar = (def) nffVar2.i.c;
                if (defVar != null && (list = defVar.b) != null) {
                    for (Object obj : list) {
                        if (((cef) obj).c) {
                            r5 = obj;
                            cefVar = (cef) r5;
                            if (cefVar != null) {
                                nffVar2.H6(cefVar.b.a);
                            }
                        }
                    }
                    cefVar = (cef) r5;
                    if (cefVar != null) {
                        nffVar2.H6(cefVar.b.a);
                    }
                }
                return Unit.a;
            case 18:
                nff nffVar3 = (nff) this.receiver;
                nffVar3.f.a.b(new wyv(null, null, null, null, null, null, null, null, null, null, null, null, null, null, ys0.GuideIndex, 196607));
                dl20 dl20Var = nffVar3.c;
                dl20Var.getClass();
                eff effVar = eff.a;
                qxa qxaVar = dl20Var.c;
                if (qxaVar != null) {
                    ((p8b) qxaVar).b(effVar);
                }
                ln1.f0(a930.G(dl20Var), null, null, new qs00((Object) dl20Var, (Object) effVar, (Continuation) r5, (byte) 29), 3);
                return Unit.a;
            case 19:
                nff nffVar4 = (nff) this.receiver;
                cef cefVarG6 = nffVar4.G6(nffVar4.B6());
                qdf qdfVar = nffVar4.f;
                String str4 = cefVarG6 != null ? cefVarG6.a : null;
                Integer numValueOf = cefVarG6 != null ? Integer.valueOf(cefVarG6.e) : null;
                Integer numValueOf2 = cefVarG6 != null ? Integer.valueOf(cefVarG6.d) : null;
                qdfVar.getClass();
                if (str4 != null && numValueOf != null && numValueOf2 != null) {
                    qdfVar.a.b(new baf(str4, numValueOf.intValue(), numValueOf2.intValue()));
                }
                return Unit.a;
            case 20:
                ((m1i) this.receiver).f();
                return Unit.a;
            case 21:
                ((m1i) this.receiver).f();
                return Unit.a;
            case 22:
                ((m1i) this.receiver).f();
                return Unit.a;
            case 23:
                ((m1i) this.receiver).f();
                return Unit.a;
            case 24:
                ((usf) this.receiver).C6();
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                usf usfVar = (usf) this.receiver;
                Object value2 = usfVar.g.getValue();
                ysf ysfVar = value2 instanceof ysf ? (ysf) value2 : null;
                if (ysfVar != null && usfVar.i.c && (((y1xVar = usfVar.j) == null || !y1xVar.isActive()) && (str = usfVar.i.b) != null)) {
                    ws10 ws10Var = usfVar.d.a.k;
                    ws10Var.getClass();
                    usfVar.j = ln1.f0(a930.G(usfVar), null, null, new b85(usfVar, ysfVar, new w30(ws10Var.p()).a, str, null, (byte) 1), 3);
                }
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                InstrumentedConfig instrumentedConfig = ((nwm) ((lwm) this.receiver)).a;
                return Boolean.valueOf(instrumentedConfig.getEnabledFeatures().isHucLiteInstrumentationEnabled() && !instrumentedConfig.getEnabledFeatures().isHttpUrlConnectionCaptureEnabled());
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                gco gcoVar = (gco) this.receiver;
                if (gcoVar.p.isEmpty() && gcoVar.q.isEmpty() && gcoVar.n.isEmpty() && gcoVar.o.isEmpty()) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return (Integer) ((w4x) this.receiver).b.getValue();
            default:
                return ((w4x) this.receiver).f;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q2e(gco gcoVar) {
        super(0, gcoVar, gco.class, "hasConfiguredOtlpExport", "hasConfiguredOtlpExport()Z", 0);
        this.b = (byte) 27;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q2e(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.b = b;
    }
}
