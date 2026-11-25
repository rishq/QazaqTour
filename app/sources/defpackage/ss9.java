package defpackage;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class ss9 {
    public static final j210 a = new j210(256, (ux9) null, 6);

    public static final ft9 a(gt9 gt9Var, rk5 rk5Var) {
        wce wceVar = (wce) rk5Var;
        Object objO0 = wceVar.o0();
        pk5 pk5Var = qk5.a;
        if (objO0 == pk5Var) {
            objO0 = new ij((byte) 27);
            wceVar.R0(objO0);
        }
        Function1 function1 = (Function1) objO0;
        Object[] objArr = new Object[0];
        fzq fzqVar = new fzq(new oh5((byte) 14), new fq8(function1, (byte) 1), (byte) 19);
        boolean zH = ((wce) rk5Var).h(function1);
        wce wceVar2 = (wce) rk5Var;
        Object objO1 = wceVar2.o0();
        if (zH || objO1 == pk5Var) {
            objO1 = new sb1(gt9Var, function1, (byte) 4);
            wceVar2.R0(objO1);
        }
        return (ft9) al6.L0(objArr, fzqVar, (Function0) objO1, wceVar2, 0);
    }
}
