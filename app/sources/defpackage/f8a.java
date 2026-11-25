package defpackage;

import android.net.NetworkInfo;
import com.google.firebase.perf.metrics.Trace;
import io.embrace.android.embracesdk.Embrace;
import io.embrace.android.embracesdk.spans.ErrorCode;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class f8a implements ofy, oe20 {
    public final /* synthetic */ byte b;
    public final zpe c;
    public final ype d;
    public final tfj e;
    public final Object f;
    public final Object g;
    public final Object h;
    public final vfy i;

    public f8a(tfj tfjVar, zpe zpeVar, ype ypeVar, s9 s9Var, fvw fvwVar) {
        this.b = (byte) 0;
        this.f = new ne20(fvwVar);
        this.e = tfjVar;
        this.c = zpeVar;
        this.d = ypeVar;
        this.g = s9Var;
        this.h = fvwVar;
        this.i = new mpd((Object) this, (byte) 17);
    }

    @Override // defpackage.oe20
    public void b(String str, long j, long j2, ErrorCode errorCode, v7a v7aVar, Map map, List list) {
        str.getClass();
        map.getClass();
        list.getClass();
        ((ne20) this.f).b(str, j, j2, errorCode, v7aVar, map, list);
    }

    @Override // defpackage.ofy
    public final void c(eaz eazVar) {
        byte b = this.b;
        eazVar.getClass();
        switch (b) {
            case 0:
                r(eazVar, new d8a(this, eazVar, (byte) 0));
                break;
            default:
                LinkedHashMap linkedHashMap = (LinkedHashMap) this.h;
                Trace trace = (Trace) linkedHashMap.get(eazVar.getId());
                if (trace != null) {
                    trace.stop();
                }
                linkedHashMap.remove(eazVar.getId());
                tfj.i(this.e, "FirebasePerformanceLogger", "(" + eazVar + ") End", null, 12);
                break;
        }
    }

    @Override // defpackage.ofy
    public final void d(lfy lfyVar) {
        byte b = this.b;
    }

    @Override // defpackage.ofy
    public final laz f(eaz eazVar) {
        byte b = this.b;
        Object obj = this.f;
        eazVar.getClass();
        switch (b) {
            case 0:
                String id = eazVar.getId();
                id.getClass();
                v7a v7aVarP = ((ne20) obj).p(id, null);
                r(eazVar, new e8a(this, (byte) 1));
                tfj.i(this.e, "EmbracePerformanceLogger", u.j("(", eazVar.getId(), ") Start - EmbraceID: ", v7aVarP != null ? v7aVarP.f() : null), null, 12);
                break;
            default:
                LinkedHashMap linkedHashMap = (LinkedHashMap) this.h;
                if (!linkedHashMap.containsKey(eazVar.getId())) {
                    linkedHashMap.put(eazVar.getId(), (Trace) ((awc) obj).invoke(eazVar));
                }
                Trace trace = (Trace) linkedHashMap.get(eazVar.getId());
                if (trace != null) {
                    ws10 ws10Var = ((s9) ((xi50) this.g).c).a.k;
                    ws10Var.getClass();
                    if (ws10Var.t()) {
                        trace.putAttribute("UserId", String.valueOf(ws10Var.p()));
                        trace.putAttribute("UserIsPro", String.valueOf(true ^ ws10Var.s()));
                    }
                    Unit unit = Unit.a;
                    trace.start();
                }
                break;
        }
        return new laz(this, eazVar);
    }

    @Override // defpackage.ofy
    public final nfy h() {
        switch (this.b) {
            case 0:
                return e3o.t;
            default:
                return evg.u;
        }
    }

    @Override // defpackage.ofy
    public final void i(eaz eazVar) {
        boolean zEquals = false;
        switch (this.b) {
            case 0:
                eazVar.getClass();
                r(eazVar, new e8a(this, (byte) 0));
                break;
            default:
                LinkedHashMap linkedHashMap = (LinkedHashMap) this.h;
                eazVar.getClass();
                NetworkInfo activeNetworkInfo = this.c.a.getActiveNetworkInfo();
                if (activeNetworkInfo != null && activeNetworkInfo.getState() != null) {
                    zEquals = activeNetworkInfo.getState().equals(NetworkInfo.State.CONNECTED);
                }
                Boolean boolValueOf = Boolean.valueOf(zEquals);
                Trace trace = (Trace) linkedHashMap.get(eazVar.getId());
                if (trace != null) {
                    trace.putAttribute("is_connection_present", boolValueOf.toString());
                }
                Boolean boolValueOf2 = Boolean.valueOf(nh60.p(this.d.a));
                Trace trace2 = (Trace) linkedHashMap.get(eazVar.getId());
                if (trace2 != null) {
                    trace2.putAttribute("is_airplane_mode", boolValueOf2.toString());
                }
                break;
        }
    }

    @Override // defpackage.ofy
    public final void j(eaz eazVar) {
        byte b = this.b;
        eazVar.getClass();
        switch (b) {
            case 0:
                r(eazVar, new d8a(this, eazVar, (byte) 1));
                break;
            default:
                Trace trace = (Trace) ((LinkedHashMap) this.h).remove(eazVar.getId());
                tfj tfjVar = this.e;
                if (trace != null) {
                    tfj.i(tfjVar, "FirebasePerformanceLogger", "AllTrails: Canceled trace " + eazVar + " (Default)", null, 12);
                }
                tfj.k(tfjVar, "FirebasePerformanceLogger", "(" + eazVar + ") Cancelled", null, null, null, 28);
                break;
        }
    }

    @Override // defpackage.ofy
    public final void m(dvp dvpVar, eaz eazVar) {
        byte b = this.b;
        dvpVar.getClass();
        eazVar.getClass();
        switch (b) {
            case 0:
                r(eazVar, new oq9((Object) dvpVar, (byte) 8));
                break;
            default:
                Trace trace = (Trace) ((LinkedHashMap) this.h).get(eazVar.getId());
                if (trace != null) {
                    trace.putAttribute(dvpVar.a, dvpVar.b.toString());
                }
                break;
        }
    }

    @Override // defpackage.ofy
    public final vfy o() {
        byte b = this.b;
        vfy vfyVar = this.i;
        switch (b) {
            case 0:
                return (mpd) vfyVar;
            default:
                return (ir5) vfyVar;
        }
    }

    public void r(eaz eazVar, Function1 function1) {
        eazVar.getClass();
        new y5z((ne20) this.f, eazVar, function1, (byte) 16).invoke(Embrace.INSTANCE);
    }

    private final void p(lfy lfyVar) {
    }

    private final void q(lfy lfyVar) {
    }

    public f8a(xi50 xi50Var, zpe zpeVar, ype ypeVar, tfj tfjVar) {
        this.b = (byte) 1;
        this.f = gjk.h;
        this.g = xi50Var;
        this.c = zpeVar;
        this.d = ypeVar;
        this.e = tfjVar;
        this.h = new LinkedHashMap();
        this.i = new ir5();
    }
}
