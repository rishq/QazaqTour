package defpackage;

import com.alltrails.alltrails.ui.navigator.a;
import java.util.Collection;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class tam extends v4e implements Function0 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tam(aum aumVar, byte b) {
        super(0, aumVar, aum.class, "onTrailInfoDontShowAgainClicked", "onTrailInfoDontShowAgainClicked()V", 0);
        this.b = b;
        switch (b) {
            case 6:
                super(0, aumVar, aum.class, "showActivitySelector", "showActivitySelector()V", 0);
                break;
            case 7:
                super(0, aumVar, aum.class, "hideActivitySelector", "hideActivitySelector()V", 0);
                break;
            default:
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object value;
        zsi zsiVar;
        byte b = this.b;
        rxl rxlVar = rxl.b;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        switch (b) {
            case 0:
                w07 w07Var = ((aum) this.receiver).B;
                e6x e6xVar = w07Var.c;
                Object value2 = e6xVar.getValue();
                pa00 pa00Var = value2 instanceof pa00 ? (pa00) value2 : null;
                if (pa00Var != null) {
                    xib xibVar = (xib) w07Var.f;
                    ta00 ta00Var = pa00Var.a;
                    long j = pa00Var.d;
                    ta00Var.getClass();
                    xibVar.a.b(new opm(xib.b(ta00Var), xib.c(ta00Var), Long.valueOf(j)));
                }
                na00 na00Var = ((o9w) w07Var.g).a;
                na00Var.b.setValue(na00Var, na00.c[1], Boolean.TRUE);
                e6xVar.m(null, oa00.a);
                break;
            case 1:
                ((uql) this.receiver).l.b(new ifm(Boolean.FALSE, null, 4));
                break;
            case 2:
                uql uqlVar = (uql) this.receiver;
                dhm dhmVar = (dhm) uqlVar.r.getValue();
                if (dhmVar != null) {
                    uqlVar.l.b(new kf3(Double.valueOf(dhmVar.f), Long.valueOf(dhmVar.a)));
                }
                break;
            case 3:
                ((s6m) ((t6m) this.receiver)).e.B6(cxl.b);
                break;
            case 4:
                ((a) ((a9m) this.receiver)).B6(rxlVar);
                break;
            case 5:
                ((a) ((a9m) this.receiver)).B6(rxlVar);
                break;
            case 6:
                ((aum) this.receiver).C6();
                break;
            case 7:
                e6x e6xVar2 = ((aum) this.receiver).l.r;
                do {
                    value = e6xVar2.getValue();
                } while (!e6xVar2.k(value, t2d.a((t2d) value, false, null, null, null, 254)));
                break;
            case 8:
                ((s6m) ((t6m) this.receiver)).e.B6(oxl.b);
                break;
            case 9:
                ((s6m) ((t6m) this.receiver)).e.B6(mxl.b);
                break;
            case 10:
                ((s6m) ((t6m) this.receiver)).e.B6(pxl.b);
                break;
            case 11:
                ((ofm) this.receiver).O();
                break;
            case 12:
                ((ofm) this.receiver).c();
                break;
            case 13:
                ((ofm) this.receiver).z();
                break;
            case 14:
                ((s6m) ((t6m) this.receiver)).e.B6(oyl.b);
                break;
            case 15:
                ((boq) this.receiver).F6();
                break;
            case 16:
                boq boqVar = (boq) this.receiver;
                boqVar.getClass();
                ln1.f0(a930.G(boqVar), null, null, new bio((Object) boqVar, (Continuation) (objArr == true ? 1 : 0), (byte) 10), 3);
                break;
            case 17:
                ((boq) this.receiver).H6();
                break;
            case 18:
                ((lmm) this.receiver).a.x();
                break;
            case 19:
                ((ugm) this.receiver).x();
                break;
            case 20:
                ((ugm) this.receiver).R();
                break;
            case 21:
                ((dsm) ((esm) this.receiver)).h.B6(izl.b);
                break;
            case 22:
                ((vam) this.receiver).f.R(u53.b);
                break;
            case 23:
                ((vam) this.receiver).c.r.l(null);
                break;
            case 24:
                ((vam) this.receiver).d.P6(vlo.a);
                break;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ((vam) this.receiver).e.u.l(null);
                break;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ((vam) this.receiver).f.R(ecy.b);
                break;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                e6x e6xVar3 = ((gyi) this.receiver).n;
                gti gtiVar = (gti) e6xVar3.getValue();
                e6xVar3.l(gtiVar != null ? new gti(null, gtiVar.b) : null);
                break;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ((gyi) this.receiver).G6();
                break;
            default:
                gyi gyiVar = (gyi) this.receiver;
                gti gtiVar2 = (gti) gyiVar.n.getValue();
                if (gtiVar2 != null && (zsiVar = gtiVar2.b) != null) {
                    dti dtiVar = gyiVar.d;
                    dtiVar.getClass();
                    Collection collection = dtiVar.h;
                    if (collection == null) {
                        collection = y9a.b;
                    }
                    dtiVar.h = CollectionsKt.s0(collection, zsiVar.b);
                    y1x y1xVar = dtiVar.g;
                    if (y1xVar != null) {
                        y1xVar.a(null);
                    }
                    dtiVar.g = ln1.f0(dtiVar.d, null, null, new h2f(dtiVar, objArr2 == true ? 1 : 0, (byte) 22), 3);
                    gyiVar.G6();
                }
                break;
        }
        return Unit.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tam(uql uqlVar, byte b) {
        super(0, uqlVar, uql.class, "logPromptToRecord", "logPromptToRecord()V", 0);
        this.b = b;
        switch (b) {
            case 2:
                super(0, uqlVar, uql.class, "logMtacView", "logMtacView()V", 0);
                break;
            default:
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tam(s6m s6mVar) {
        super(0, s6mVar, t6m.class, "handleDismissPrivacyLevelSheet", "handleDismissPrivacyLevelSheet()V", 0);
        this.b = (byte) 3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tam(a9m a9mVar, byte b) {
        super(0, a9mVar, a9m.class, "onDismissAlertDialog", "onDismissAlertDialog()V", 0);
        this.b = b;
        switch (b) {
            case 5:
                super(0, a9mVar, a9m.class, "onDismissAlertDialog", "onDismissAlertDialog()V", 0);
                break;
            default:
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tam(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.b = b;
    }
}
