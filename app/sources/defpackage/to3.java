package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class to3 {
    public static final to3 m = new to3();
    public final z5c a;
    public final uhe b;
    public final uhe c;
    public final uhe d;
    public final uhe e;
    public final uhe f;
    public final uhe g;
    public final uhe h;
    public final uhe i;
    public final uhe j;
    public final uhe k;
    public final uhe l;

    public to3() {
        z5c z5cVarM = sao.m(so3.b);
        zo3.a.getClass();
        uhe uheVar = zo3.c;
        uheVar.getClass();
        uhe uheVar2 = zo3.b;
        uheVar2.getClass();
        uhe uheVar3 = zo3.d;
        uheVar3.getClass();
        uhe uheVar4 = zo3.e;
        uheVar4.getClass();
        uhe uheVar5 = zo3.f;
        uheVar5.getClass();
        uhe uheVar6 = zo3.g;
        uheVar6.getClass();
        uhe uheVar7 = zo3.i;
        uheVar7.getClass();
        uhe uheVar8 = zo3.h;
        uheVar8.getClass();
        uhe uheVar9 = zo3.j;
        uheVar9.getClass();
        uhe uheVar10 = zo3.k;
        uheVar10.getClass();
        uhe uheVar11 = zo3.l;
        uheVar11.getClass();
        this.a = z5cVarM;
        this.b = uheVar;
        this.c = uheVar2;
        this.d = uheVar3;
        this.e = uheVar4;
        this.f = uheVar5;
        this.g = uheVar6;
        this.h = uheVar7;
        this.i = uheVar8;
        this.j = uheVar9;
        this.k = uheVar10;
        this.l = uheVar11;
    }

    public static String a(evd evdVar) {
        String strB;
        evdVar.getClass();
        fvd fvdVar = evdVar.a;
        StringBuilder sb = new StringBuilder(c.r(fvdVar.a, CoreConstants.DOT, '/'));
        sb.append('/');
        if (fvdVar.c()) {
            strB = "default-package";
        } else {
            strB = fvdVar.g().b();
            strB.getClass();
        }
        sb.append(strB.concat(".kotlin_builtins"));
        return sb.toString();
    }
}
