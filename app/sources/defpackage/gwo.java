package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class gwo {
    public final zoe a;
    public final a4i b;
    public final w17 c;

    public gwo(zoe zoeVar, a4i a4iVar, w17 w17Var) {
        zoeVar.getClass();
        a4iVar.getClass();
        this.a = zoeVar;
        this.b = a4iVar;
        this.c = w17Var;
    }

    public static svo b(v3i v3iVar, a4e a4eVar) {
        if (v3iVar != null) {
            if (v3iVar instanceof u3i) {
                u3i u3iVar = (u3i) v3iVar;
                dn10 dn10Var = u3iVar.b;
                return (svo) a4eVar.invoke(new a9v(dn10Var.a), dn10Var.c, dn10Var.b, u3iVar.a);
            }
            if (v3iVar instanceof t3i) {
                return null;
            }
        }
        k530.a();
        return null;
    }

    public final ycd a(ArrayList arrayList) {
        Object d1oVar;
        if (arrayList.isEmpty()) {
            return new gv6(isg.c0(y9a.b), (byte) 2);
        }
        int i = 10;
        ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
        Iterator it = arrayList.iterator();
        while (true) {
            byte b = 7;
            if (!it.hasNext()) {
                return j740.v(new vz2((ycd[]) CollectionsKt.M0(arrayList2).toArray(new ycd[0]), b));
            }
            xuo xuoVar = (xuo) it.next();
            xuoVar.getClass();
            if (xuoVar instanceof ouo) {
                ouo ouoVar = (ouo) xuoVar;
                d1oVar = new gv6(new kvo(ouoVar.d, ouoVar.f, ouoVar.e, ouoVar.a, ouoVar.b, ouoVar.c), (byte) 2);
            } else if (xuoVar instanceof suo) {
                suo suoVar = (suo) xuoVar;
                d1oVar = new gv6(new ovo(suoVar.c, suoVar.a, suoVar.b), (byte) 2);
            } else if (xuoVar instanceof wuo) {
                wuo wuoVar = (wuo) xuoVar;
                d1oVar = new gv6(new qvo(wuoVar.d, wuoVar.a, wuoVar.b, isg.c0(wuoVar.c), wuoVar.e), (byte) 2);
            } else if (xuoVar instanceof kuo) {
                kuo kuoVar = (kuo) xuoVar;
                d1oVar = new gv6(new ivo(kuoVar.b, isg.c0(kuoVar.a), kuoVar.c), (byte) 2);
            } else if (xuoVar instanceof ruo) {
                ruo ruoVar = (ruo) xuoVar;
                String str = ruoVar.b;
                ArrayList<d8q> arrayList3 = ruoVar.a;
                ArrayList arrayList4 = new ArrayList(jz4.q(i, arrayList3));
                for (d8q d8qVar : arrayList3) {
                    d8qVar.getClass();
                    arrayList4.add(new m8q(d8qVar.a, d8qVar.b, d8qVar.c, d8qVar.d, d8qVar.e, d8qVar.f));
                }
                d1oVar = new gv6(new nvo(str, isg.c0(arrayList4), ruoVar.c), (byte) 2);
            } else if (xuoVar instanceof luo) {
                d1oVar = new d1o(this.c.a.a(ggc.AndroidDiscoRmForYouChallenges), xuoVar, b);
            } else {
                boolean z = xuoVar instanceof nuo;
                byte b2 = 24;
                Continuation continuation = null;
                a4i a4iVar = this.b;
                if (z) {
                    nuo nuoVar = (nuo) xuoVar;
                    muo muoVar = nuoVar.a;
                    String str2 = nuoVar.e;
                    d1oVar = new bwo(ued.a(j740.v(a4iVar.a.a()), new z1c(a4iVar, new p3i(ml6.N(muoVar, str2), ml6.N(nuoVar.b, str2), ml6.N(nuoVar.c, str2), ml6.N(nuoVar.d, str2)), continuation, b2)), this, (byte) 0);
                } else if (xuoVar instanceof puo) {
                    puo puoVar = (puo) xuoVar;
                    d1oVar = new bwo(ued.a(j740.v(a4iVar.a.a()), new z1c(a4iVar, new r3i(puoVar.e, new q3i(puoVar.c, puoVar.d, new dn10(puoVar.a, puoVar.f, puoVar.b))), continuation, b2)), this, (byte) 1);
                } else if (xuoVar instanceof quo) {
                    quo quoVar = (quo) xuoVar;
                    d1oVar = new gv6(new mvo(quoVar.a, quoVar.b, quoVar.c, quoVar.d), (byte) 2);
                } else {
                    if (!(xuoVar instanceof vuo)) {
                        k530.a();
                        return null;
                    }
                    vuo vuoVar = (vuo) xuoVar;
                    d1oVar = new d1o(new cgu(new vvo(this, vuoVar, null)), vuoVar, (byte) 6);
                }
            }
            arrayList2.add(d1oVar);
            i = 10;
        }
    }
}
