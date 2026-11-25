package defpackage;

import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class a7x extends luk {
    public static final /* synthetic */ dgh[] f = {new lkr(a7x.class, "functions", "getFunctions()Ljava/util/List;", 0), new lkr(a7x.class, "properties", "getProperties()Ljava/util/List;", 0)};
    public final n79 b;
    public final boolean c;
    public final bcj d;
    public final bcj e;

    public a7x(fcj fcjVar, n79 n79Var, boolean z) {
        fcjVar.getClass();
        this.b = n79Var;
        this.c = z;
        ln4 ln4Var = ln4.CLASS;
        this.d = new bcj(fcjVar, new z6x(this, (byte) 0));
        this.e = new bcj(fcjVar, new z6x(this, (byte) 1));
    }

    @Override // defpackage.luk, defpackage.kuk
    public final Collection b(ckl cklVar, y3n y3nVar) {
        cklVar.getClass();
        y3nVar.getClass();
        List list = (List) bb20.V(this.d, f[0]);
        ymw ymwVar = new ymw();
        for (Object obj : list) {
            if (Intrinsics.f(((gcw) obj).getName(), cklVar)) {
                ymwVar.add(obj);
            }
        }
        return ymwVar;
    }

    @Override // defpackage.luk, defpackage.kuk
    public final do4 c(ckl cklVar, y3n y3nVar) {
        cklVar.getClass();
        y3nVar.getClass();
        return null;
    }

    @Override // defpackage.luk, defpackage.kuk
    public final Collection d(ckl cklVar, y3n y3nVar) {
        cklVar.getClass();
        y3nVar.getClass();
        List list = (List) bb20.V(this.e, f[1]);
        ymw ymwVar = new ymw();
        for (Object obj : list) {
            if (Intrinsics.f(((ekr) obj).getName(), cklVar)) {
                ymwVar.add(obj);
            }
        }
        return ymwVar;
    }

    @Override // defpackage.luk, defpackage.kuk
    public final Collection e(g69 g69Var, Function1 function1) {
        g69Var.getClass();
        dgh[] dghVarArr = f;
        return CollectionsKt.s0((List) bb20.V(this.d, dghVarArr[0]), (List) bb20.V(this.e, dghVarArr[1]));
    }
}
