package defpackage;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.y;
import com.google.firebase.perf.metrics.Trace;
import java.util.HashMap;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ezd extends swd {
    public static final b71 f = b71.d();
    public final WeakHashMap a = new WeakHashMap();
    public final jy9 b;
    public final ar00 c;
    public final kp1 d;
    public final l0e e;

    public ezd(jy9 jy9Var, ar00 ar00Var, kp1 kp1Var, l0e l0eVar) {
        this.b = jy9Var;
        this.c = ar00Var;
        this.d = kp1Var;
        this.e = l0eVar;
    }

    @Override // defpackage.swd
    public final void a(y yVar, Fragment fragment) {
        yao yaoVar;
        Object[] objArr = {fragment.getClass().getSimpleName()};
        b71 b71Var = f;
        b71Var.b("FragmentMonitor %s.onFragmentPaused ", objArr);
        WeakHashMap weakHashMap = this.a;
        if (!weakHashMap.containsKey(fragment)) {
            b71Var.g("FragmentMonitor: missed a fragment trace from %s", fragment.getClass().getSimpleName());
            return;
        }
        Trace trace = (Trace) weakHashMap.get(fragment);
        weakHashMap.remove(fragment);
        l0e l0eVar = this.e;
        HashMap map = l0eVar.c;
        b71 b71Var2 = l0e.e;
        if (!l0eVar.d) {
            b71Var2.a("Cannot stop sub-recording because FrameMetricsAggregator is not recording");
            yaoVar = new yao();
        } else if (map.containsKey(fragment)) {
            k0e k0eVar = (k0e) map.remove(fragment);
            yao yaoVarA = l0eVar.a();
            if (yaoVarA.b()) {
                k0e k0eVar2 = (k0e) yaoVarA.a();
                yaoVar = new yao(new k0e(k0eVar2.a - k0eVar.a, k0eVar2.b - k0eVar.b, k0eVar2.c - k0eVar.c));
            } else {
                b71Var2.b("stopFragment(%s): snapshot() failed", fragment.getClass().getSimpleName());
                yaoVar = new yao();
            }
        } else {
            b71Var2.b("Sub-recording associated with key %s was not started or does not exist", fragment.getClass().getSimpleName());
            yaoVar = new yao();
        }
        if (!yaoVar.b()) {
            b71Var.g("onFragmentPaused: recorder failed to trace %s", fragment.getClass().getSimpleName());
        } else {
            vxu.a(trace, (k0e) yaoVar.a());
            trace.stop();
        }
    }

    @Override // defpackage.swd
    public final void b(y yVar, Fragment fragment) {
        f.b("FragmentMonitor %s.onFragmentResumed", fragment.getClass().getSimpleName());
        Trace trace = new Trace("_st_".concat(fragment.getClass().getSimpleName()), this.c, this.b, this.d);
        trace.start();
        trace.putAttribute("Parent_fragment", fragment.getParentFragment() == null ? "No parent" : fragment.getParentFragment().getClass().getSimpleName());
        if (fragment.getActivity() != null) {
            trace.putAttribute("Hosting_activity", fragment.getActivity().getClass().getSimpleName());
        }
        this.a.put(fragment, trace);
        l0e l0eVar = this.e;
        HashMap map = l0eVar.c;
        b71 b71Var = l0e.e;
        if (!l0eVar.d) {
            b71Var.a("Cannot start sub-recording because FrameMetricsAggregator is not recording");
            return;
        }
        if (map.containsKey(fragment)) {
            b71Var.b("Cannot start sub-recording because one is already ongoing with the key %s", fragment.getClass().getSimpleName());
            return;
        }
        yao yaoVarA = l0eVar.a();
        if (yaoVarA.b()) {
            map.put(fragment, (k0e) yaoVarA.a());
        } else {
            b71Var.b("startFragment(%s): snapshot() failed", fragment.getClass().getSimpleName());
        }
    }
}
