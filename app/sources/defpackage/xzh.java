package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class xzh {
    public final int a;
    public final ArrayList b = new ArrayList();
    public final /* synthetic */ zzh c;

    public xzh(zzh zzhVar, int i) {
        this.c = zzhVar;
        this.a = i;
    }

    public final void a(int i) {
        zzh zzhVar = this.c;
        rc2 rc2Var = zzhVar.c;
        if (rc2Var == null) {
            return;
        }
        this.b.add(new w0r(rc2Var, i, zzhVar.b, null));
    }
}
