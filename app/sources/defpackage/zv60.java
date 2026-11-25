package defpackage;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class zv60 implements g750, t170 {
    public final /* synthetic */ r670 b;

    @Override // defpackage.t170
    public int a(Object obj) {
        h170 h170Var = (h170) obj;
        HashMap map = u170.a;
        String str = h170Var.b;
        r670 r670Var = this.b;
        return ((str.equals(r670Var.m) || str.equals(u170.a(r670Var))) && h170Var.i(r670Var, false)) ? 1 : 0;
    }

    @Override // defpackage.g750
    /* JADX INFO: renamed from: a */
    public void mo635a(Object obj) {
        ((ku60) obj).f(this.b);
    }
}
