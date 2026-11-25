package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class tky {
    public final x5i a;
    public final lly b;
    public final vly c;
    public final boolean d;
    public final boolean e;
    public final sny f;
    public final e2o g;
    public final qa10 h;
    public final re8 i;
    public final Function1 j;
    public final int k;

    public tky(x5i x5iVar, lly llyVar, vly vlyVar, boolean z, boolean z2, sny snyVar, e2o e2oVar, qa10 qa10Var, re8 re8Var, Function1 function1, int i) {
        this.a = x5iVar;
        this.b = llyVar;
        this.c = vlyVar;
        this.d = z;
        this.e = z2;
        this.f = snyVar;
        this.g = e2oVar;
        this.h = qa10Var;
        this.i = re8Var;
        this.j = function1;
        this.k = i;
    }

    public final void a(List list) {
        s39 s39VarK = this.a.k();
        ArrayList arrayListO0 = CollectionsKt.O0(list);
        arrayListO0.add(0, new g2d());
        this.j.invoke(s39VarK.w(arrayListO0));
    }
}
