package defpackage;

import android.os.Looper;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class bvt {
    public mj6 a;
    public CoroutineContext b;
    public Executor c;
    public imv d;
    public xut e;
    public xzg f;
    public boolean h;
    public final n640 g = new n640(new pbs(this));
    public final ThreadLocal i = new ThreadLocal();
    public final LinkedHashMap j = new LinkedHashMap();
    public boolean k = true;

    public final void a() {
        if (this.h) {
            return;
        }
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            k530.f("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.");
        }
    }

    public final void b() {
        if (!r() || s()) {
            return;
        }
        CoroutineContext coroutineContext = (CoroutineContext) this.i.get();
        if ((coroutineContext != null ? (sn00) coroutineContext.get(sn00.c) : null) == null) {
            return;
        }
        k530.f("Cannot access database on a different coroutine context inherited from a suspending transaction.");
    }

    public final void c() {
        a();
        a();
        q0e q0eVarL0 = l().L0();
        if (!q0eVarL0.X0()) {
            qri.U(new wzg(k(), null, (byte) 2));
        }
        if (q0eVarL0.m()) {
            q0eVarL0.b();
        } else {
            q0eVarL0.a();
        }
    }

    public abstract void d();

    public List e(LinkedHashMap linkedHashMap) {
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(rjk.a(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            linkedHashMap2.put(vbh.E((ceh) entry.getKey()), entry.getValue());
        }
        return i(linkedHashMap2);
    }

    public abstract xzg f();

    public mkg g() {
        throw new v6n(null, 1, null);
    }

    public lsx h(ia8 ia8Var) {
        throw new v6n(null, 1, null);
    }

    public List i(LinkedHashMap linkedHashMap) {
        return y9a.b;
    }

    public final to6 j() {
        mj6 mj6Var = this.a;
        if (mj6Var != null) {
            return mj6Var;
        }
        Intrinsics.l("coroutineScope");
        throw null;
    }

    public final xzg k() {
        xzg xzgVar = this.f;
        if (xzgVar != null) {
            return xzgVar;
        }
        Intrinsics.l("internalTracker");
        throw null;
    }

    public final lsx l() {
        xut xutVar = this.e;
        if (xutVar == null) {
            Intrinsics.l("connectionManager");
            throw null;
        }
        lsx lsxVarC = xutVar.c();
        if (lsxVarC != null) {
            return lsxVarC;
        }
        k530.f("Cannot return a SupportSQLiteOpenHelper since no SupportSQLiteOpenHelper.Factory was configured with Room.");
        return null;
    }

    public final CoroutineContext m() {
        mj6 mj6Var = this.a;
        if (mj6Var != null) {
            return mj6Var.b;
        }
        Intrinsics.l("coroutineScope");
        throw null;
    }

    public Set n() {
        Set setO = o();
        ArrayList arrayList = new ArrayList(jz4.q(10, setO));
        Iterator it = setO.iterator();
        while (it.hasNext()) {
            arrayList.add(vbh.H((Class) it.next()));
        }
        return CollectionsKt.Q0(arrayList);
    }

    public Set o() {
        return jaa.b;
    }

    public LinkedHashMap p() {
        Set<Map.Entry> setEntrySet = q().entrySet();
        int iA = rjk.a(jz4.q(10, setEntrySet));
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
        for (Map.Entry entry : setEntrySet) {
            Class cls = (Class) entry.getKey();
            List list = (List) entry.getValue();
            ceh cehVarH = vbh.H(cls);
            List list2 = list;
            ArrayList arrayList = new ArrayList(jz4.q(10, list2));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(vbh.H((Class) it.next()));
            }
            linkedHashMap.put(cehVarH, arrayList);
        }
        return linkedHashMap;
    }

    public Map q() {
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        return aaaVar;
    }

    public final boolean r() {
        xut xutVar = this.e;
        if (xutVar != null) {
            return xutVar.c() != null;
        }
        Intrinsics.l("connectionManager");
        throw null;
    }

    public final boolean s() {
        return v() && l().L0().X0();
    }

    public final void t() {
        l().L0().f();
        if (s()) {
            return;
        }
        xzg xzgVarK = k();
        xzgVarK.b.m(xzgVarK.f, xzgVarK.g);
    }

    public final void u(ofu ofuVar) {
        ofuVar.getClass();
        xzg xzgVarK = k();
        xzgVarK.b.d(ofuVar);
        synchronized (xzgVarK.i) {
        }
    }

    public final boolean v() {
        xut xutVar = this.e;
        if (xutVar != null) {
            return xutVar.d();
        }
        Intrinsics.l("connectionManager");
        throw null;
    }

    public final Object w(Function0 function0) {
        if (!r()) {
            return khg.x0(this, false, true, new zik(function0, HttpConstants.CR));
        }
        c();
        try {
            Object objInvoke = function0.invoke();
            x();
            return objInvoke;
        } finally {
            t();
        }
    }

    public final void x() {
        l().L0().w();
    }

    public final Object y(boolean z, Function2 function2, yk6 yk6Var) {
        l3j.P(this);
        xut xutVar = this.e;
        if (xutVar != null) {
            return xutVar.h(z, function2, yk6Var);
        }
        Intrinsics.l("connectionManager");
        throw null;
    }
}
