package defpackage;

import com.qazaqtour.qazaqtour.R;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e3b implements y3e {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ e3b(vmd vmdVar, iu00 iu00Var, pu00 pu00Var, String str, boolean z) {
        this.d = str;
        this.e = pu00Var;
        this.f = iu00Var;
        this.g = vmdVar;
        this.c = z;
    }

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
    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        String strC;
        byte b = this.b;
        pk5 pk5Var = qk5.a;
        boolean z = false;
        boolean z2 = this.c;
        Object obj4 = this.g;
        Object obj5 = this.f;
        Object obj6 = this.e;
        Object obj7 = this.d;
        switch (b) {
            case 0:
                els elsVar = (els) obj5;
                Function2 function2 = (Function2) obj4;
                cpy cpyVar = (cpy) obj;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                Function1 function1 = (Function1) obj3;
                cpyVar.getClass();
                function1.getClass();
                return new gh5(true, -830695585, new b3b(cpyVar, this.c, (ufx) obj7, (yiy) obj6, elsVar, zBooleanValue, function1, function2));
            case 1:
                cqn cqnVar = (cqn) obj7;
                Function0 function0 = (Function0) obj6;
                Function0 function3 = (Function0) obj5;
                vmd vmdVar = (vmd) obj4;
                rk5 rk5Var = (rk5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((od1) obj).getClass();
                wce wceVar = (wce) rk5Var;
                if (!wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                    wceVar.w0();
                } else if (cqnVar == null) {
                    wceVar.F0(-414700470);
                    wceVar.w(false);
                } else {
                    wceVar.F0(-414700469);
                    Boolean boolValueOf = Boolean.valueOf(z2);
                    boolean zI = wceVar.i(z2);
                    Object objO0 = wceVar.o0();
                    Object obj8 = objO0;
                    if (zI || objO0 == pk5Var) {
                        a10 a10Var = new a10(z2, (Object) vmdVar, (Continuation) (z ? 1 : 0), (byte) 12);
                        wceVar.R0(a10Var);
                        obj8 = a10Var;
                    }
                    isg.k(wceVar, boolValueOf, (Function2) obj8);
                    String strC2 = cqnVar.b().b.c(wceVar, 0);
                    o7v o7vVarD = cqnVar.d();
                    cpy cpyVar2 = o7vVarD != null ? o7vVarD.b : null;
                    if (cpyVar2 == null) {
                        wceVar.F0(715558068);
                        wceVar.w(false);
                        strC = null;
                    } else {
                        wceVar.F0(-1362390803);
                        strC = cpyVar2.c(wceVar, 0);
                        wceVar.w(false);
                    }
                    if (strC == null) {
                        strC = "";
                    }
                    String str = strC;
                    o7l o7lVarX = o41.x(p45.H(l7l.b, vmdVar), null, 3);
                    boolean zH = wceVar.h(strC2) | wceVar.h(function0) | wceVar.h(str) | wceVar.h(function3);
                    Object objO1 = wceVar.o0();
                    if (zH || objO1 == pk5Var) {
                        gqc gqcVar = new gqc(strC2, str, function0, function3, (byte) 1);
                        wceVar.R0(gqcVar);
                        objO1 = gqcVar;
                    }
                    mbj.k(cqnVar, function0, function3, yhv.c(o7lVarX, true, (Function1) objO1), wceVar, 0);
                    wceVar.w(false);
                }
                return Unit.a;
            default:
                String str2 = (String) obj7;
                pu00 pu00Var = (pu00) obj6;
                iu00 iu00Var = (iu00) obj5;
                vmd vmdVar2 = (vmd) obj4;
                rk5 rk5Var2 = (rk5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    bpy bpyVar = new bpy(R.string.trip_assistant_step_destination_title);
                    bpy bpyVar2 = new bpy(R.string.trip_assistant_summary_label);
                    apy apyVar = str2 != null ? new apy(str2) : null;
                    boolean z3 = pu00Var.f == dw00.Destination;
                    boolean zJ = wceVar2.j(iu00Var);
                    Object objO2 = wceVar2.o0();
                    if (zJ || objO2 == pk5Var) {
                        objO2 = new lu00(iu00Var, (byte) 0);
                        wceVar2.R0(objO2);
                    }
                    ew00.a(bpyVar, bpyVar2, z3, (Function0) objO2, null, apyVar, szr.K(1743763901, wceVar2, new zbv(vmdVar2, str2, iu00Var, z2)), wceVar2, 1572864);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
        }
    }

    public /* synthetic */ e3b(cqn cqnVar, boolean z, Function0 function0, Function0 function1, vmd vmdVar) {
        this.d = cqnVar;
        this.c = z;
        this.e = function0;
        this.f = function1;
        this.g = vmdVar;
    }

    public /* synthetic */ e3b(boolean z, ufx ufxVar, yiy yiyVar, els elsVar, Function2 function2) {
        this.c = z;
        this.d = ufxVar;
        this.e = yiyVar;
        this.f = elsVar;
        this.g = function2;
    }
}
