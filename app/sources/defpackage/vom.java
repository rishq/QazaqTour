package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class vom {
    public static final tom[] a;
    public static final tom[] b;

    static {
        tom tomVar = tom.Activity;
        tom tomVar2 = tom.LiveShare;
        a = new tom[]{tomVar, tomVar2};
        b = new tom[]{tomVar, tomVar2, tom.AddWaypoint, tom.GPSDetails, tom.MinimizeNavigation};
    }

    public static final tfg a(tom[] tomVarArr, z1m z1mVar, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, ab9 ab9Var, boolean z7) {
        tomVarArr.getClass();
        ab9Var.getClass();
        ArrayList arrayList = new ArrayList(new m42(tomVarArr, false));
        if (!z2) {
            arrayList.remove(tom.DrivingDirections);
        }
        if (!z3) {
            arrayList.remove(tom.TrailOverview);
        }
        if (!z5) {
            arrayList.remove(tom.MinimizeNavigation);
        }
        if (!z6) {
            arrayList.remove(tom.OnTrailDirections);
        }
        if (ab9Var.b) {
            bb9 bb9Var = ab9Var.a;
            boolean z8 = bb9Var.b;
            boolean z9 = bb9Var.a;
            if (z8 || z9) {
                arrayList.remove(tom.DeviceConnectionNone);
            }
            if (!bb9Var.b) {
                arrayList.remove(tom.DeviceConnectionCoros);
            }
            if (!z9) {
                arrayList.remove(tom.DeviceConnectionGarmin);
            }
        } else {
            oz4.A(arrayList, new i1m((byte) 16));
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            g1m k0mVar = null;
            switch (uom.a[((tom) it.next()).ordinal()]) {
                case 1:
                    k0mVar = new k0m(z1mVar);
                    break;
                case 2:
                    k0mVar = l0m.d;
                    break;
                case 3:
                    k0mVar = m0m.d;
                    break;
                case 4:
                    k0mVar = z7 ? d1m.d : o0m.d;
                    break;
                case 5:
                    k0mVar = v0m.d;
                    break;
                case 6:
                    break;
                case 7:
                    k0mVar = w0m.d;
                    break;
                case 8:
                    k0mVar = new x0m(z4);
                    break;
                case 9:
                    k0mVar = b1m.d;
                    break;
                case 10:
                    k0mVar = c1m.d;
                    break;
                case 11:
                    k0mVar = e1m.d;
                    break;
                case 12:
                    k0mVar = new f1m(z);
                    break;
                case 13:
                    k0mVar = y0m.d;
                    break;
                case 14:
                    k0mVar = z0m.d;
                    break;
                case 15:
                    k0mVar = a1m.d;
                    break;
                case 16:
                    k0mVar = new q0m(ab9Var.e);
                    break;
                case 17:
                    k0mVar = new r0m(ab9Var.d);
                    break;
                case 18:
                    k0mVar = t0m.d;
                    break;
                default:
                    k530.a();
                    return null;
            }
            if (k0mVar != null) {
                arrayList2.add(k0mVar);
            }
        }
        return isg.c0(arrayList2);
    }
}
