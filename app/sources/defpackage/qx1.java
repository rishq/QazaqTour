package defpackage;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class qx1 implements Comparator {
    public final /* synthetic */ byte b;
    public final /* synthetic */ vie c;

    public /* synthetic */ qx1(vie vieVar, byte b) {
        this.b = b;
        this.c = vieVar;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.b;
        vie vieVar = this.c;
        switch (b) {
            case 0:
                return Double.valueOf(wgj.M(vieVar, ((dz1) obj).b).a).compareTo(Double.valueOf(wgj.M(vieVar, ((dz1) obj2).b).a));
            case 1:
                vie vieVarC = ((klu) obj).c();
                double dB = Double.MAX_VALUE;
                Double dValueOf = Double.valueOf((vieVar == null || vieVarC == null) ? Double.MAX_VALUE : vieVar.b(vieVarC));
                vie vieVarC2 = ((klu) obj2).c();
                if (vieVar != null && vieVarC2 != null) {
                    dB = vieVar.b(vieVarC2);
                }
                return dValueOf.compareTo(Double.valueOf(dB));
            default:
                return Double.valueOf(vieVar.b(((t60) obj).g.b)).compareTo(Double.valueOf(vieVar.b(((t60) obj2).g.b)));
        }
    }
}
