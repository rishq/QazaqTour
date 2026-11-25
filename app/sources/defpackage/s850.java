package defpackage;

import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class s850 implements jf40 {
    public final /* synthetic */ byte b = 1;
    public final Object c;
    public final Object d;
    public final Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ s850(o450 o450Var, yw40 yw40Var, it50 it50Var, cf50 cf50Var) {
        this.c = o450Var;
        this.d = yw40Var;
        this.e = it50Var;
        this.f = cf50Var;
    }

    @Override // defpackage.jf40
    public final void f(Object obj, Map map) {
        byte b = this.b;
        Object obj2 = this.d;
        Object obj3 = this.e;
        Object obj4 = this.f;
        Object obj5 = this.c;
        switch (b) {
            case 0:
                Object obj6 = ((WeakReference) obj5).get();
                if (obj6 != null) {
                    ((jf40) obj3).f(obj6, map);
                } else {
                    ((t850) obj4).d((String) obj2, this);
                }
                break;
            default:
                gt40 gt40Var = (gt40) obj;
                if40.b(map, (o450) obj5);
                String str = (String) map.get("u");
                if (str != null) {
                    yw40 yw40Var = (yw40) obj2;
                    lpi lpiVarA = if40.a(gt40Var, str);
                    gi40 gi40Var = new gi40(gt40Var, yw40Var, (it50) obj3, false, (cf50) obj4, (byte) 17);
                    lpiVarA.k(new d660(lpiVarA, gi40Var, (byte) 0), qp40.a);
                } else {
                    zvz.W("URL missing from click GMSG.");
                }
                break;
        }
    }

    public /* synthetic */ s850(t850 t850Var, WeakReference weakReference, String str, jf40 jf40Var) {
        this.f = t850Var;
        this.c = weakReference;
        this.d = str;
        this.e = jf40Var;
    }
}
