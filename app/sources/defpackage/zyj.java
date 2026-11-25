package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class zyj {
    public final hm2 a;
    public final sfk b;
    public final cgn c;
    public al5 d;
    public final yyj e;
    public final xi50 f;
    public final ia30 g;
    public final ia30 h;
    public final ia30 i;
    public final fpr j;
    public final v93 k;
    public final vf3 l;
    public wnh m;
    public final ArrayList n;
    public Map o;
    public Map p;
    public Map q;
    public Map r;

    /* JADX WARN: Type inference failed for: r8v1, types: [wyj] */
    public zyj(hm2 hm2Var, sfk sfkVar, cgn cgnVar, v1k v1kVar, j1k j1kVar, al5 al5Var, yyj yyjVar, xi50 xi50Var) {
        hm2Var.getClass();
        sfkVar.getClass();
        cgnVar.getClass();
        v1kVar.getClass();
        j1kVar.getClass();
        al5Var.getClass();
        xi50Var.getClass();
        this.a = hm2Var;
        this.b = sfkVar;
        this.c = cgnVar;
        this.d = al5Var;
        this.e = yyjVar;
        this.f = xi50Var;
        this.j = new fpr();
        v93 v93VarR = v93.r(uyj.a);
        this.k = v93VarR;
        this.l = new vf3(v93VarR, (byte) 5);
        final byte b = 0;
        this.g = new ia30(sfkVar, new api(this, (byte) 14), null, new r96(this) { // from class: wyj
            public final /* synthetic */ zyj c;

            {
                this.c = this;
            }

            @Override // defpackage.r96
            public final void accept(Object obj) {
                byte b2 = b;
                zyj zyjVar = this.c;
                switch (b2) {
                    case 0:
                        ((List) obj).getClass();
                        zyjVar.d();
                        break;
                    case 1:
                        List<i1k> list = (List) obj;
                        list.getClass();
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        for (i1k i1kVar : list) {
                            Map linkedHashMap2 = (Map) linkedHashMap.get(Long.valueOf(i1kVar.a));
                            if (linkedHashMap2 == null) {
                                linkedHashMap2 = new LinkedHashMap();
                                linkedHashMap.put(Long.valueOf(i1kVar.a), linkedHashMap2);
                            }
                            linkedHashMap2.put(i1kVar.b, i1kVar);
                        }
                        zyjVar.r = linkedHashMap;
                        yyj yyjVar2 = zyjVar.e;
                        if (yyjVar2 != null) {
                            yyjVar2.d();
                        }
                        zyjVar.c();
                        break;
                    default:
                        ((v1k) obj).getClass();
                        zyjVar.d();
                        break;
                }
            }
        }, 1000);
        final byte b2 = 1;
        this.h = new ia30(j1kVar, null, null, new r96(this) { // from class: wyj
            public final /* synthetic */ zyj c;

            {
                this.c = this;
            }

            @Override // defpackage.r96
            public final void accept(Object obj) {
                byte b3 = b2;
                zyj zyjVar = this.c;
                switch (b3) {
                    case 0:
                        ((List) obj).getClass();
                        zyjVar.d();
                        break;
                    case 1:
                        List<i1k> list = (List) obj;
                        list.getClass();
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        for (i1k i1kVar : list) {
                            Map linkedHashMap2 = (Map) linkedHashMap.get(Long.valueOf(i1kVar.a));
                            if (linkedHashMap2 == null) {
                                linkedHashMap2 = new LinkedHashMap();
                                linkedHashMap.put(Long.valueOf(i1kVar.a), linkedHashMap2);
                            }
                            linkedHashMap2.put(i1kVar.b, i1kVar);
                        }
                        zyjVar.r = linkedHashMap;
                        yyj yyjVar2 = zyjVar.e;
                        if (yyjVar2 != null) {
                            yyjVar2.d();
                        }
                        zyjVar.c();
                        break;
                    default:
                        ((v1k) obj).getClass();
                        zyjVar.d();
                        break;
                }
            }
        });
        final byte b3 = 2;
        this.i = new ia30(v1kVar, null, new r96(this) { // from class: wyj
            public final /* synthetic */ zyj c;

            {
                this.c = this;
            }

            @Override // defpackage.r96
            public final void accept(Object obj) {
                byte b4 = b3;
                zyj zyjVar = this.c;
                switch (b4) {
                    case 0:
                        ((List) obj).getClass();
                        zyjVar.d();
                        break;
                    case 1:
                        List<i1k> list = (List) obj;
                        list.getClass();
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        for (i1k i1kVar : list) {
                            Map linkedHashMap2 = (Map) linkedHashMap.get(Long.valueOf(i1kVar.a));
                            if (linkedHashMap2 == null) {
                                linkedHashMap2 = new LinkedHashMap();
                                linkedHashMap.put(Long.valueOf(i1kVar.a), linkedHashMap2);
                            }
                            linkedHashMap2.put(i1kVar.b, i1kVar);
                        }
                        zyjVar.r = linkedHashMap;
                        yyj yyjVar2 = zyjVar.e;
                        if (yyjVar2 != null) {
                            yyjVar2.d();
                        }
                        zyjVar.c();
                        break;
                    default:
                        ((v1k) obj).getClass();
                        zyjVar.d();
                        break;
                }
            }
        }, null);
        e();
        d();
        this.n = new ArrayList();
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        this.o = aaaVar;
        this.p = aaaVar;
        this.q = aaaVar;
        this.r = aaaVar;
    }

    public final void a() {
        this.g.a();
        this.h.a();
        this.i.a();
        wnh wnhVar = this.m;
        if (wnhVar != null) {
            zjx.cancel(wnhVar);
        }
        this.m = null;
    }

    public final void b(al5 al5Var) {
        al5Var.getClass();
        this.d = al5Var;
        e();
        this.g.c();
        this.h.c();
        this.i.c();
        d();
    }

    public final void c() {
        ArrayList arrayList = this.n;
        int iA = rjk.a(jz4.q(10, arrayList));
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
        for (Object obj : arrayList) {
            linkedHashMap.put(Long.valueOf(((b40) obj).getLocalId()), obj);
        }
        Map map = this.o;
        Map map2 = this.p;
        ArrayList<b40> arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            b40 b40Var = (b40) obj2;
            if (Intrinsics.f(b40Var.getPresentationType(), b40.PRESENTATION_TYPE_MAP) && b40Var.getOriginalMapId() > 0) {
                arrayList2.add(obj2);
            }
        }
        int iA2 = rjk.a(jz4.q(10, arrayList2));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iA2 >= 16 ? iA2 : 16);
        for (b40 b40Var2 : arrayList2) {
            linkedHashMap2.put(Long.valueOf(b40Var2.getOriginalMapId()), Long.valueOf(b40Var2.getLocalId()));
        }
        this.k.g(new tyj(linkedHashMap, map, map2, linkedHashMap2, this.q, this.r));
    }

    public final void d() {
        try {
            this.j.g(Boolean.TRUE);
        } catch (Exception e) {
            y.b("MapDownloadStateMonitor", "Error requesting update", e);
        }
    }

    public final void e() {
        if (this.m == null) {
            fpr fprVar = this.j;
            fprVar.getClass();
            vf3 vf3Var = new vf3(fprVar, (byte) 5);
            qvu qvuVar = awu.b;
            cn1.d0(TimeUnit.MILLISECONDS, "unit is null");
            cn1.d0(qvuVar, "scheduler is null");
            wnh wnhVarL0 = cn1.l0(new lhn(vf3Var, qvuVar, (byte) 1).H(fz2.LATEST).k(100, false).j(tvu.a), new j0b((byte) 12), new xyj(this, (byte) 0), 2);
            this.m = wnhVarL0;
            this.d.a(wnhVarL0);
        }
    }
}
