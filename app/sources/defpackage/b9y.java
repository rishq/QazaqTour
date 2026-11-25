package defpackage;

import com.alltrails.alltrails.R;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class b9y extends bl20 implements hxa {
    public final /* synthetic */ dl20 c;
    public final ltc d;
    public final tnt e;
    public final ofy f;
    public final htc g;
    public final u8y h;
    public final r6y i;
    public final s0o j;
    public final s9 k;
    public final hys l;
    public final m8y m;
    public Long n;
    public final e6x o;
    public final g1s p;
    public final e6x q;
    public final g1s r;
    public final e6x s;
    public final g1s t;
    public final e6x u;
    public final g1s v;
    public final e6x w;
    public final g1s x;
    public boolean y;
    public final p2d z;

    public b9y(ltc ltcVar, tnt tntVar, ofy ofyVar, htc htcVar, u8y u8yVar, r6y r6yVar, s0o s0oVar, s9 s9Var, hys hysVar, m8y m8yVar, kx50 kx50Var) {
        ltcVar.getClass();
        ofyVar.getClass();
        htcVar.getClass();
        u8yVar.getClass();
        r6yVar.getClass();
        s0oVar.getClass();
        s9Var.getClass();
        m8yVar.getClass();
        this.c = new dl20(null, 3);
        this.d = ltcVar;
        this.e = tntVar;
        this.f = ofyVar;
        this.g = htcVar;
        this.h = u8yVar;
        this.i = r6yVar;
        this.j = s0oVar;
        this.k = s9Var;
        this.l = hysVar;
        this.m = m8yVar;
        y9a y9aVar = y9a.b;
        e6x e6xVarO = al6.O(new i8y(y9aVar, false, false));
        this.o = e6xVarO;
        this.p = oo3.s(e6xVarO);
        e6x e6xVarO2 = al6.O(new b7y(false, true, false, false, new a7y(0, -1L, "", "", "", false, false), y9aVar));
        this.q = e6xVarO2;
        this.r = oo3.s(e6xVarO2);
        e6x e6xVarO3 = al6.O(new g8y(false, 0, 0));
        this.s = e6xVarO3;
        this.t = oo3.s(e6xVarO3);
        e6x e6xVarO4 = al6.O(Boolean.FALSE);
        this.u = e6xVarO4;
        this.v = oo3.s(e6xVarO4);
        e6x e6xVarO5 = al6.O(new v6y(false, new apy(""), 0));
        this.w = e6xVarO5;
        this.x = oo3.s(e6xVarO5);
        this.y = true;
        this.z = kx50Var.l();
    }

    public final void B6() {
        e6x e6xVar;
        Object value;
        e6x e6xVar2;
        Object value2;
        g8y g8yVar;
        do {
            e6xVar = this.u;
            value = e6xVar.getValue();
            ((Boolean) value).getClass();
        } while (!e6xVar.k(value, Boolean.FALSE));
        do {
            e6xVar2 = this.s;
            value2 = e6xVar2.getValue();
            g8yVar = (g8y) value2;
        } while (!e6xVar2.k(value2, new g8y(false, g8yVar.b, g8yVar.c)));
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
    public final void C6(x6y x6yVar) {
        uu0 uu0Var;
        ys0 ys0Var;
        ou0 ou0Var;
        long j = ((b7y) this.q.getValue()).e.f;
        ws10 ws10Var = this.k.a.k;
        ws10Var.getClass();
        boolean zR = ws10Var.r(j);
        hys hysVar = this.l;
        hz0 hz0Var = (hz0) hysVar.c;
        Long l = this.n;
        long jLongValue = l != null ? l.longValue() : 0L;
        boolean z = x6yVar instanceof d7y;
        Object obj = n7y.a;
        m7y m7yVar = m7y.a;
        if (z) {
            if (m7yVar.equals(m7yVar)) {
                hz0Var.b(new y6y(String.valueOf(jLongValue), zR, mu0.TagAFriend));
            } else {
                if (!m7yVar.equals(obj)) {
                    k530.a();
                    return;
                }
                hz0Var.b(new d8y(String.valueOf(jLongValue), qu0.TagAFriend));
            }
        } else if ((x6yVar instanceof j7y) || (x6yVar instanceof i7y)) {
            hz0Var.b(new y6y(String.valueOf(jLongValue), zR, mu0.RemoveUser));
        } else if (x6yVar instanceof k7y) {
            hz0Var.b(new s6y(String.valueOf(jLongValue), zR, ku0.AvatarStack));
            Boolean boolValueOf = Boolean.valueOf(((k7y) x6yVar).a);
            if (m7yVar.equals(m7yVar)) {
                ou0Var = ou0.ActivityDetailsPage;
            } else {
                if (!m7yVar.equals(obj)) {
                    k530.a();
                    return;
                }
                ou0Var = ou0.PostActivitySheet;
            }
            hz0Var.b(new c7y(boolValueOf, ou0Var));
        } else if (x6yVar instanceof q7y) {
            q7y q7yVar = (q7y) x6yVar;
            String str = q7yVar.a;
            String str2 = q7yVar.b;
            if (m7yVar.equals(m7yVar)) {
                ys0Var = ys0.TagalongActivityDetails;
            } else {
                if (!m7yVar.equals(obj)) {
                    k530.a();
                    return;
                }
                ys0Var = ys0.TagalongPostActivity;
            }
            hz0Var.b(new lyv(str, null, null, null, ys0Var, 479));
            hz0Var.b(new f8y(str2));
        } else if (x6yVar.equals(p7y.a)) {
            hz0Var.b(new uln((byte) 29));
        } else if (x6yVar instanceof o7y) {
            ws10 ws10Var2 = ((s9) hysVar.d).a.k;
            ws10Var2.getClass();
            hz0Var.b(new e8y(String.valueOf(jLongValue), ((o7y) x6yVar).a, su0.Success, String.valueOf(ws10Var2.p())));
        } else if (x6yVar.equals(l7y.a)) {
            hz0Var.b(new n8y((byte) 0));
        } else {
            if (!(x6yVar instanceof t7y)) {
                k530.a();
                return;
            }
            t7y t7yVar = (t7y) x6yVar;
            if (t7yVar instanceof r7y) {
                uu0Var = uu0.Error;
            } else {
                if (!(t7yVar instanceof s7y)) {
                    k530.a();
                    return;
                }
                uu0Var = uu0.Offline;
            }
            hz0Var.b(new j8y(uu0Var));
        }
        Unit unit = Unit.a;
        tfj.b(((ofy) hysVar.e).a(), "TagalongAnalyticsLogger", "Handling analytics event " + x6yVar, null, 12);
    }

    public final void D6(u7y u7yVar) {
        e6x e6xVar;
        Object value;
        Object value2;
        Object v6yVar;
        Object value3;
        b7y b7yVar;
        Object value4;
        boolean z;
        String str;
        long j;
        Object value5;
        Object value6;
        u7yVar.getClass();
        boolean z2 = u7yVar instanceof k7y;
        Continuation continuation = null;
        e6x e6xVar2 = this.q;
        if (z2) {
            do {
                value6 = e6xVar2.getValue();
            } while (!e6xVar2.k(value6, b7y.a((b7y) value6, true, false, false, false, null, null, 62)));
            C6((x6y) u7yVar);
        } else if (u7yVar.equals(f7y.a)) {
            do {
                value5 = e6xVar2.getValue();
            } while (!e6xVar2.k(value5, b7y.a((b7y) value5, false, false, false, false, null, null, 62)));
        } else if (!(u7yVar instanceof d7y)) {
            boolean z3 = u7yVar instanceof e7y;
            final byte b = 1;
            final byte b2 = 0;
            e6x e6xVar3 = this.w;
            if (z3) {
                do {
                    value4 = e6xVar3.getValue();
                    z = ((b7y) e6xVar2.getValue()).d;
                    e7y e7yVar = (e7y) u7yVar;
                    str = e7yVar.b;
                    j = e7yVar.a;
                } while (!e6xVar3.k(value4, z ? new u6y(new m32(j, (byte) 2), new uoy(R.string.tagalong_confirm_remove_tagalong_title_remove, (cpy[]) Arrays.copyOf(new cpy[]{new apy(str)}, 1)), new bpy(R.string.tagalong_confirm_remove_tagalong_subtitle_3p), new bpy(R.string.tagalong_confirm_remove_tagalong_remove)) : new u6y(new m32(j, (byte) 3), new bpy(R.string.tagalong_confirm_remove_tagalong_title_leave), new bpy(R.string.tagalong_confirm_remove_tagalong_subtitle_1p), new bpy(R.string.tagalong_confirm_remove_tagalong_leave))));
            } else if (u7yVar instanceof j7y) {
                E6(((j7y) u7yVar).a, new ekx((byte) 19), new ekx((byte) 20));
            } else if (u7yVar instanceof i7y) {
                do {
                    value3 = e6xVar2.getValue();
                    b7yVar = (b7y) value3;
                    b7yVar.getClass();
                } while (!e6xVar2.k(value3, b7y.a(b7yVar, false, false, true, false, null, null, 59)));
                E6(((i7y) u7yVar).a, new Function0(this) { // from class: a9y
                    public final /* synthetic */ b9y c;

                    {
                        this.c = this;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Object value7;
                        b7y b7yVar2;
                        byte b3 = b2;
                        b9y b9yVar = this.c;
                        switch (b3) {
                            case 0:
                                dl20 dl20Var = b9yVar.c;
                                qxa qxaVar = dl20Var.c;
                                o8y o8yVar = o8y.a;
                                if (qxaVar != null) {
                                    ((p8b) qxaVar).b(o8yVar);
                                }
                                ln1.f0(a930.G(dl20Var), null, null, new qs00(dl20Var, o8yVar, (Continuation) null, (byte) 29), 3);
                                break;
                            default:
                                e6x e6xVar4 = b9yVar.q;
                                do {
                                    value7 = e6xVar4.getValue();
                                    b7yVar2 = (b7y) value7;
                                    b7yVar2.getClass();
                                } while (!e6xVar4.k(value7, b7y.a(b7yVar2, false, false, false, false, null, null, 59)));
                                break;
                        }
                        return Unit.a;
                    }
                }, new Function0(this) { // from class: a9y
                    public final /* synthetic */ b9y c;

                    {
                        this.c = this;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Object value7;
                        b7y b7yVar2;
                        byte b3 = b;
                        b9y b9yVar = this.c;
                        switch (b3) {
                            case 0:
                                dl20 dl20Var = b9yVar.c;
                                qxa qxaVar = dl20Var.c;
                                o8y o8yVar = o8y.a;
                                if (qxaVar != null) {
                                    ((p8b) qxaVar).b(o8yVar);
                                }
                                ln1.f0(a930.G(dl20Var), null, null, new qs00(dl20Var, o8yVar, (Continuation) null, (byte) 29), 3);
                                break;
                            default:
                                e6x e6xVar4 = b9yVar.q;
                                do {
                                    value7 = e6xVar4.getValue();
                                    b7yVar2 = (b7y) value7;
                                    b7yVar2.getClass();
                                } while (!e6xVar4.k(value7, b7y.a(b7yVar2, false, false, false, false, null, null, 59)));
                                break;
                        }
                        return Unit.a;
                    }
                });
            } else {
                if (u7yVar.equals(g7y.a)) {
                    do {
                        value2 = e6xVar3.getValue();
                        w6y w6yVar = (w6y) value2;
                        if (w6yVar != null) {
                            if (w6yVar instanceof u6y) {
                                u6y u6yVar = (u6y) w6yVar;
                                Function0 function0 = u6yVar.e;
                                cpy cpyVar = u6yVar.f;
                                cpy cpyVar2 = u6yVar.g;
                                cpy cpyVar3 = u6yVar.h;
                                cpy cpyVar4 = u6yVar.i;
                                function0.getClass();
                                cpyVar.getClass();
                                cpyVar2.getClass();
                                cpyVar3.getClass();
                                cpyVar4.getClass();
                                v6yVar = new u6y(false, function0, cpyVar, cpyVar2, cpyVar3, cpyVar4);
                            } else if (w6yVar instanceof v6y) {
                                v6y v6yVar2 = (v6y) w6yVar;
                                v6yVar = new v6y(false, v6yVar2.e, v6yVar2.f);
                            }
                        }
                        k530.a();
                        return;
                    } while (!e6xVar3.k(value2, v6yVar));
                }
                if (u7yVar.equals(h7y.a)) {
                    do {
                        e6xVar = this.o;
                        value = e6xVar.getValue();
                    } while (!e6xVar.k(value, i8y.c((i8y) value, null, false, false, 3)));
                } else {
                    if (!(u7yVar instanceof x6y)) {
                        k530.a();
                        return;
                    }
                    C6((x6y) u7yVar);
                }
            }
        } else if (this.j.isConnected()) {
            Long l = this.n;
            if (l != null) {
                ln1.f0(a930.G(this), null, null, new uds(this, l.longValue(), continuation, (byte) 9), 3);
            }
        } else {
            G6();
            Unit unit = Unit.a;
        }
        Unit unit2 = Unit.a;
        tfj.b(this.f.a(), "TagalongViewModel", "Received TagalongEvent: " + u7yVar, null, 12);
    }

    public final void E6(long j, Function0 function0, Function0 function1) {
        if (!this.j.isConnected()) {
            G6();
            Unit unit = Unit.a;
            return;
        }
        Long l = this.n;
        if (l != null) {
            ln1.f0(a930.G(this), null, null, new c4t(this, l.longValue(), j, function0, function1, null), 3);
        }
    }

    public final void F6() {
        e6x e6xVar;
        Object value;
        do {
            e6xVar = this.s;
            value = e6xVar.getValue();
            ((g8y) value).getClass();
        } while (!e6xVar.k(value, new g8y(true, R.drawable.ic_denali_caution, R.string.tagalong_error_on_our_end)));
        D6(r7y.a);
    }

    public final void G6() {
        e6x e6xVar;
        Object value;
        do {
            e6xVar = this.u;
            value = e6xVar.getValue();
            ((Boolean) value).getClass();
        } while (!e6xVar.k(value, Boolean.TRUE));
        D6(s7y.a);
    }

    @Override // defpackage.hxa
    public final void K2(Function0 function0) {
        this.c.K2(function0);
    }
}
