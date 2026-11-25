package defpackage;

import com.alltrails.alltrails.ui.connections.ConnectionsListFragment;
import com.alltrails.alltrails.ui.contentlist.ContentListFragment;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class bp5 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ bp5(byte b, Object obj, Function1 function1) {
        this.b = b;
        this.d = function1;
        this.c = obj;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x008e A[Catch: Exception -> 0x0069, TryCatch #0 {Exception -> 0x0069, blocks: (B:9:0x0041, B:10:0x0057, B:12:0x005d, B:14:0x0065, B:17:0x006c, B:18:0x0070, B:20:0x0076, B:23:0x008a, B:25:0x008e, B:27:0x00b4, B:26:0x0092), top: B:144:0x0041 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x0092 A[Catch: Exception -> 0x0069, TryCatch #0 {Exception -> 0x0069, blocks: (B:9:0x0041, B:10:0x0057, B:12:0x005d, B:14:0x0065, B:17:0x006c, B:18:0x0070, B:20:0x0076, B:23:0x008a, B:25:0x008e, B:27:0x00b4, B:26:0x0092), top: B:144:0x0041 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:26:0x0092, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r3v18 */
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
        ny20 ny20Var;
        h46 dgnVar;
        og0 og0Var;
        ag6 ag6Var;
        byte b = this.b;
        byte b2 = 3;
        tn5 tn5Var = 0;
        Object obj = null;
        Object obj2 = this.c;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                ao5 ao5Var = (ao5) obj2;
                Function1 function1 = (Function1) obj3;
                tn5Var = ao5Var instanceof tn5 ? (tn5) ao5Var : 0;
                if (tn5Var != 0 && (ny20Var = tn5Var.d) != null) {
                    function1.invoke(ny20Var.b);
                }
                return Unit.a;
            case 1:
                zs5 zs5Var = (zs5) obj2;
                xvh xvhVar = (xvh) obj3;
                if (zs5Var.b.b) {
                    return null;
                }
                return new f3o(xvhVar, zs5Var.c, new mq50(zs5Var.a(), (String) zs5Var.f.g, zs5Var.a, zs5Var.d));
            case 2:
                ((nz5) obj2).K6((oz5) obj3, null);
                return Unit.a;
            case 3:
                c26 c26Var = (c26) obj2;
                c26Var.c.b(c26.c((b46) obj3), kf0.NoContent, gf0.ConnectWithFriends);
                c26Var.a.d(false);
                return Unit.a;
            case 4:
                c26 c26Var2 = (c26) obj2;
                c26Var2.c.b(c26.c((a46) obj3), kf0.NoContent, gf0.ConnectWithFriends);
                c26Var2.a.d(false);
                return Unit.a;
            case 5:
                ConnectionsListFragment connectionsListFragment = (ConnectionsListFragment) obj3;
                fv5 fv5Var = ConnectionsListFragment.o;
                ((lyo) obj2).B();
                return ln1.f0(nn1.H(connectionsListFragment), null, null, new jn5(connectionsListFragment, (Continuation) tn5Var, b2), 3);
            case 6:
                g46 g46Var = (g46) obj3;
                w46 w46Var = ((b56) obj2).f;
                cdo cdoVar = w46Var.b;
                if (g46Var instanceof b46) {
                    cdoVar.getClass();
                    tab tabVar = new tab();
                    tabVar.b = (b46) g46Var;
                    tabVar.c = cdoVar;
                    dgnVar = tabVar;
                } else if (g46Var instanceof a46) {
                    dgnVar = new p9b((a46) g46Var, cdoVar);
                } else if (g46Var instanceof e46) {
                    dgnVar = new tuc((e46) g46Var, w46Var.c, cdoVar);
                } else if (g46Var instanceof f46) {
                    dgnVar = new dgn((f46) g46Var, w46Var.a);
                } else if (g46Var instanceof c46) {
                    dgnVar = new p9b((c46) g46Var, cdoVar);
                } else {
                    if (!(g46Var instanceof d46)) {
                        k530.a();
                        return null;
                    }
                    dgnVar = new ykg((d46) g46Var, cdoVar);
                }
                return new v46(dgnVar);
            case 7:
                ((Function1) obj3).invoke((ck6) obj2);
                return Unit.a;
            case 8:
                ((hqw) obj3).h(0);
                ((Function0) obj2).invoke();
                return Unit.a;
            case 9:
                ((Function1) obj3).invoke((pk6) obj2);
                return Unit.a;
            case 10:
                ((Function1) obj3).invoke(new u37((onx) obj2));
                return Unit.a;
            case 11:
                ((Function1) obj3).invoke((m57) obj2);
                return Unit.a;
            case 12:
                ((i77) obj2).b.b((sy0) obj3);
                return Unit.a;
            case 13:
                ((t77) obj2).J5(((n77) obj3).a);
                return Unit.a;
            case 14:
                Function0 function0 = (Function0) obj3;
                if (((qa7) obj2).getDismissible()) {
                    function0.invoke();
                }
                return Unit.a;
            case 15:
                d40 d40Var = ((rne) obj2).a;
                long j = d40Var.b.a;
                String str = d40Var.a.b;
                vu vuVar = ((ka7) obj3).v;
                k40 k40Var = d40Var.c;
                String strA = vuVar.a(k40Var != null ? k40Var.a : null);
                if (strA == null) {
                    strA = "";
                }
                String str2 = strA;
                r40 r40Var = d40Var.h.b;
                return new p97(r40Var != null ? r40Var.a : 0.0d, j, str, str2);
            case 16:
                i77 i77Var = (i77) obj2;
                switch (le7.a[((ir7) obj3).ordinal()]) {
                    case 1:
                        og0Var = og0.InvalidCosting;
                        break;
                    case 2:
                        og0Var = og0.InvalidRoutingType;
                        break;
                    case 3:
                        og0Var = og0.PointTooFarFromPath;
                        break;
                    case 4:
                        og0Var = og0.PointTooFarFromPath;
                        break;
                    case 5:
                        og0Var = og0.RouteCannotBeCalculated;
                        break;
                    case 6:
                        og0Var = og0.RouteIsTooLong;
                        break;
                    case 7:
                        og0Var = og0.RoutingServiceTimeout;
                        break;
                    case 8:
                        og0Var = og0.Unknown;
                        break;
                    case 9:
                        og0Var = og0.Unknown;
                        break;
                    default:
                        k530.a();
                        return null;
                }
                i77Var.b.b(new xt7(og0Var, null));
                return Unit.a;
            case 17:
                ((i77) obj2).b.b((sy0) obj3);
                return Unit.a;
            case 18:
                ((Function1) obj3).invoke((rc7) obj2);
                return Unit.a;
            case 19:
                ((Function1) obj3).invoke((ed7) obj2);
                return Unit.a;
            case 20:
                ((lf7) obj2).q3((gl7) obj3);
                return Unit.a;
            case 21:
                Function0 function2 = (Function0) obj3;
                if (((dl7) obj2).e) {
                    function2.invoke();
                }
                return Unit.a;
            case 22:
                ((s6w) obj2).a(f7w.Hidden);
                ((lf7) obj3).v6();
                return Unit.a;
            case 23:
                return String.format((Locale) obj2, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(((gf30) obj3).a)}, 1));
            case 24:
                return new mug(szr.P(((ejy) obj2).V((guh) ((Function0) obj3).invoke())));
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ((ljy) obj2).d.invoke((qjy) obj3);
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ((s600) obj2).B6();
                ((Function0) obj3).invoke();
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                long j2 = ((wi9) obj2).a.b;
                re6 re6VarG0 = ((ContentListFragment) obj3).g0();
                ofy ofyVar = re6VarG0.K;
                caz cazVar = re6VarG0.J1;
                ofyVar.f(cazVar);
                try {
                    laz lazVar = new laz(ofyVar, cazVar);
                    List list = re6VarG0.I6().a;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj4 : list) {
                        if (obj4 instanceof ag6) {
                            arrayList.add(obj4);
                        }
                    }
                    for (Object obj5 : arrayList) {
                        if (((ag6) obj5).b.a.a.a == j2) {
                            obj = obj5;
                            ag6Var = (ag6) obj;
                            if (ag6Var != null) {
                                re6VarG0.V5(ag6Var);
                            } else {
                                tfj.h(lazVar.d, "ContentListFragmentViewModel", "failed to delete map list item: item with remote id " + j2 + " not found", null, null, null, 28);
                            }
                            ofyVar.c(cazVar);
                            return Unit.a;
                        }
                    }
                    ag6Var = (ag6) obj;
                    if (ag6Var != null) {
                        re6VarG0.V5(ag6Var);
                    } else {
                        tfj.h(lazVar.d, "ContentListFragmentViewModel", "failed to delete map list item: item with remote id " + j2 + " not found", null, null, null, 28);
                    }
                    ofyVar.c(cazVar);
                    return Unit.a;
                } catch (Exception e) {
                    ofyVar.e(cazVar);
                    throw e;
                }
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                fo9 fo9Var = (fo9) obj2;
                ln1.f0(a930.G(fo9Var), null, null, new pa1(fo9Var, ((lmw) obj3).a, null, (byte) 10), 3);
                return Unit.a;
            default:
                ((Function1) obj3).invoke((wo9) obj2);
                return Unit.a;
        }
    }

    public /* synthetic */ bp5(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }
}
