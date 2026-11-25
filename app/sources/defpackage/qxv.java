package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class qxv implements xg6 {
    public final String a;
    public final jb1 b;
    public final ArrayList c;
    public final ib1 d;
    public final ib1 e;
    public final jb1 f;
    public final oxv g;
    public final pxv h;
    public final float i;
    public final boolean j;

    public qxv(String str, jb1 jb1Var, ArrayList arrayList, ib1 ib1Var, ib1 ib1Var2, jb1 jb1Var2, oxv oxvVar, pxv pxvVar, float f, boolean z) {
        this.a = str;
        this.b = jb1Var;
        this.c = arrayList;
        this.d = ib1Var;
        this.e = ib1Var2;
        this.f = jb1Var2;
        this.g = oxvVar;
        this.h = pxvVar;
        this.i = f;
        this.j = z;
    }

    @Override // defpackage.xg6
    public final ja6 a(ylj yljVar, elj eljVar, v33 v33Var) {
        return new udx(yljVar, v33Var, this);
    }
}
