package com.alltrails.feature.sunset;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.activity.ComponentActivity;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.alltrails.alltrails.R;
import defpackage.al6;
import defpackage.b39;
import defpackage.bb20;
import defpackage.bpy;
import defpackage.cn3;
import defpackage.dy9;
import defpackage.e78;
import defpackage.eg10;
import defpackage.ejs;
import defpackage.f6s;
import defpackage.gc10;
import defpackage.gh5;
import defpackage.h7z;
import defpackage.ik5;
import defpackage.jk5;
import defpackage.jy9;
import defpackage.kvf;
import defpackage.l7l;
import defpackage.mg5;
import defpackage.mx8;
import defpackage.o7l;
import defpackage.oo3;
import defpackage.phw;
import defpackage.q2q;
import defpackage.qk5;
import defpackage.riy;
import defpackage.rk5;
import defpackage.ry8;
import defpackage.sao;
import defpackage.szr;
import defpackage.tiy;
import defpackage.uhy;
import defpackage.ut3;
import defpackage.v05;
import defpackage.vlf;
import defpackage.wce;
import defpackage.x05;
import defpackage.yg8;
import defpackage.zfx;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class UpgradeRequiredActivity extends ComponentActivity {
    public static final /* synthetic */ int d = 0;
    public kvf c;

    @Override // androidx.activity.ComponentActivity, defpackage.lg5, android.app.Activity
    public final void onCreate(Bundle bundle) {
        ut3.w0(this);
        super.onCreate(bundle);
        dy9.b(this, null, 3);
        mg5.a(this, new gh5(true, -1025088083, new eg10(this, (byte) 0)));
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        intent.getClass();
        super.onNewIntent(new Intent());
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
    public final void r(rk5 rk5Var, int i) {
        wce wceVar;
        byte b;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1346321411);
        int i2 = i | (wceVar2.j(this) ? 4 : 2);
        if (wceVar2.t0(i2 & 1, (i2 & 3) != 2)) {
            mx8 mx8Var = zfx.a;
            long jD = ry8.d.d(wceVar2);
            ejs ejsVar = bb20.k;
            l7l l7lVar = l7l.b;
            o7l o7lVarD = phw.d(yg8.n(l7lVar, jD, ejsVar), 1.0f);
            x05 x05VarA = v05.a(al6.f, jy9.p, wceVar2, 54);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarD);
            jk5.j0.getClass();
            Function0 function0 = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(function0);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, x05VarA, ik5.g);
            h7z.f(wceVar2, q2qVarP, ik5.f);
            h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar2, ik5.k);
            h7z.f(wceVar2, o7lVarF, ik5.d);
            oo3.h(cn3.o0(R.drawable.illustration_denali_sign, wceVar2, 0), null, null, null, null, 0.0f, null, wceVar2, 56, 124);
            vlf vlfVar = vlf.u;
            vlfVar.y(new bpy(R.string.upgrade_required_activity_title), ut3.J0(l7lVar, 36.0f, 36.0f, 36.0f, 0.0f, 8), null, null, riy.Size400, null, null, 0, 0, null, wceVar2, 24624, 0, 1004);
            vlfVar.C(new bpy(R.string.upgrade_required_activity_subtitle), tiy.Size200, ut3.J0(l7lVar, 36.0f, 16.0f, 36.0f, 0.0f, 8), null, new uhy(3), null, 0, 0, null, wceVar2, 432, 0, 1000);
            jy9 jy9Var = jy9.r;
            bpy bpyVar = new bpy(R.string.upgrade_required_activity_button);
            o7l o7lVarJ0 = ut3.J0(l7lVar, 0.0f, 36.0f, 0.0f, 0.0f, 13);
            boolean zJ = wceVar2.j(this);
            Object objO0 = wceVar2.o0();
            if (zJ || objO0 == qk5.a) {
                b = 1;
                objO0 = new gc10(this, b);
                wceVar2.R0(objO0);
            } else {
                b = 1;
            }
            jy9Var.E(bpyVar, null, (Function0) objO0, o7lVarJ0, null, false, false, null, null, 0, 0, wceVar2, 3120, 4080);
            wce wceVar3 = wceVar2;
            wceVar3.w(b);
            wceVar = wceVar3;
        } else {
            wceVar2.w0();
            wceVar = wceVar2;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new eg10(this, i, (byte) 3);
        }
    }

    public final void s(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(14252598);
        byte b = 2;
        int i2 = (wceVar.j(this) ? 4 : 2) | i;
        byte b2 = 1;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(-2050254356, wceVar, new eg10(this, b2)), wceVar, 3072, 6);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new eg10(this, i, b);
        }
    }
}
