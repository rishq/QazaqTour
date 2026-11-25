package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import kotlin.Unit;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class cng implements y3e {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ float c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;

    public /* synthetic */ cng(tfg tfgVar, float f, o7l o7lVar, cpy cpyVar, boolean z, gng gngVar, Function1 function1) {
        this.e = tfgVar;
        this.c = f;
        this.f = o7lVar;
        this.g = cpyVar;
        this.d = z;
        this.h = gngVar;
        this.i = function1;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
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
        byte b = this.b;
        Object obj4 = this.i;
        Object obj5 = this.h;
        Object obj6 = this.g;
        Object obj7 = this.f;
        Object obj8 = this.e;
        switch (b) {
            case 0:
                tfg tfgVar = (tfg) obj8;
                o7l o7lVar = (o7l) obj7;
                cpy cpyVar = (cpy) obj6;
                gng gngVar = (gng) obj5;
                Function1 function1 = (Function1) obj4;
                fp9 fp9Var = (fp9) obj;
                rk5 rk5Var = (rk5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ss4 ss4Var = ss4.l;
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ((wce) rk5Var).e(fp9Var.b) ? 4 : 2;
                }
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 19) != 18)) {
                    int size = tfgVar.b.size();
                    boolean z = this.d;
                    if (size > 4 || fp9.a(fp9Var.b, this.c) > 0) {
                        wceVar.F0(-1659219883);
                        ss4Var.t(tfgVar, o7lVar, cpyVar, z, gngVar, function1, wceVar, 1572864, 0);
                        wceVar.w(false);
                    } else {
                        wceVar.F0(-1658869645);
                        ss4Var.i(tfgVar, o7lVar, cpyVar, z, gngVar, function1, wceVar, 1572864);
                        wceVar.w(false);
                    }
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            default:
                qr9 qr9Var = (qr9) obj8;
                lgl lglVar = (lgl) obj7;
                uhl uhlVar = (uhl) obj6;
                w5x w5xVar = (w5x) obj5;
                uhl uhlVar2 = (uhl) obj4;
                o7l o7lVar2 = (o7l) obj;
                ((Integer) obj3).getClass();
                o7lVar2.getClass();
                wce wceVar2 = (wce) ((rk5) obj2);
                wceVar2.F0(710596246);
                wceVar2.F0(-520982526);
                Object objO0 = wceVar2.o0();
                pk5 pk5Var = qk5.a;
                if (objO0 == pk5Var) {
                    objO0 = isg.y(h.b, wceVar2);
                    wceVar2.R0(objO0);
                }
                to6 to6Var = (to6) objO0;
                float f = this.c;
                Float fValueOf = Float.valueOf(f);
                boolean z2 = this.d;
                Object[] objArr = {qr9Var, lglVar, fValueOf, Boolean.valueOf(z2)};
                boolean zI = wceVar2.i(z2) | wceVar2.e(f) | wceVar2.h(uhlVar) | wceVar2.h(w5xVar) | wceVar2.j(to6Var) | wceVar2.j(qr9Var) | wceVar2.h(uhlVar2);
                Object objO1 = wceVar2.o0();
                if (zI || objO1 == pk5Var) {
                    qjw qjwVar = new qjw(z2, f, uhlVar, w5xVar, to6Var, qr9Var, uhlVar2);
                    wceVar2.R0(qjwVar);
                    objO1 = qjwVar;
                }
                msq msqVar = owx.a;
                o7l o7lVarD = o7lVar2.d(new mwx(null, null, objArr, (PointerInputEventHandler) objO1, 3));
                wceVar2.w(false);
                wceVar2.w(false);
                return o7lVarD;
        }
    }

    public /* synthetic */ cng(wiw wiwVar, lgl lglVar, float f, boolean z, fqw fqwVar, fqw fqwVar2, uhl uhlVar) {
        this.e = wiwVar;
        this.f = lglVar;
        this.c = f;
        this.d = z;
        this.g = fqwVar;
        this.h = fqwVar2;
        this.i = uhlVar;
    }
}
