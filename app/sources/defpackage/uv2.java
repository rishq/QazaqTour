package defpackage;

import java.util.List;
import java.util.Map;
import kotlin.collections.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class uv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ uv2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void a(Map map, pys pysVar) {
        boolean z;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                n640 n640Var = (n640) obj;
                pysVar.getClass();
                e6x e6xVar = (e6x) n640Var.e;
                zgj zgjVar = (zgj) n640Var.c;
                if (map != null) {
                    xv2 xv2Var = (xv2) e6xVar.getValue();
                    Object obj2 = map.get("autocapture");
                    Map map2 = obj2 instanceof Map ? (Map) obj2 : null;
                    if (map2 != null) {
                        boolean z2 = xv2Var.a;
                        List list = xv2Var.e;
                        boolean zG = thj.G("sessions", map2, z2);
                        boolean zG2 = thj.G("appLifecycles", map2, xv2Var.b);
                        boolean zG3 = thj.G("pageViews", map2, xv2Var.c);
                        boolean zG4 = thj.G("deepLinks", map2, xv2Var.d);
                        vei veiVarB = a.b();
                        hvg hvgVar = hvg.a;
                        if (thj.G("elementInteractions", map2, list.contains(hvgVar))) {
                            veiVarB.add(hvgVar);
                        }
                        Object obj3 = map2.get("frustrationInteractions");
                        Map map3 = obj3 instanceof Map ? (Map) obj3 : null;
                        gvg gvgVar = gvg.a;
                        ivg ivgVar = ivg.a;
                        if (map3 != null) {
                            boolean zContains = list.contains(ivgVar);
                            boolean zContains2 = list.contains(gvgVar);
                            if (thj.G("enabled", map3, zContains || zContains2)) {
                                Object obj4 = map3.get("rageClick");
                                z = zG;
                                Map map4 = obj4 instanceof Map ? (Map) obj4 : null;
                                if (map4 != null) {
                                    zContains = thj.G("enabled", map4, zContains);
                                }
                                if (zContains) {
                                    veiVarB.add(ivgVar);
                                }
                                Object obj5 = map3.get("deadClick");
                                Map map5 = obj5 instanceof Map ? (Map) obj5 : null;
                                if (map5 != null) {
                                    zContains2 = thj.G("enabled", map5, zContains2);
                                }
                                if (zContains2) {
                                    veiVarB.add(gvgVar);
                                }
                            } else {
                                z = zG;
                            }
                        } else {
                            z = zG;
                            if (list.contains(ivgVar)) {
                                veiVarB.add(ivgVar);
                            }
                            if (list.contains(gvgVar)) {
                                veiVarB.add(gvgVar);
                            }
                        }
                        xv2 xv2Var2 = new xv2(z, zG2, zG3, zG4, a.a(veiVarB));
                        if (!xv2Var2.equals(xv2Var)) {
                            e6xVar.m(null, xv2Var2);
                            fc9 fc9Var = (fc9) n640Var.d;
                            if (fc9Var != null) {
                                fc9Var.h("autocapture.enabled", xv2Var2.toString());
                            }
                            zgjVar.debug("AutocaptureManager: Updated state from remote config: " + xv2Var2);
                        } else {
                            zgjVar.debug("AutocaptureManager: Remote config unchanged, skipping update");
                        }
                    } else {
                        zgjVar.debug("AutocaptureManager: Missing 'autocapture' root in analytics remote config");
                    }
                    break;
                }
                break;
            default:
                fc9 fc9Var2 = (fc9) obj;
                pysVar.getClass();
                Object obj6 = map != null ? map.get("enabled") : null;
                Boolean bool = obj6 instanceof Boolean ? (Boolean) obj6 : null;
                Object obj7 = map != null ? map.get("sampleRate") : null;
                Number number = obj7 instanceof Number ? (Number) obj7 : null;
                Double dValueOf = number != null ? Double.valueOf(number.doubleValue()) : null;
                fc9Var2.c.debug("DiagnosticsClient: Did fetch remote config with sampleRate: " + dValueOf);
                fc9Var2.r.mo44trySendJP2dKIU(new bc9(bool, dValueOf));
                break;
        }
    }
}
