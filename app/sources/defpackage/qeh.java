package defpackage;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class qeh implements Comparator {
    public final /* synthetic */ byte b;
    public final /* synthetic */ int c;

    public /* synthetic */ qeh(int i, byte b) {
        this.b = b;
        this.c = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.c;
        switch (b) {
            case 0:
                veh vehVar = (veh) obj;
                veh vehVar2 = (veh) obj2;
                return Double.valueOf(i == 0 ? vehVar.a : vehVar.b).compareTo(Double.valueOf(i == 0 ? vehVar2.a : vehVar2.b));
            default:
                return Double.valueOf(((xeh) obj).b(i)).compareTo(Double.valueOf(((xeh) obj2).b(i)));
        }
    }
}
