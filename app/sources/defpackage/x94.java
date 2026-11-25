package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class x94 {
    public static final List a = iz4.j(new lcf("Top Picks", "https://images.alltrails.com/eyJidWNrZXQiOiJhc3NldHMuYWxsdHJhaWxzLmNvbSIsImtleSI6InVwbG9hZHMvcGhvdG8vaW1hZ2UvMTE5NTU2NjQzL2MyN2ZlNDE0ODdkYzRhNGZjMWE2NmRlZjI0ODcwYTZkLmpwZyIsImVkaXRzIjp7InRvRm9ybWF0Ijoid2VicCIsInJlc2l6ZSI6eyJ3aWR0aCI6IjIwNDgiLCJoZWlnaHQiOiIyMDQ4IiwiZml0IjoiaW5zaWRlIn0sInJvdGF0ZSI6bnVsbCwianBlZyI6eyJ0cmVsbGlzUXVhbnRpc2F0aW9uIjp0cnVlLCJvdmVyc2hvb3REZXJpbmdpbmciOnRydWUsIm9wdGltaXNlU2NhbnMiOnRydWUsInF1YW50aXNhdGlvblRhYmxlIjozfX19"), new lcf("Hidden Gems", "https://images.alltrails.com/eyJidWNrZXQiOiJhc3NldHMuYWxsdHJhaWxzLmNvbSIsImtleSI6InVwbG9hZHMvcGhvdG8vaW1hZ2UvMTE5NTU2NjQzL2MyN2ZlNDE0ODdkYzRhNGZjMWE2NmRlZjI0ODcwYTZkLmpwZyIsImVkaXRzIjp7InRvRm9ybWF0Ijoid2VicCIsInJlc2l6ZSI6eyJ3aWR0aCI6IjIwNDgiLCJoZWlnaHQiOiIyMDQ4IiwiZml0IjoiaW5zaWRlIn0sInJvdGF0ZSI6bnVsbCwianBlZyI6eyJ0cmVsbGlzUXVhbnRpc2F0aW9uIjp0cnVlLCJvdmVyc2hvb3REZXJpbmdpbmciOnRydWUsIm9wdGltaXNlU2NhbnMiOnRydWUsInF1YW50aXNhdGlvblRhYmxlIjozfX19"), new lcf("Backpacking", "https://www.alltrails.com/api/alltrails/trails/10259625/profile_photo?size=larger_wide"), new lcf("Family Friendly", "https://www.alltrails.com/api/alltrails/v2/trails/10026989/photos/0?key=3p0t5s6b5g4g0e8k3c1j3w7y5c3m4t8i&size=larger_wide"));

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
    public static final void a(y3e y3eVar, rk5 rk5Var, int i, int i2) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-599833690);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (wceVar.j(y3eVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        byte b = 0;
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            if (i4 != 0) {
                y3eVar = o2o.e;
            }
            y3e y3eVar2 = y3eVar;
            List list = ha4.a;
            vlf vlfVar = vlf.h;
            boolean zJ = wceVar.j(list);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zJ || objO0 == pk5Var) {
                objO0 = new w94(list, b);
                wceVar.R0(objO0);
            }
            Function1 function1 = (Function1) objO0;
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new gq3((byte) 18);
                wceVar.R0(objO1);
            }
            vlfVar.N(list.size(), 12583344 | (3670016 & (i3 << 18)), 32, wceVar, new keb(3.0f, 2.0f), y3eVar2, null, function1, (Function1) objO1);
            y3eVar = y3eVar2;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new o73(y3eVar, i, i2);
        }
    }

    public static final void b(lcf lcfVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1802765218);
        int i2 = (wceVar.h(lcfVar) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            bx9 bx9Var = t94.a;
            ss4 ss4Var = ss4.f;
            mx8 mx8Var = zfx.a;
            ss4Var.g(new pa4(py8.d), phw.g(phw.r(l7l.b, 156.0f), 184.0f), na4.Md, null, null, null, szr.K(-1998687702, wceVar, new uu1(lcfVar, (byte) 5)), wceVar, 12583344, SyslogConstants.LOG_CLOCK);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r0(lcfVar, i, (byte) 11);
        }
    }

    public static final void c(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(244168487);
        if (wceVar.t0(i & 1, i != 0)) {
            bx9 bx9Var = t94.a;
            ss4 ss4Var = ss4.f;
            mx8 mx8Var = zfx.a;
            ss4Var.g(new pa4(ry8.d), null, na4.Md, oa4.Ghost, null, null, o2o.c, wceVar, 12586368, 114);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new kb(i, (byte) 20);
        }
    }

    public static final void d(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(432027128);
        if (wceVar.t0(i & 1, i != 0)) {
            h(o2o.b, wceVar, 6);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new kb(i, (byte) 17);
        }
    }

    public static final void e(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-421206308);
        if (wceVar.t0(i & 1, i != 0)) {
            h(o2o.f, wceVar, 6);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new kb(i, (byte) 15);
        }
    }

    public static final void f(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(134192159);
        if (wceVar.t0(i & 1, i != 0)) {
            bx9 bx9Var = t94.a;
            ss4.f.j("https://www.alltrails.com/api/alltrails/trails/10259625/profile_photo?size=larger_wide", f94.c, null, sa4.Bottom, null, oa4.Ghost, o2o.g, wceVar, 806903862, 428);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new kb(i, (byte) 16);
        }
    }

    public static final void g(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1447102675);
        if (wceVar.t0(i & 1, i != 0)) {
            bx9 bx9Var = t94.a;
            ss4 ss4Var = ss4.f;
            mx8 mx8Var = zfx.a;
            ss4Var.g(new pa4(py8.d), null, na4.Md, oa4.Ghost, null, null, o2o.d, wceVar, 12586368, 114);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new kb(i, (byte) 19);
        }
    }

    public static final void h(gh5 gh5Var, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(721898356);
        byte b = 2;
        if (wceVar.t0(i & 1, (i & 3) != 2)) {
            bx9 bx9Var = t94.a;
            ss4 ss4Var = ss4.f;
            mx8 mx8Var = zfx.a;
            ss4Var.g(new pa4(py8.d), null, na4.Md, oa4.Outline, null, null, szr.K(-629361172, wceVar, new l9(gh5Var, b)), wceVar, 12586368, 114);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ux(gh5Var, i, b);
        }
    }

    public static final void i(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-171780071);
        if (wceVar.t0(i & 1, i != 0)) {
            bx9 bx9Var = t94.a;
            ss4 ss4Var = ss4.f;
            mx8 mx8Var = zfx.a;
            ss4Var.g(new pa4(uy8.d), phw.e(l7l.b, 1.0f), na4.Lg, oa4.Ghost, null, null, o2o.h, wceVar, 12586416, SyslogConstants.LOG_ALERT);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new kb(i, (byte) 18);
        }
    }

    public static final void j(String str, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2137825789);
        if (wceVar.t0(i & 1, (i & 3) != 2)) {
            vlf vlfVar = vlf.u;
            apy apyVar = new apy(str);
            uiy uiyVar = uiy.Size100;
            mx8 mx8Var = zfx.a;
            vlfVar.I(apyVar, null, null, o29.d, uiyVar, 0, 0, null, null, null, wceVar, 24576, 0, 998);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new v94(str, i, (byte) 0);
        }
    }
}
