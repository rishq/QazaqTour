package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class sr7 implements vr7 {
    public final /* synthetic */ byte b = 1;
    public final b1u c;
    public final cuq d;
    public final ur7 e;

    public sr7(b1u b1uVar, List list, ur7 ur7Var) {
        cuq cuqVar;
        this.c = b1uVar;
        this.e = list.isEmpty() ? ur7.Empty : ur7Var;
        if (list.isEmpty()) {
            cuqVar = tr7.b;
        } else {
            List list2 = ur7Var == ur7.FreeDraw ? list : null;
            double[][] dArrM0 = x2j.m0(list2 != null ? x2j.a0(list2) : list);
            List listJ = iz4.j(fg9.LATITUDE, fg9.LONGITUDE);
            Double dValueOf = Double.valueOf(100000.0d);
            cuqVar = new cuq(dArrM0, new guq(listJ, iz4.j(dValueOf, dValueOf)));
        }
        this.d = cuqVar;
    }

    @Override // defpackage.vr7
    public final cuq a() {
        switch (this.b) {
            case 0:
                break;
        }
        return this.d;
    }

    @Override // defpackage.vr7
    public final b1u b() {
        byte b = this.b;
        return this.c;
    }

    @Override // defpackage.vr7
    public final ur7 getType() {
        switch (this.b) {
            case 0:
                break;
        }
        return this.e;
    }

    public sr7(b1u b1uVar, cuq cuqVar, List list, ur7 ur7Var) {
        this.c = b1uVar;
        this.d = cuqVar;
        this.e = list.isEmpty() ? ur7.Empty : ur7Var;
    }
}
