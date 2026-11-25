package defpackage;

import com.mapbox.maps.LayerPosition;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class luq implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ j3h c;

    public /* synthetic */ luq(j3h j3hVar, byte b) {
        this.b = b;
        this.c = j3hVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        byte b2 = 2;
        int i = 0;
        j3h j3hVar = this.c;
        byte b3 = 1;
        switch (b) {
            case 0:
                tth tthVar = (tth) obj;
                List list = (List) obj2;
                tthVar.getClass();
                list.getClass();
                List list2 = list;
                ArrayList arrayList = new ArrayList(jz4.q(10, list2));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    String lowerCase = ((String) it.next()).toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                    arrayList.add(lowerCase);
                }
                Iterator it2 = arrayList.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        String str = (String) it2.next();
                        if (!Intrinsics.f(str, "osm-alltrails-lines-private") && !Intrinsics.f(str, "at_polyline_anchor")) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                String str2 = i != -1 ? (String) list.get(i) : "content_map_divider";
                if (list.contains(str2)) {
                    tthVar.a(str2, new gh5(true, -769054426, new luq(j3hVar, b3)));
                } else {
                    tthVar.b(new LayerPosition(null, null, null), new gh5(true, 1135294577, new luq(j3hVar, b2)));
                }
                break;
            case 1:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ((gh5) j3hVar.c).invoke(wceVar, 0);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    ((gh5) j3hVar.c).invoke(wceVar2, 0);
                } else {
                    wceVar2.w0();
                }
                break;
        }
        return Unit.a;
    }
}
