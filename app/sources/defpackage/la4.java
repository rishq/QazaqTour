package defpackage;

import com.alltrails.alltrails.R;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class la4 {
    public static final owt a = pwt.a(50);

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
    public static final void a(int i, rk5 rk5Var, o7l o7lVar, Function0 function0, Function0 function1, boolean z, boolean z2) {
        int i2;
        wce wceVar;
        o7l o7lVar2;
        function0.getClass();
        function1.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-965424130);
        if ((i & 6) == 0) {
            i2 = (wceVar2.i(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar2.j(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar2.j(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar2.i(z2) ? 2048 : 1024;
        }
        int i3 = i2 | 24576;
        if (wceVar2.t0(i3 & 1, (i3 & 9363) != 9362)) {
            e9g e9gVar = z ? a9g.b : c9g.b;
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = cn3.a(1.0f);
                wceVar2.R0(objO0);
            }
            hb1 hb1Var = (hb1) objO0;
            Boolean boolValueOf = Boolean.valueOf(z2);
            boolean zJ = ((i3 & 7168) == 2048) | wceVar2.j(hb1Var) | ((i3 & 896) == 256);
            Object objO1 = wceVar2.o0();
            if (zJ || objO1 == pk5Var) {
                objO1 = new ka4(z2, hb1Var, function1, null, (byte) 0);
                wceVar2.R0(objO1);
            }
            isg.k(wceVar2, boolValueOf, (Function2) objO1);
            vlf vlfVar = vlf.j;
            float fFloatValue = ((Number) hb1Var.e()).floatValue();
            l7l l7lVar = l7l.b;
            o7l o7lVarW = isg.W(l7lVar, fFloatValue, fFloatValue);
            o7lVarW.getClass();
            owt owtVar = a;
            owtVar.getClass();
            o7l o7lVarB = u2j.B(isg.X(o7lVarW, 4.0f, owtVar, false, 28), new eig(z, (byte) 2), wceVar2, 0);
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            wceVar = wceVar2;
            vlfVar.x(fx8.i, uq50.d0(wceVar2, R.string.content_card_bookmark_content_description), null, o7lVarB, false, a8g.SMALL, e9gVar, y7g.b, function0, wceVar, ((i3 << 21) & 234881024) | 12779904, 16);
            o7lVar2 = l7lVar;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ja4(i, o7lVar2, function0, function1, z, z2);
        }
    }
}
