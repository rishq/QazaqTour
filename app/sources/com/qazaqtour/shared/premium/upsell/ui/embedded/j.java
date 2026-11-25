package com.qazaqtour.shared.premium.upsell.ui.embedded;

import defpackage.a6a;
import defpackage.c6a;
import defpackage.cpy;
import defpackage.f6s;
import defpackage.fhv;
import defpackage.jhv;
import defpackage.jy9;
import defpackage.kiu;
import defpackage.l7l;
import defpackage.ldb;
import defpackage.o7l;
import defpackage.phw;
import defpackage.qk5;
import defpackage.rk5;
import defpackage.ut3;
import defpackage.wce;
import defpackage.y3s;
import defpackage.y5a;
import defpackage.yuv;
import defpackage.zmu;
import defpackage.zuv;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class j {
    public static final j a = new j();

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
    public final void a(int i, rk5 rk5Var, o7l o7lVar, Function1 function1) {
        o7l o7lVar2;
        wce wceVar;
        function1.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-2066864175);
        int i2 = (wceVar2.j(function1) ? 4 : 2) | i | 48;
        if (wceVar2.t0(i2 & 1, (i2 & 19) != 18)) {
            fhv fhvVarD = c6a.d(SettingsButtonUpsell$Type.a, wceVar2, 6);
            zuv zuvVar = (zuv) ((y5a) fhvVarD.b.getValue());
            jhv jhvVar = fhvVarD.a;
            boolean zH = wceVar2.h(jhvVar);
            Object objO0 = wceVar2.o0();
            Object obj = qk5.a;
            if (zH || objO0 == obj) {
                objO0 = new a6a(jhvVar, new kiu(jhvVar, (byte) 19));
                wceVar2.R0(objO0);
            }
            a6a a6aVar = (a6a) objO0;
            a6aVar.c(function1, wceVar2, i2 & 14);
            yuv yuvVar = zuvVar instanceof yuv ? (yuv) zuvVar : null;
            if (yuvVar == null) {
                f6s f6sVarE = wceVar2.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new y3s(this, function1, i, (byte) 28);
                    return;
                }
                return;
            }
            jy9 jy9Var = jy9.r;
            cpy cpyVar = yuvVar.a;
            l7l l7lVar = l7l.b;
            o7l o7lVarF0 = ut3.F0(phw.e(l7lVar, 1.0f), 16.0f);
            boolean zH2 = wceVar2.h(a6aVar);
            Object objO1 = wceVar2.o0();
            if (zH2 || objO1 == obj) {
                objO1 = new ldb(a6aVar, (byte) 6);
                wceVar2.R0(objO1);
            }
            wce wceVar3 = wceVar2;
            jy9Var.E(cpyVar, null, (Function0) objO1, o7lVarF0, null, false, false, null, null, 0, 0, wceVar3, 48, 4080);
            o7lVar2 = l7lVar;
            wceVar = wceVar3;
        } else {
            wce wceVar4 = wceVar2;
            wceVar4.w0();
            o7lVar2 = o7lVar;
            wceVar = wceVar4;
        }
        f6s f6sVarE2 = wceVar.E();
        if (f6sVarE2 != null) {
            f6sVarE2.d = new zmu((byte) 8, i, this, o7lVar2, function1);
        }
    }
}
