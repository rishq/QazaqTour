package defpackage;

import com.alltrails.alltrails.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class bjz {
    public static final w8g a = new w8g(R.drawable.ic_denali_check_circle_fade);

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
    public static final void a(final nf5 nf5Var, final o7l o7lVar, final boolean z, rk5 rk5Var, final int i) {
        final o7l o7lVar2;
        boolean z2;
        int i2;
        ofj ofjVar = ofj.p;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1533288921);
        int i3 = (wceVar.h(nf5Var) ? 4 : 2) | i | (wceVar.h(o7lVar) ? 32 : 16) | (wceVar.i(z) ? 256 : 128);
        if (!wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            o7lVar2 = o7lVar;
            z2 = z;
            i2 = i;
            wceVar.w0();
        } else {
            if (z) {
                wceVar.F0(1233220511);
                e78.b(shj.V(R.raw.navigator_finish_check_mark, wceVar, 0), phw.n(o7lVar, 18.0f), false, 0, null, wceVar, 0, 0, 4194300);
                wceVar.w(false);
                f6s f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    final byte b = 0;
                    f6sVarE.d = new Function2(nf5Var, o7lVar, z, i, b) { // from class: ajz
                        public final /* synthetic */ byte b;
                        public final /* synthetic */ nf5 c;
                        public final /* synthetic */ o7l d;
                        public final /* synthetic */ boolean e;

                        {
                            this.b = b;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            byte b2 = this.b;
                            boolean z3 = this.e;
                            o7l o7lVar3 = this.d;
                            nf5 nf5Var2 = this.c;
                            rk5 rk5Var2 = (rk5) obj;
                            ((Integer) obj2).getClass();
                            switch (b2) {
                                case 0:
                                    bjz.a(nf5Var2, o7lVar3, z3, rk5Var2, p45.i0(1));
                                    break;
                                default:
                                    bjz.a(nf5Var2, o7lVar3, z3, rk5Var2, p45.i0(1));
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    return;
                }
                return;
            }
            o7lVar2 = o7lVar;
            z2 = z;
            i2 = i;
            wceVar.F0(1233445385);
            wceVar.w(false);
            if (nf5Var == null) {
                wceVar.F0(1233520064);
                m8g m8gVar = m8g.Small;
                mx8 mx8Var = zfx.a;
                ofjVar.o(a, null, o7lVar2, m8gVar, c29.d, wceVar, ((i3 << 3) & 896) | 3126, 0);
                wceVar.w(false);
            } else if (nf5Var.equals(kf5.a)) {
                wceVar.F0(1233822035);
                mx8 mx8Var2 = mx8.a;
                ex8 ex8Var = ex8.F;
                String strH = cy3.h(R.string.trail_completion_verified_completed, 0, wceVar);
                m8g m8gVar2 = m8g.Small;
                mx8 mx8Var3 = zfx.a;
                ofjVar.h(ex8Var, strH, o7lVar2, m8gVar2, l29.d, wceVar, ((i3 << 3) & 896) | 3072, 0);
                wceVar.w(false);
            } else if (nf5Var.equals(jf5.a)) {
                wceVar.F0(1234199801);
                mx8 mx8Var4 = mx8.a;
                bx8 bx8Var = bx8.s;
                String strH2 = cy3.h(R.string.trail_completion_completed, 0, wceVar);
                m8g m8gVar3 = m8g.Small;
                mx8 mx8Var5 = zfx.a;
                ofjVar.h(bx8Var, strH2, o7lVar2, m8gVar3, l29.d, wceVar, ((i3 << 3) & 896) | 3072, 0);
                wceVar.w(false);
            } else {
                if (!nf5Var.equals(mf5.a)) {
                    throw yjx.p(wceVar, 316884822, false);
                }
                wceVar.F0(1234555650);
                String strH3 = cy3.h(R.string.trail_completion_not_completed, 0, wceVar);
                m8g m8gVar4 = m8g.Small;
                mx8 mx8Var6 = zfx.a;
                ofjVar.o(a, strH3, o7lVar2, m8gVar4, l29.d, wceVar, ((i3 << 3) & 896) | 3078, 0);
                wceVar.w(false);
            }
        }
        f6s f6sVarE2 = wceVar.E();
        if (f6sVarE2 != null) {
            final byte b2 = 1;
            final boolean z3 = z2;
            final int i4 = i2;
            f6sVarE2.d = new Function2(nf5Var, o7lVar2, z3, i4, b2) { // from class: ajz
                public final /* synthetic */ byte b;
                public final /* synthetic */ nf5 c;
                public final /* synthetic */ o7l d;
                public final /* synthetic */ boolean e;

                {
                    this.b = b2;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    byte b3 = this.b;
                    boolean z4 = this.e;
                    o7l o7lVar3 = this.d;
                    nf5 nf5Var2 = this.c;
                    rk5 rk5Var2 = (rk5) obj;
                    ((Integer) obj2).getClass();
                    switch (b3) {
                        case 0:
                            bjz.a(nf5Var2, o7lVar3, z4, rk5Var2, p45.i0(1));
                            break;
                        default:
                            bjz.a(nf5Var2, o7lVar3, z4, rk5Var2, p45.i0(1));
                            break;
                    }
                    return Unit.a;
                }
            };
        }
    }
}
