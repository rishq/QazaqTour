package defpackage;

import android.os.DeadObjectException;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseIntArray;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.UnsupportedApiCallException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class hn30 implements l1f, m1f {
    public final qh1 c;
    public final ti1 d;
    public final ym30 e;
    public final int h;
    public final xn30 i;
    public boolean j;
    public final /* synthetic */ o1f n;
    public final LinkedList b = new LinkedList();
    public final HashSet f = new HashSet();
    public final HashMap g = new HashMap();
    public final ArrayList k = new ArrayList();
    public ConnectionResult l = null;
    public int m = 0;

    public hn30(o1f o1fVar, k1f k1fVar) {
        this.n = o1fVar;
        ap30 ap30Var = o1fVar.o;
        qh1 qh1VarZaf = k1fVar.zaf(ap30Var.getLooper(), this);
        this.c = qh1VarZaf;
        this.d = k1fVar.getApiKey();
        this.e = new ym30();
        this.h = k1fVar.zab();
        if (qh1VarZaf.requiresSignIn()) {
            this.i = k1fVar.zac(o1fVar.f, ap30Var);
        } else {
            this.i = null;
        }
    }

    public final void a() {
        qh1 qh1Var = this.c;
        o1f o1fVar = this.n;
        cn1.s(o1fVar.o);
        this.l = null;
        j(ConnectionResult.g);
        if (this.j) {
            ap30 ap30Var = o1fVar.o;
            ti1 ti1Var = this.d;
            ap30Var.removeMessages(11, ti1Var);
            o1fVar.o.removeMessages(9, ti1Var);
            this.j = false;
        }
        Iterator it = this.g.values().iterator();
        while (it.hasNext()) {
            try {
                ((tn30) it.next()).a.a(qh1Var, new hey());
            } catch (DeadObjectException unused) {
                g0(3);
                qh1Var.disconnect("DeadObjectException thrown while calling register listener method.");
            } catch (RemoteException e) {
                e = e;
                Log.e("GoogleApiManager", "Failed to register listener on re-connection.", e);
                it.remove();
            } catch (RuntimeException e2) {
                e = e2;
                Log.e("GoogleApiManager", "Failed to register listener on re-connection.", e);
                it.remove();
            }
        }
        d();
        h();
    }

    public final void b(int i) {
        cn1.s(this.n.o);
        this.l = null;
        this.j = true;
        this.e.e(i, this.c.getLastDisconnectMessage());
        ti1 ti1Var = this.d;
        o1f o1fVar = this.n;
        ap30 ap30Var = o1fVar.o;
        ap30Var.sendMessageDelayed(Message.obtain(ap30Var, 9, ti1Var), 5000L);
        ap30 ap30Var2 = o1fVar.o;
        ap30Var2.sendMessageDelayed(Message.obtain(ap30Var2, 11, ti1Var), 120000L);
        SparseIntArray sparseIntArray = (SparseIntArray) o1fVar.h.c;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
        Iterator it = this.g.values().iterator();
        while (it.hasNext()) {
            ((tn30) it.next()).c.run();
        }
    }

    public final boolean c(ConnectionResult connectionResult) {
        synchronized (o1f.s) {
            try {
                o1f o1fVar = this.n;
                if (o1fVar.l == null || !o1fVar.m.contains(this.d)) {
                    return false;
                }
                o1fVar.l.l(connectionResult, this.h);
                o1fVar.g.zae(o1fVar.f, connectionResult, true);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d() {
        LinkedList linkedList = this.b;
        ArrayList arrayList = new ArrayList(linkedList);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            po30 po30Var = (po30) arrayList.get(i);
            if (!this.c.isConnected()) {
                return;
            }
            if (e(po30Var)) {
                linkedList.remove(po30Var);
            }
        }
    }

    public final boolean e(po30 po30Var) {
        if (!(po30Var instanceof pn30)) {
            ym30 ym30Var = this.e;
            qh1 qh1Var = this.c;
            po30Var.c(ym30Var, qh1Var.requiresSignIn());
            try {
                po30Var.d(this);
                return true;
            } catch (DeadObjectException unused) {
                g0(1);
                qh1Var.disconnect("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        pn30 pn30Var = (pn30) po30Var;
        Feature[] featureArrF = pn30Var.f(this);
        Feature feature = null;
        if (featureArrF != null && featureArrF.length != 0) {
            Feature[] availableFeatures = this.c.getAvailableFeatures();
            if (availableFeatures == null) {
                availableFeatures = new Feature[0];
            }
            j52 j52Var = new j52(availableFeatures.length);
            for (Feature feature2 : availableFeatures) {
                j52Var.put(feature2.b, Long.valueOf(feature2.Z()));
            }
            for (Feature feature3 : featureArrF) {
                Long l = (Long) j52Var.get(feature3.b);
                if (l == null || l.longValue() < feature3.Z()) {
                    feature = feature3;
                    break;
                }
            }
        }
        if (feature == null) {
            ym30 ym30Var2 = this.e;
            qh1 qh1Var2 = this.c;
            po30Var.c(ym30Var2, qh1Var2.requiresSignIn());
            try {
                po30Var.d(this);
                return true;
            } catch (DeadObjectException unused2) {
                g0(1);
                qh1Var2.disconnect("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        String name = this.c.getClass().getName();
        String str = feature.b;
        long jZ = feature.Z();
        StringBuilder sb = new StringBuilder(name.length() + 53 + String.valueOf(str).length() + 2 + String.valueOf(jZ).length() + 2);
        rr4.B(sb, name, " could not execute call because it requires feature (", str, ", ");
        sb.append(jZ);
        sb.append(").");
        Log.w("GoogleApiManager", sb.toString());
        o1f o1fVar = this.n;
        if (!o1fVar.p || !pn30Var.g(this)) {
            pn30Var.b(new UnsupportedApiCallException(feature));
            return true;
        }
        int iH = pn30Var.h(this);
        in30 in30Var = new in30(this.d, feature);
        ArrayList arrayList = this.k;
        int iIndexOf = arrayList.indexOf(in30Var);
        if (iIndexOf >= 0) {
            in30 in30Var2 = (in30) arrayList.get(iIndexOf);
            o1fVar.o.removeMessages(15, in30Var2);
            o1fVar.o.sendMessageDelayed(Message.obtain(o1fVar.o, 15, in30Var2), 5000L);
        } else {
            arrayList.add(in30Var);
            o1fVar.o.sendMessageDelayed(Message.obtain(o1fVar.o, 15, in30Var), 5000L);
            o1fVar.o.sendMessageDelayed(Message.obtain(o1fVar.o, 16, in30Var), 120000L);
            ConnectionResult connectionResult = new ConnectionResult(1, 2, null, null, Integer.valueOf(iH));
            if (c(connectionResult)) {
                String str2 = feature.b;
                long jZ2 = feature.Z();
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 61 + String.valueOf(jZ2).length());
                cy3.s(sb2, "A dialog should be displayed for missing feature: ", str2, ", version: ");
                sb2.append(jZ2);
                Log.w("GoogleApiManager", sb2.toString());
            } else {
                if (o1fVar.g.zad(o1fVar.f, connectionResult, this.h)) {
                    String str3 = feature.b;
                    long jZ3 = feature.Z();
                    StringBuilder sb3 = new StringBuilder(String.valueOf(str3).length() + 55 + String.valueOf(jZ3).length());
                    cy3.s(sb3, "Notification displayed for missing feature: ", str3, ", version: ");
                    sb3.append(jZ3);
                    Log.w("GoogleApiManager", sb3.toString());
                }
            }
        }
        return false;
    }

    public final void f(Status status, Exception exc, boolean z) {
        cn1.s(this.n.o);
        if ((status == null) == (exc == null)) {
            k530.l("Status XOR exception should be null");
            return;
        }
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            po30 po30Var = (po30) it.next();
            if (!z || po30Var.a == 2) {
                if (status != null) {
                    po30Var.a(status);
                } else {
                    po30Var.b(exc);
                }
                it.remove();
            }
        }
    }

    public final void g(Status status) {
        cn1.s(this.n.o);
        f(status, null, false);
    }

    @Override // defpackage.l06
    public final void g0(int i) {
        o1f o1fVar = this.n;
        if (Looper.myLooper() == o1fVar.o.getLooper()) {
            b(i);
        } else {
            o1fVar.o.post(new xw3((Object) this, i, (byte) 4));
        }
    }

    public final void h() {
        o1f o1fVar = this.n;
        ap30 ap30Var = o1fVar.o;
        ti1 ti1Var = this.d;
        ap30Var.removeMessages(12, ti1Var);
        ap30 ap30Var2 = o1fVar.o;
        ap30Var2.sendMessageDelayed(ap30Var2.obtainMessage(12, ti1Var), o1fVar.b);
    }

    public final boolean i(boolean z) {
        cn1.s(this.n.o);
        qh1 qh1Var = this.c;
        if (!qh1Var.isConnected() || !this.g.isEmpty()) {
            return false;
        }
        if (!this.e.c()) {
            qh1Var.disconnect("Timing out service connection.");
            return true;
        }
        if (!z) {
            return false;
        }
        h();
        return false;
    }

    @Override // defpackage.l06
    public final void i1() {
        o1f o1fVar = this.n;
        if (Looper.myLooper() == o1fVar.o.getLooper()) {
            a();
        } else {
            o1fVar.o.post(new vd(this, (byte) 25));
        }
    }

    public final void j(ConnectionResult connectionResult) {
        HashSet hashSet = this.f;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((xo30) it.next()).c(this.d, connectionResult, al6.o0(connectionResult, ConnectionResult.g) ? this.c.getEndpointPackageName() : null);
        }
        hashSet.clear();
    }

    public final void k(ConnectionResult connectionResult) {
        cn1.s(this.n.o);
        qh1 qh1Var = this.c;
        String name = qh1Var.getClass().getName();
        String strValueOf = String.valueOf(connectionResult);
        qh1Var.disconnect(rr4.r(new StringBuilder(name.length() + 25 + strValueOf.length()), "onSignInFailed for ", name, " with ", strValueOf));
        l(connectionResult, null);
    }

    public final void l(ConnectionResult connectionResult, RuntimeException runtimeException) {
        o1f o1fVar = this.n;
        cn1.s(o1fVar.o);
        xn30 xn30Var = this.i;
        if (xn30Var != null) {
            xn30Var.b4();
        }
        cn1.s(this.n.o);
        this.l = null;
        SparseIntArray sparseIntArray = (SparseIntArray) o1fVar.h.c;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
        j(connectionResult);
        if ((this.c instanceof hp30) && connectionResult.c != 24) {
            o1fVar.c = true;
            ap30 ap30Var = o1fVar.o;
            ap30Var.sendMessageDelayed(ap30Var.obtainMessage(19), 300000L);
        }
        int i = connectionResult.c;
        if (i == 4) {
            g(o1f.r);
            return;
        }
        if (i == 25) {
            g(o1f.c(this.d, connectionResult));
            return;
        }
        LinkedList linkedList = this.b;
        if (linkedList.isEmpty()) {
            this.l = connectionResult;
            return;
        }
        if (runtimeException != null) {
            cn1.s(o1fVar.o);
            f(null, runtimeException, false);
            return;
        }
        boolean z = o1fVar.p;
        ti1 ti1Var = this.d;
        if (!z) {
            g(o1f.c(ti1Var, connectionResult));
            return;
        }
        f(o1f.c(ti1Var, connectionResult), null, true);
        if (linkedList.isEmpty() || c(connectionResult)) {
            return;
        }
        if (o1fVar.g.zad(o1fVar.f, connectionResult, this.h)) {
            return;
        }
        if (connectionResult.c == 18) {
            this.j = true;
        }
        if (!this.j) {
            g(o1f.c(ti1Var, connectionResult));
        } else {
            ap30 ap30Var2 = o1fVar.o;
            ap30Var2.sendMessageDelayed(Message.obtain(ap30Var2, 9, ti1Var), 5000L);
        }
    }

    @Override // defpackage.s4o
    public final void l0(ConnectionResult connectionResult) {
        l(connectionResult, null);
    }

    public final void m(po30 po30Var) {
        cn1.s(this.n.o);
        boolean zIsConnected = this.c.isConnected();
        LinkedList linkedList = this.b;
        if (zIsConnected) {
            if (e(po30Var)) {
                h();
                return;
            } else {
                linkedList.add(po30Var);
                return;
            }
        }
        linkedList.add(po30Var);
        ConnectionResult connectionResult = this.l;
        if (connectionResult == null || connectionResult.c == 0 || connectionResult.d == null) {
            o();
        } else {
            l(connectionResult, null);
        }
    }

    public final void n() {
        cn1.s(this.n.o);
        g(o1f.q);
        this.e.d();
        for (rpi rpiVar : (rpi[]) this.g.keySet().toArray(new rpi[0])) {
            m(new jo30(rpiVar, new hey()));
        }
        j(new ConnectionResult(4, null, null));
        qh1 qh1Var = this.c;
        if (qh1Var.isConnected()) {
            qh1Var.onUserSignOut(new gfz((Object) this, (byte) 5));
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void o() {
        o1f o1fVar = this.n;
        cn1.s(o1fVar.o);
        qh1 qh1Var = this.c;
        if (qh1Var.isConnected() || qh1Var.isConnecting()) {
            return;
        }
        try {
            int iR = o1fVar.h.R(o1fVar.f, qh1Var);
            if (iR == 0) {
                d9b d9bVar = new d9b(o1fVar, qh1Var, this.d);
                if (qh1Var.requiresSignIn()) {
                    xn30 xn30Var = this.i;
                    cn1.x(xn30Var);
                    xn30Var.a4(d9bVar);
                }
                try {
                    qh1Var.connect(d9bVar);
                    return;
                } catch (SecurityException e) {
                    l(new ConnectionResult(10, null, null), e);
                    return;
                }
            }
            ConnectionResult connectionResult = new ConnectionResult(iR, null, null);
            String name = qh1Var.getClass().getName();
            String string = connectionResult.toString();
            StringBuilder sb = new StringBuilder(name.length() + 35 + string.length());
            sb.append("The service for ");
            sb.append(name);
            sb.append(" is not available: ");
            sb.append(string);
            Log.w("GoogleApiManager", sb.toString());
            l(connectionResult, null);
        } catch (IllegalStateException e2) {
            l(new ConnectionResult(10, null, null), e2);
        }
    }
}
