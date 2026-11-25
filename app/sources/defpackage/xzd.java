package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class xzd extends up00 {
    public final /* synthetic */ Object a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ zzd e;

    public xzd(zzd zzdVar, Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2) {
        this.e = zzdVar;
        this.a = obj;
        this.b = arrayList;
        this.c = obj2;
        this.d = arrayList2;
    }

    @Override // defpackage.up00, defpackage.jp00
    public final void e(lp00 lp00Var) {
        lp00Var.C(this);
    }

    @Override // defpackage.up00, defpackage.jp00
    public final void f(lp00 lp00Var) {
        zzd zzdVar = this.e;
        Object obj = this.a;
        if (obj != null) {
            zzdVar.z(obj, this.b, null);
        }
        Object obj2 = this.c;
        if (obj2 != null) {
            zzdVar.z(obj2, this.d, null);
        }
    }
}
