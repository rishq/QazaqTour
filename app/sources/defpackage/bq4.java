package defpackage;

import androidx.compose.foundation.b;
import com.qazaqtour.qazaqtour.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bq4 implements y3e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function0 c;

    public /* synthetic */ bq4(Function0 function0, byte b) {
        this.b = b;
        this.c = function0;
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
        lgl lglVar;
        byte b = this.b;
        pk5 pk5Var = qk5.a;
        switch (b) {
            case 0:
                ((Integer) obj3).getClass();
                wce wceVar = (wce) ((rk5) obj2);
                wceVar.F0(-756081143);
                sig sigVar = (sig) wceVar.n(tig.a);
                if (sigVar instanceof xig) {
                    wceVar.F0(-1604682242);
                    wceVar.C();
                    lglVar = null;
                } else {
                    wceVar.F0(-1604549624);
                    Object objO0 = wceVar.o0();
                    if (objO0 == pk5Var) {
                        objO0 = u.d(wceVar);
                    }
                    lglVar = (lgl) objO0;
                    wceVar.C();
                }
                o7l o7lVarA = b.a(l7l.b, lglVar, sigVar, true, null, null, this.c);
                wceVar.C();
                return o7lVarA;
            default:
                rk5 rk5Var = (rk5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((od1) obj).getClass();
                wce wceVar2 = (wce) rk5Var;
                if (wceVar2.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                    l7l l7lVar = l7l.b;
                    o7l o7lVarC = phw.c(ut3.J0(l7lVar, 16.0f, 0.0f, 0.0f, 0.0f, 14), 1.0f);
                    Object objO1 = wceVar2.o0();
                    if (objO1 == pk5Var) {
                        objO1 = u.d(wceVar2);
                    }
                    lgl lglVar2 = (lgl) objO1;
                    Function0 function0 = this.c;
                    boolean zH = wceVar2.h(function0);
                    Object objO2 = wceVar2.o0();
                    if (zH || objO2 == pk5Var) {
                        objO2 = new zyp(function0, (byte) 25);
                        wceVar2.R0(objO2);
                    }
                    o7l o7lVarB = b.b(o7lVarC, lglVar2, null, true, null, null, (Function0) objO2, 24);
                    x05 x05VarA = v05.a(al6.f, jy9.o, wceVar2, 6);
                    int iHashCode = Long.hashCode(wceVar2.N());
                    q2q q2qVarP = wceVar2.P();
                    o7l o7lVarF = e78.F(wceVar2, o7lVarB);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar2.J0();
                    if (wceVar2.U()) {
                        wceVar2.o(vuhVar);
                    } else {
                        wceVar2.U0();
                    }
                    h7z.f(wceVar2, x05VarA, ik5.g);
                    h7z.f(wceVar2, q2qVarP, ik5.f);
                    h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar2, ik5.k);
                    h7z.f(wceVar2, o7lVarF, ik5.d);
                    ofj ofjVar = ofj.p;
                    o7l o7lVarN = phw.n(l7lVar, 20.0f);
                    mx8 mx8Var = mx8.a;
                    ofjVar.o(bx8.l, uq50.d0(wceVar2, R.string.button_back_content_description), o7lVarN, null, null, wceVar2, 384, 24);
                    wceVar2.z();
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
        }
    }
}
