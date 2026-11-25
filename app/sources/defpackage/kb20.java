package defpackage;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class kb20 {
    public static final long a = e96.h(0, 0, 0, 0);
    public static final b2s b = aij.s(dhw.c);

    public static final rcg a(Object obj, rk5 rk5Var) {
        wce wceVar = (wce) rk5Var;
        wceVar.G0(1087186730);
        if (obj instanceof rcg) {
            rcg rcgVar = (rcg) obj;
            wceVar.D();
            return rcgVar;
        }
        Context context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
        wceVar.G0(-1245195153);
        boolean zH = wceVar.h(context) | wceVar.h(obj);
        Object objO0 = wceVar.o0();
        if (zH || objO0 == qk5.a) {
            pcg pcgVar = new pcg(context);
            pcgVar.c = obj;
            objO0 = pcgVar.a();
            wceVar.R0(objO0);
        }
        rcg rcgVar2 = (rcg) objO0;
        wceVar.D();
        wceVar.D();
        return rcgVar2;
    }

    public static final rcg b(Object obj, zh6 zh6Var, rk5 rk5Var) {
        rhw rhwVar;
        wce wceVar = (wce) rk5Var;
        wceVar.G0(1677680258);
        boolean z = obj instanceof rcg;
        if (z) {
            rcg rcgVar = (rcg) obj;
            if (rcgVar.C.a != null) {
                wceVar.D();
                return rcgVar;
            }
        }
        wceVar.G0(408306591);
        boolean zF = Intrinsics.f(zh6Var, ofj.k);
        pk5 pk5Var = qk5.a;
        if (zF) {
            rhwVar = b;
        } else {
            wceVar.G0(408309406);
            Object objO0 = wceVar.o0();
            if (objO0 == pk5Var) {
                objO0 = new i96();
                wceVar.R0(objO0);
            }
            rhwVar = (i96) objO0;
            wceVar.D();
        }
        wceVar.D();
        if (z) {
            wceVar.G0(-227230258);
            rcg rcgVar2 = (rcg) obj;
            wceVar.G0(408312509);
            boolean zH = wceVar.h(rcgVar2) | wceVar.h(rhwVar);
            Object objO1 = wceVar.o0();
            if (zH || objO1 == pk5Var) {
                pcg pcgVarA = rcg.a(rcgVar2);
                pcgVarA.t = rhwVar;
                pcgVarA.v = null;
                pcgVarA.w = null;
                pcgVarA.x = null;
                objO1 = pcgVarA.a();
                wceVar.R0(objO1);
            }
            rcg rcgVar3 = (rcg) objO1;
            wceVar.D();
            wceVar.D();
            wceVar.D();
            return rcgVar3;
        }
        wceVar.G0(-227066702);
        Context context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
        wceVar.G0(408319118);
        boolean zH2 = wceVar.h(context) | wceVar.h(obj) | wceVar.h(rhwVar);
        Object objO2 = wceVar.o0();
        if (zH2 || objO2 == pk5Var) {
            pcg pcgVar = new pcg(context);
            pcgVar.c = obj;
            pcgVar.t = rhwVar;
            pcgVar.v = null;
            pcgVar.w = null;
            pcgVar.x = null;
            objO2 = pcgVar.a();
            wceVar.R0(objO2);
        }
        rcg rcgVar4 = (rcg) objO2;
        wceVar.D();
        wceVar.D();
        wceVar.D();
        return rcgVar4;
    }
}
