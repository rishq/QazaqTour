package defpackage;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class xrs implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ y20 c;

    public /* synthetic */ xrs(y20 y20Var, byte b) {
        this.b = b;
        this.c = y20Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        byte b2 = 0;
        int i = 0;
        y20 y20Var = this.c;
        switch (b) {
            case 0:
                ((xm10) obj).getClass();
                y20.Companion.getClass();
                nnx nnxVarA = b20.a(y20Var);
                nnxVarA.getClass();
                if (nnxVarA.equals(lnx.INSTANCE)) {
                    return new xl10(iz4.j(eic.RouteAssistant, eic.AdvancedMapLayers, eic.CustomRoutes, eic.UnlimitedDownloads));
                }
                if (nnxVarA.equals(mnx.INSTANCE)) {
                    return new xl10(iz4.j(eic.MapDownload, eic.TrailFlyover, eic.WrongTurnAlerts, eic.LiveShare));
                }
                k530.a();
                return null;
            case 1:
                List list = (List) obj;
                list.getClass();
                Iterator it = list.iterator();
                int i2 = 0;
                while (true) {
                    if (it.hasNext()) {
                        xm10 xm10Var = (xm10) it.next();
                        xm10Var.getClass();
                        if (!(xm10Var instanceof hm10)) {
                            i2++;
                        }
                    } else {
                        i2 = -1;
                    }
                }
                if (i2 != -1) {
                    xm10 xm10Var2 = (xm10) list.get(i2);
                    xm10Var2.getClass();
                    list.set(i2, hm10.d((hm10) xm10Var2, y20Var.a()));
                }
                xrs xrsVar = new xrs(y20Var, b2);
                Iterator it2 = list.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        xm10 xm10Var3 = (xm10) it2.next();
                        xm10Var3.getClass();
                        if (!(xm10Var3 instanceof xl10)) {
                            b2 = (b2 == true ? 1 : 0) + 1;
                        }
                    } else {
                        b2 = -1;
                    }
                }
                if (b2 != -1) {
                    list.set(b2, xrsVar.invoke(list.get(b2)));
                }
                return list;
            default:
                List list2 = (List) obj;
                list2.getClass();
                Iterator it3 = list2.iterator();
                int i3 = 0;
                while (true) {
                    if (it3.hasNext()) {
                        xm10 xm10Var4 = (xm10) it3.next();
                        xm10Var4.getClass();
                        if (!(xm10Var4 instanceof hm10)) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 != -1) {
                    xm10 xm10Var5 = (xm10) list2.get(i3);
                    xm10Var5.getClass();
                    list2.set(i3, hm10.d((hm10) xm10Var5, y20Var.a()));
                }
                Iterator it4 = list2.iterator();
                while (true) {
                    if (it4.hasNext()) {
                        xm10 xm10Var6 = (xm10) it4.next();
                        xm10Var6.getClass();
                        if (!(xm10Var6 instanceof wl10)) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i != -1) {
                    xm10 xm10Var7 = (xm10) list2.get(i);
                    xm10Var7.getClass();
                    wl10 wl10Var = (wl10) xm10Var7;
                    y20.Companion.getClass();
                    nnx nnxVarA2 = b20.a(y20Var);
                    tfg tfgVar = wl10Var.b;
                    List list3 = wl10Var.c;
                    nnxVarA2.getClass();
                    tfgVar.getClass();
                    list3.getClass();
                    list2.set(i, new wl10(nnxVarA2, tfgVar, list3));
                }
                return list2;
        }
    }
}
