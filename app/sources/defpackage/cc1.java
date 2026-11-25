package defpackage;

import android.content.Context;
import android.view.View;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import com.mapbox.bindgen.Value;
import com.mapbox.maps.MapInteraction;
import com.mapbox.maps.MapView;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.MapboxStyleManager;
import com.userleap.EventName;
import com.userleap.SprigEvent;
import com.userleap.internal.data.ReplayRequest;
import io.netty.handler.codec.http.HttpConstants;
import java.io.File;
import java.net.URL;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class cc1 extends unh implements Function1 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cc1(z2s z2sVar, zis zisVar, pi6 pi6Var, ske skeVar) {
        super(1);
        this.h = (byte) 11;
        this.i = zisVar;
        this.j = pi6Var;
        this.k = skeVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Throwable {
        xr9 xr9Var;
        float fC;
        float fC2;
        byte b = this.h;
        boolean zBooleanValue = false;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        byte b2 = 3;
        byte b3 = 2;
        fo00 fo00Var = null;
        Object obj2 = this.k;
        Object obj3 = this.i;
        Object obj4 = this.j;
        switch (b) {
            case 0:
                return new as((SnapshotStateList) obj3, obj4, (qc1) obj2, b3);
            case 1:
                ((gj9) obj).getClass();
                SnapshotStateList snapshotStateList = (SnapshotStateList) obj3;
                MapboxMap mapboxMap = (MapboxMap) obj2;
                Iterator it = ((k83) obj4).a.iterator();
                while (it.hasNext()) {
                    snapshotStateList.add(mapboxMap.addInteraction((MapInteraction) ((Function1) it.next()).invoke(null)));
                }
                return new j83(snapshotStateList, objArr == true ? 1 : 0);
            case 2:
                fr00 fr00Var = (fr00) obj;
                pp9 pp9Var = (pp9) fr00Var;
                if (!((p51) ((a41) ln1.z0((pp9) obj4)).getDragAndDropManager()).b.contains(pp9Var) || !d0f.K(pp9Var, v5g.P((mpd) obj2))) {
                    return er00.ContinueTraversal;
                }
                ((els) obj3).b = fr00Var;
                return er00.CancelTraversal;
            case 3:
                rdt rdtVar = (rdt) obj;
                w5x w5xVar = (w5x) obj4;
                w5x w5xVar2 = (w5x) obj3;
                rdtVar.c(w5xVar2 != null ? ((Number) w5xVar2.getValue()).floatValue() : 1.0f);
                rdtVar.s(w5xVar != null ? ((Number) w5xVar.getValue()).floatValue() : 1.0f);
                rdtVar.v(w5xVar != null ? ((Number) w5xVar.getValue()).floatValue() : 1.0f);
                w5x w5xVar3 = (w5x) obj2;
                rdtVar.A(w5xVar3 != null ? ((fo00) w5xVar3.getValue()).a : fo00.b);
                return Unit.a;
            case 4:
                ipa ipaVar = (ipa) obj4;
                w1b w1bVar = (w1b) obj2;
                int i = xoa.a[((roa) obj).ordinal()];
                if (i == 1) {
                    fo00Var = (fo00) obj3;
                } else if (i == 2) {
                    ytu ytuVar = ipaVar.a.d;
                    if (ytuVar != null) {
                        fo00Var = new fo00(ytuVar.b);
                    } else {
                        ytu ytuVar2 = w1bVar.a.d;
                        if (ytuVar2 != null) {
                            fo00Var = new fo00(ytuVar2.b);
                        }
                    }
                } else {
                    if (i != 3) {
                        k530.a();
                        return null;
                    }
                    ytu ytuVar3 = w1bVar.a.d;
                    if (ytuVar3 != null) {
                        fo00Var = new fo00(ytuVar3.b);
                    } else {
                        ytu ytuVar4 = ipaVar.a.d;
                        if (ytuVar4 != null) {
                            fo00Var = new fo00(ytuVar4.b);
                        }
                    }
                }
                return new fo00(fo00Var != null ? fo00Var.a : fo00.b);
            case 5:
                gnd gndVar = (gnd) obj;
                if (!Intrinsics.f(gndVar, (gnd) obj3)) {
                    if (Intrinsics.f(gndVar, ((omd) obj4).c)) {
                        k530.f("Focus search landed at the root.");
                        return null;
                    }
                    zBooleanValue = ((Boolean) ((Function1) obj2).invoke(gndVar)).booleanValue();
                }
                return Boolean.valueOf(zBooleanValue);
            case 6:
                MapboxStyleManager mapboxStyleManager = (MapboxStyleManager) obj;
                mapboxStyleManager.getClass();
                nth nthVar = (nth) obj3;
                HashMap map = nthVar.i;
                String str = nthVar.f;
                String str2 = (String) obj4;
                Value value = (Value) obj2;
                map.put(str2, value);
                String error = mapboxStyleManager.setStyleLayerProperty(nthVar.g, str2, value).getError();
                if (error != null) {
                    MapboxLogger.logW("LayerNode", "Failed to set " + str2 + " property as " + value + " on " + str + " layer " + nthVar.g + ": " + error);
                }
                StringBuilder sbW = rr4.w("[", str, "] setProperty: property=", str2, ", value=");
                sbW.append(value);
                sbW.append(" executed");
                MapboxLogger.logD("LayerNode", sbW.toString());
                return Unit.a;
            case 7:
                yr9 yr9Var = (yr9) obj;
                dvh dvhVar = (dvh) obj3;
                m74 m74Var = dvhVar.b;
                xr9 xr9Var2 = dvhVar.c;
                dvhVar.c = (xr9) obj4;
                try {
                    j39 j39VarM = yr9Var.B0().m();
                    huh huhVarN = yr9Var.B0().n();
                    k74 k74VarK = yr9Var.B0().k();
                    long jO = yr9Var.B0().o();
                    m4f m4fVar = (m4f) yr9Var.B0().c;
                    Function1 function1 = (Function1) obj2;
                    j39 j39VarM2 = m74Var.c.m();
                    huh huhVarN2 = m74Var.c.n();
                    k74 k74VarK2 = m74Var.c.k();
                    long jO2 = m74Var.c.o();
                    rt60 rt60Var = m74Var.c;
                    try {
                        m4f m4fVar2 = (m4f) rt60Var.c;
                        rt60Var.I(j39VarM);
                        rt60Var.J(huhVarN);
                        rt60Var.G(k74VarK);
                        rt60Var.K(jO);
                        rt60Var.c = m4fVar;
                        k74VarK.q();
                        try {
                            function1.invoke(dvhVar);
                            k74VarK.i();
                            rt60 rt60Var2 = m74Var.c;
                            rt60Var2.I(j39VarM2);
                            rt60Var2.J(huhVarN2);
                            rt60Var2.G(k74VarK2);
                            rt60Var2.K(jO2);
                            rt60Var2.c = m4fVar2;
                            dvhVar.c = xr9Var2;
                            return Unit.a;
                        } catch (Throwable th) {
                            xr9Var = xr9Var2;
                            try {
                                k74VarK.i();
                                rt60 rt60Var3 = m74Var.c;
                                rt60Var3.I(j39VarM2);
                                rt60Var3.J(huhVarN2);
                                rt60Var3.G(k74VarK2);
                                rt60Var3.K(jO2);
                                rt60Var3.c = m4fVar2;
                                throw th;
                            } catch (Throwable th2) {
                                th = th2;
                                dvhVar.c = xr9Var;
                                throw th;
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        xr9Var = xr9Var2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    xr9Var = xr9Var2;
                }
                break;
            case 8:
                ((gj9) obj).getClass();
                npj npjVar = (npj) obj3;
                MapView mapView = npjVar.a;
                String str3 = (String) obj4;
                mapView.createPlugin(new ljq(str3, new yb2()));
                uhl uhlVar = (uhl) obj2;
                uhlVar.setValue((yb2) mapView.getPlugin(str3));
                return new as(npjVar, str3, uhlVar, (byte) 7);
            case 9:
                ((gj9) obj).getClass();
                MapView mapView2 = (MapView) obj3;
                cxd cxdVar = new cxd(mapView2, b3);
                lek lekVar = new lek(mapView2, objArr2 == true ? 1 : 0);
                m7i m7iVar = (m7i) obj4;
                m7iVar.a(cxdVar);
                Context context = (Context) obj2;
                context.registerComponentCallbacks(lekVar);
                return new d61(m7iVar, cxdVar, context, lekVar, (byte) 3);
            case 10:
                se1 se1Var = (se1) obj;
                se1Var.getClass();
                uhl uhlVar2 = se1Var.e;
                bls blsVar = (bls) obj4;
                fs8.a((fs8) obj2, blsVar.b != 0.0f ? ((Number) ((nqw) uhlVar2).getValue()).floatValue() / blsVar.b : 1.0f, 0L, ((qke) obj3).c, 6);
                blsVar.b = ((Number) ((nqw) uhlVar2).getValue()).floatValue();
                return Unit.a;
            case 11:
                zis zisVarE = cn1.e(((z1o) obj).a, yg8.c0(((zis) obj3).d(), ((pi6) obj4).a()));
                float f = zisVarE.b;
                float f2 = zisVarE.d;
                float f3 = zisVarE.a;
                float f4 = zisVarE.c;
                fzq fzqVar = z2s.o;
                if (zisVarE.d() == 9205357640488583168L) {
                    k530.f("The zoomable content is too large to safely calculate its draw region. This can happen if you're using an unusually large value for ZoomSpec#maxZoomFactor (for e.g., Float.MAX_VALUE). Please file an issue on https://github.com/saket/telephoto/issues if you think this is a mistake.");
                    return null;
                }
                ske skeVar = (ske) obj2;
                long j = skeVar.a;
                zy zyVar = skeVar.e;
                huh huhVar = skeVar.f;
                zyVar.getClass();
                huhVar.getClass();
                if (j == 9205357640488583168L) {
                    k530.f("Whoops Modifier.zoomable() is not supposed to handle gestures yet. Please file an issue on https://github.com/saket/telephoto/issues?");
                    return null;
                }
                xvh xvhVarA = myh.a(f2i.NONE, new rh6(zyVar, zisVarE, j, huhVar));
                zisVarE.e();
                if (f4 - f3 >= bhw.e(j)) {
                    float f5 = z1o.f(zisVarE.e());
                    float fE = bhw.e(j) - (f4 - f3);
                    if (fE > 0.0f) {
                        fE = 0.0f;
                    }
                    fC = ixr.c(f5, fE, 0.0f);
                } else {
                    fC = (int) (((mug) xvhVarA.getValue()).a >> 32);
                }
                if (f2 - f >= bhw.c(j)) {
                    float fG = z1o.g(zisVarE.e());
                    float fC3 = bhw.c(j) - (f2 - f);
                    if (fC3 > 0.0f) {
                        fC3 = 0.0f;
                    }
                    fC2 = ixr.c(fG, fC3, 0.0f);
                } else {
                    fC2 = (int) (((mug) xvhVarA.getValue()).a & 4294967295L);
                }
                return new z1o(z1o.a(fC, fC2));
            case 12:
                ((gj9) obj).getClass();
                xxu xxuVar = (xxu) obj3;
                xxuVar.c = new w04((uhl) obj4, (View) obj2, xxuVar, b2);
                return new ik(xxuVar, (byte) 24);
            default:
                eg30 eg30Var = (eg30) obj4;
                ReplayRequest replayRequest = (ReplayRequest) ((hpk) obj3).c;
                int i2 = yi30.a[((u830) obj).b.ordinal()];
                Continuation continuation = null;
                if (i2 == 1) {
                    cm30 cm30Var = cm30.c;
                    File fileB = cm30Var.b();
                    if (fileB != null) {
                        ln1.f0(cm30Var.a, null, null, new s1z(cm30Var, fileB, replayRequest, continuation, HttpConstants.CR), 3);
                    }
                    si30.a.a(new SprigEvent(EventName.REPLAY_UPLOAD_COMPLETED, null));
                    eg30Var.invoke(new zi30((URL) obj2));
                } else if (i2 == 2) {
                    cm30 cm30Var2 = cm30.c;
                    File fileB2 = cm30Var2.b();
                    if (fileB2 != null) {
                        ln1.f0(cm30Var2.a, null, null, new s1z(cm30Var2, fileB2, replayRequest, continuation, HttpConstants.CR), 3);
                    }
                    eg30Var.invoke(new wi30(new Exception("Upload failed")));
                }
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cc1(k83 k83Var, SnapshotStateList snapshotStateList, MapboxMap mapboxMap) {
        super(1);
        this.h = (byte) 1;
        this.j = k83Var;
        this.i = snapshotStateList;
        this.k = mapboxMap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cc1(Object obj, Object obj2, Object obj3, byte b) {
        super(1);
        this.h = b;
        this.i = obj;
        this.j = obj2;
        this.k = obj3;
    }
}
