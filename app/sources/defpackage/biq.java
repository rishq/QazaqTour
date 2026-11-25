package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.PopupWindow;
import io.embrace.android.embracesdk.internal.instrumentation.bytecode.OnClickBytecodeEntrypoint;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class biq implements xhq, View.OnClickListener, PopupWindow.OnDismissListener {
    public final /* synthetic */ kiq b;

    public biq(kiq kiqVar) {
        this.b = kiqVar;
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
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        OnClickBytecodeEntrypoint.onClick(view);
        kiq kiqVar = this.b;
        ImageView imageView = kiqVar.E;
        View view2 = kiqVar.J;
        View view3 = kiqVar.I;
        View view4 = kiqVar.H;
        piq piqVar = kiqVar.b;
        zhq zhqVar = kiqVar.O1;
        if (zhqVar == null) {
            return;
        }
        piqVar.g();
        if (kiqVar.v == view) {
            m2b m2bVar = (m2b) zhqVar;
            if (m2bVar.u(9)) {
                m2bVar.G();
                return;
            }
            return;
        }
        if (kiqVar.u == view) {
            m2b m2bVar2 = (m2b) zhqVar;
            if (m2bVar2.u(7)) {
                m2bVar2.H();
                return;
            }
            return;
        }
        if (kiqVar.x == view) {
            m2b m2bVar3 = (m2b) zhqVar;
            if (m2bVar3.q() == 4 || !m2bVar3.u(12)) {
                return;
            }
            m2bVar3.X();
            long j = m2bVar3.j() + ((long) m2bVar3.k0);
            long jO = m2bVar3.o();
            if (jO != -9223372036854775807L) {
                j = Math.min(j, jO);
            }
            m2bVar3.F(m2bVar3.h(), Math.max(j, 0L), false);
            return;
        }
        if (kiqVar.y == view) {
            m2b m2bVar4 = (m2b) zhqVar;
            if (m2bVar4.u(11)) {
                m2bVar4.X();
                long j2 = m2bVar4.j() + (-m2bVar4.j0);
                long jO2 = m2bVar4.o();
                if (jO2 != -9223372036854775807L) {
                    j2 = Math.min(j2, jO2);
                }
                m2bVar4.F(m2bVar4.h(), Math.max(j2, 0L), false);
                return;
            }
            return;
        }
        if (kiqVar.w == view) {
            if (va20.Z(zhqVar, kiqVar.S1)) {
                va20.I(zhqVar);
                return;
            }
            m2b m2bVar5 = (m2b) zhqVar;
            if (m2bVar5.u(1)) {
                m2bVar5.M(false);
                return;
            }
            return;
        }
        if (kiqVar.B == view) {
            m2b m2bVar6 = (m2b) zhqVar;
            if (m2bVar6.u(15)) {
                m2bVar6.X();
                int i = m2bVar6.H;
                int i2 = kiqVar.Y1;
                for (int i3 = 1; i3 <= 2; i3++) {
                    int i4 = (i + i3) % 3;
                    if (i4 != 0) {
                        if (i4 != 1) {
                            if (i4 != 2 || (i2 & 2) == 0) {
                            }
                        } else if ((i2 & 1) == 0) {
                        }
                    }
                    i = i4;
                }
                m2bVar6.N(i);
                return;
            }
            return;
        }
        if (kiqVar.C == view) {
            m2b m2bVar7 = (m2b) zhqVar;
            if (m2bVar7.u(14)) {
                m2bVar7.X();
                boolean z = !m2bVar7.I;
                q7c q7cVar = m2bVar7.m;
                m2bVar7.X();
                if (m2bVar7.I != z) {
                    m2bVar7.I = z;
                    m2bVar7.l.h.b(12, z ? 1 : 0, 0).b();
                    q7cVar.d(9, new z1b(z, (byte) 0));
                    m2bVar7.T();
                    q7cVar.b();
                    return;
                }
                return;
            }
            return;
        }
        if (view4 == view) {
            piqVar.f();
            kiqVar.d(kiqVar.n, view4);
            return;
        }
        if (view3 == view) {
            piqVar.f();
            kiqVar.d(kiqVar.o, view3);
        } else if (view2 == view) {
            piqVar.f();
            kiqVar.d(kiqVar.q, view2);
        } else if (imageView == view) {
            piqVar.f();
            kiqVar.d(kiqVar.p, imageView);
        }
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        kiq kiqVar = this.b;
        if (kiqVar.e2) {
            kiqVar.b.g();
        }
    }

    @Override // defpackage.xhq
    public final void t(m2b m2bVar, whq whqVar) {
        boolean zA = whqVar.a(4, 5, 13);
        kiq kiqVar = this.b;
        if (zA) {
            kiqVar.q();
        }
        if (whqVar.a(4, 5, 7, 13)) {
            kiqVar.s();
        }
        if (whqVar.a(8, 13)) {
            kiqVar.t();
        }
        if (whqVar.a(9, 13)) {
            kiqVar.v();
        }
        if (whqVar.a(8, 9, 11, 0, 16, 17, 13)) {
            kiqVar.p();
        }
        if (whqVar.a(11, 0, 13)) {
            kiqVar.w();
        }
        if (whqVar.a(12, 13)) {
            kiqVar.r();
        }
        if (whqVar.a(2, 13)) {
            kiqVar.x();
        }
    }
}
