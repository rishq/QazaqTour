package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class p4n {
    public n7l a;
    public int b;
    public cil c;
    public cil d;
    public boolean e;
    public final /* synthetic */ xs2 f;

    public p4n(xs2 xs2Var, n7l n7lVar, int i, cil cilVar, cil cilVar2, boolean z) {
        this.f = xs2Var;
        this.a = n7lVar;
        this.b = i;
        this.c = cilVar;
        this.d = cilVar2;
        this.e = z;
    }

    public final boolean a(int i, int i2) {
        cil cilVar = this.c;
        int i3 = this.b;
        m7l m7lVar = (m7l) cilVar.b[i + i3];
        m7l m7lVar2 = (m7l) this.d.b[i3 + i2];
        return Intrinsics.f(m7lVar, m7lVar2) || nie.p(m7lVar, m7lVar2);
    }
}
