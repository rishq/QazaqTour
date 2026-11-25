package defpackage;

import com.alltrails.alltrails.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ibx implements Function2 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ qbx c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Function0 e;
    public final /* synthetic */ Function1 f;
    public final /* synthetic */ Function0 g;
    public final /* synthetic */ Function1 h;
    public final /* synthetic */ o7l i;

    public /* synthetic */ ibx(o7l o7lVar, Function1 function1, qbx qbxVar, Function0 function0, Function0 function2, boolean z, Function1 function3) {
        this.i = o7lVar;
        this.f = function1;
        this.c = qbxVar;
        this.e = function0;
        this.g = function2;
        this.d = z;
        this.h = function3;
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
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    j42 j42Var = new j42(y29.F, true, new b31((byte) 25));
                    o7l o7lVarE = phw.e(this.i, 1.0f);
                    mx8 mx8Var = zfx.a;
                    c19 c19Var = c19.d;
                    wceVar.F0(159288136);
                    long jC = vz4.c(c19Var.a(wceVar, 0).a, 0.5f);
                    wceVar.w(false);
                    o7l o7lVarJ0 = ut3.J0(yg8.m(o7lVarE, ofj.M(iz4.j(new vz4(jC), new vz4(d19.d.d(wceVar))), 0.0f, 0.0f, 14), null, 0.0f, 6), 0.0f, 0.0f, 0.0f, y29.H, 7);
                    Function1 function1 = this.f;
                    boolean zH = wceVar.h(function1);
                    Object objO0 = wceVar.o0();
                    pk5 pk5Var = qk5.a;
                    if (zH || objO0 == pk5Var) {
                        objO0 = new dep(function1, (byte) 26);
                        wceVar.R0(objO0);
                    }
                    o7l o7lVarF0 = ut3.F0(eo1.F(o7lVarJ0, (Function1) objO0), y29.G);
                    x05 x05VarA = v05.a(j42Var, jy9.o, wceVar, 0);
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    o7l o7lVarF = e78.F(wceVar, o7lVarF0);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    wa1 wa1Var = ik5.g;
                    h7z.f(wceVar, x05VarA, wa1Var);
                    wa1 wa1Var2 = ik5.f;
                    h7z.f(wceVar, q2qVarP, wa1Var2);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    wa1 wa1Var3 = ik5.j;
                    h7z.b(wceVar, numValueOf, wa1Var3);
                    qa0 qa0Var = ik5.k;
                    h7z.e(wceVar, qa0Var);
                    wa1 wa1Var4 = ik5.d;
                    h7z.f(wceVar, o7lVarF, wa1Var4);
                    l7l l7lVar = l7l.b;
                    e9j.y(this.c, phw.e(l7lVar, 1.0f), null, wceVar, 48);
                    j42 j42Var2 = new j42(y29.D, true, new b31((byte) 25));
                    o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
                    idu iduVarA = hdu.a(j42Var2, jy9.l, wceVar, 0);
                    int iHashCode2 = Long.hashCode(wceVar.T);
                    q2q q2qVarP2 = wceVar.p();
                    o7l o7lVarF2 = e78.F(wceVar, o7lVarE2);
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, iduVarA, wa1Var);
                    h7z.f(wceVar, q2qVarP2, wa1Var2);
                    u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
                    h7z.f(wceVar, o7lVarF2, wa1Var4);
                    vlf vlfVar = vlf.j;
                    zfx.a.getClass();
                    mx8 mx8Var2 = mx8.a;
                    bx8 bx8Var = bx8.D;
                    String strD0 = uq50.d0(wceVar, R.string.close_button_content_description);
                    String strD1 = uq50.d0(wceVar, R.string.button_back_on_click_label);
                    a8g a8gVar = a8g.SMALL;
                    y7g y7gVar = y7g.b;
                    vlfVar.x(bx8Var, strD0, strD1, null, false, a8gVar, null, y7gVar, this.e, wceVar, 12779520, 88);
                    e78.d(wceVar, new uvh(1.0f, true));
                    vlfVar.x(gx8.u, uq50.d0(wceVar, R.string.yir_story_carousel_header_restart_content_description), uq50.d0(wceVar, R.string.yir_story_carousel_header_restart_button_label), null, false, a8gVar, null, y7gVar, this.g, wceVar, 12779520, 88);
                    boolean z = this.d;
                    nhq nhqVar = z ? nhq.Play : nhq.Pause;
                    x8g icon = nhqVar.getIcon();
                    String strD2 = uq50.d0(wceVar, nhqVar.getContentDescription());
                    String strD3 = uq50.d0(wceVar, nhqVar.getOnClickLabel());
                    Function1 function2 = this.h;
                    boolean zH2 = wceVar.h(function2) | wceVar.i(z);
                    Object objO1 = wceVar.o0();
                    if (zH2 || objO1 == pk5Var) {
                        objO1 = new kk4((byte) 5, function2, z);
                        wceVar.R0(objO1);
                    }
                    vlfVar.x(icon, strD2, strD3, null, false, a8gVar, null, y7gVar, (Function0) objO1, wceVar, 12779520, 88);
                    wceVar.w(true);
                    wceVar.w(true);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                f6j.o(this.c, this.d, this.e, this.f, this.g, this.h, this.i, (rk5) obj, p45.i0(196609));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ ibx(qbx qbxVar, boolean z, Function0 function0, Function1 function1, Function0 function2, Function1 function3, o7l o7lVar, int i) {
        this.c = qbxVar;
        this.d = z;
        this.e = function0;
        this.f = function1;
        this.g = function2;
        this.h = function3;
        this.i = o7lVar;
    }
}
