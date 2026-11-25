package defpackage;

import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class dwh implements vyh {
    public final ywh a;

    public dwh(ywh ywhVar) {
        this.a = ywhVar;
    }

    @Override // defpackage.vyh
    public final int a() {
        return this.a.g().p;
    }

    @Override // defpackage.vyh
    public final int b() {
        int i;
        ywh ywhVar = this.a;
        int i2 = 0;
        if (ywhVar.g().m.isEmpty()) {
            return 0;
        }
        pwh pwhVarG = ywhVar.g();
        lbo lboVar = pwhVarG.q;
        lbo lboVar2 = lbo.Vertical;
        int iF = (int) (lboVar == lboVar2 ? pwhVarG.f() & 4294967295L : pwhVarG.f() >> 32);
        pwh pwhVarG2 = ywhVar.g();
        lbo lboVar3 = pwhVarG2.q;
        List list = pwhVarG2.m;
        boolean z = lboVar3 == lboVar2;
        if (!list.isEmpty()) {
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            while (i3 < list.size()) {
                qwh qwhVar = (qwh) list.get(i3);
                int i6 = z ? qwhVar.u : qwhVar.v;
                if (i6 == -1) {
                    i3++;
                } else {
                    int iMax = 0;
                    while (i3 < list.size()) {
                        qwh qwhVar2 = (qwh) list.get(i3);
                        if ((z ? qwhVar2.u : qwhVar2.v) != i6) {
                            break;
                        }
                        iMax = Math.max(iMax, (int) (z ? ((qwh) list.get(i3)).s & 4294967295L : ((qwh) list.get(i3)).s >> 32));
                        i3++;
                    }
                    i4 += iMax;
                    i5++;
                }
            }
            i2 = (i4 / i5) + pwhVarG2.s;
        }
        if (i2 != 0 && (i = iF / i2) >= 1) {
            return i;
        }
        return 1;
    }

    @Override // defpackage.vyh
    public final boolean c() {
        return !this.a.g().m.isEmpty();
    }

    @Override // defpackage.vyh
    public final int d() {
        return this.a.d.k();
    }

    @Override // defpackage.vyh
    public final int e() {
        return ((qwh) CollectionsKt.d0(this.a.g().m)).a;
    }
}
