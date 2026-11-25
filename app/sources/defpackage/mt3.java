package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class mt3 {
    public final Context a;

    public mt3(Context context) {
        this.a = context;
    }

    public final Object a(yag yagVar, vc1 vc1Var) {
        Context context = this.a;
        pcg pcgVar = new pcg(context);
        pcgVar.o = eu3.ENABLED;
        pcgVar.n = eu3.DISABLED;
        pcgVar.c = yagVar.a;
        String str = yagVar.b;
        pcgVar.g = str;
        pcgVar.d(str);
        return ofj.D(context).b(pcgVar.a(), vc1Var);
    }
}
