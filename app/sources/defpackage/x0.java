package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import ch.qos.logback.classic.Level;
import com.google.ads.mediation.admob.AdMobAdapter;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class x0 implements f3s, sp60 {
    public final /* synthetic */ byte b;
    public Object c;

    public x0(byte b) {
        this.b = b;
        switch (b) {
            case 5:
                this.c = new ArrayDeque(20);
                break;
            case 6:
                this.c = cn1.c(1, 0, null, 6);
                break;
            case 10:
                jgl jglVar = lug.a;
                this.c = new jgl();
                break;
            case 13:
                this.c = new n7w();
                break;
            case 15:
                break;
            case 18:
                this.c = new vd(this, (byte) 28);
                break;
            case 21:
                this.c = new nh40();
                break;
            default:
                ni50 ni50Var = new ni50();
                this.c = ni50Var;
                ni50Var.d.add("B3EEABB8EE11C2BE770B684D95219ECB");
                break;
        }
    }

    public static /* synthetic */ void d1(int i) {
        String str = (i == 1 || i == 2) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 1 || i == 2) ? 2 : 3];
        if (i == 1 || i == 2) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/AbstractReceiverValue";
        } else {
            objArr[0] = "receiverType";
        }
        if (i == 1) {
            objArr[1] = "getType";
        } else if (i != 2) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/AbstractReceiverValue";
        } else {
            objArr[1] = "getOriginal";
        }
        if (i != 1 && i != 2) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i != 1 && i != 2) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public static void y1(StringBuilder sb) {
        sb.delete(0, sb.length());
    }

    public abstract void A1();

    public lpi B1() {
        return qp40.a.a((vd) this.c);
    }

    public abstract void C1(int i, long j);

    public abstract void D();

    public abstract int D1();

    public abstract int F1();

    public abstract int G1();

    public wu30 H1() {
        return ((ln60) this.c).h;
    }

    public abstract void I1();

    public abstract long J1();

    public uj60 K1() {
        uj60 uj60Var = ((ln60) this.c).i;
        ln60.c(uj60Var);
        return uj60Var;
    }

    public abstract long L1();

    public abstract long M1();

    public abstract ci40 N1();

    public synchronized void O1(Object obj, Executor executor) {
        ((HashMap) this.c).put(obj, executor);
    }

    public abstract zm40 P1();

    public qy60 Q1() {
        qy60 qy60Var = ((ln60) this.c).m;
        ln60.c(qy60Var);
        return qy60Var;
    }

    public synchronized void R1(a350 a350Var) {
        for (Map.Entry entry : ((HashMap) this.c).entrySet()) {
            ((Executor) entry.getValue()).execute(new z250(a350Var, entry.getKey(), (byte) 0));
        }
    }

    public void S1() {
        dn60 dn60Var = ((ln60) this.c).k;
        ln60.e(dn60Var);
        dn60Var.S1();
    }

    public abstract boolean T1();

    public abstract boolean U1();

    @Override // defpackage.sp60
    public Context b() {
        return ((ln60) this.c).b;
    }

    public abstract int d();

    public x0 e1(String str, String str2) {
        if (!TextUtils.isEmpty(str2) && str2.contains(",")) {
            zvz.W("Value " + str2 + " contains invalid character ',' (comma). The server will parse it as a list of comma-separated values.");
        }
        ((ni50) this.c).e.putString(str, str2);
        return (no) this;
    }

    public abstract int f();

    public void f1(String str, ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            if (!TextUtils.isEmpty(str2) && str2.contains(",")) {
                zvz.W("Value " + str2 + " contains invalid character ',' (comma). The server will parse it as a list of comma-separated values.");
            }
        }
        ((ni50) this.c).e.putString(str, TextUtils.join(",", arrayList));
    }

    @Override // defpackage.sp60
    public vl8 g() {
        return ((ln60) this.c).o;
    }

    public x0 g1(Bundle bundle) {
        ni50 ni50Var = (ni50) this.c;
        ni50Var.b.putBundle(AdMobAdapter.class.getName(), bundle);
        if (AdMobAdapter.class.equals(AdMobAdapter.class) && bundle.getBoolean("_emulatorLiveAds")) {
            ni50Var.d.remove("B3EEABB8EE11C2BE770B684D95219ECB");
        }
        return (no) this;
    }

    @Override // defpackage.f3s
    public vmh getType() {
        vmh vmhVar = (vmh) this.c;
        if (vmhVar != null) {
            return vmhVar;
        }
        d1(1);
        throw null;
    }

    public abstract int h();

    public n7w h1() {
        n7w n7wVar = (n7w) this.c;
        boolean z = n7wVar.f;
        int[] iArr = n7wVar.b;
        if (!z) {
            int i = n7wVar.e;
            iArr[0] = i;
            int i2 = n7wVar.d;
            iArr[1] = i2;
            iArr[2] = i2;
            iArr[3] = i;
        } else {
            int i3 = n7wVar.d;
            iArr[0] = i3;
            iArr[1] = i3;
            int i4 = n7wVar.e;
            iArr[2] = i4;
            iArr[3] = i4;
        }
        float[] fArr = n7wVar.a;
        if (!z) {
            fArr[0] = Math.max(((1.0f - n7wVar.k) - n7wVar.l) / 2.0f, 0.0f);
            fArr[1] = Math.max(((1.0f - n7wVar.k) - 0.001f) / 2.0f, 0.0f);
            fArr[2] = Math.min(((n7wVar.k + 1.0f) + 0.001f) / 2.0f, 1.0f);
            fArr[3] = Math.min(((n7wVar.k + 1.0f) + n7wVar.l) / 2.0f, 1.0f);
            return n7wVar;
        }
        fArr[0] = 0.0f;
        fArr[1] = Math.min(n7wVar.k, 1.0f);
        fArr[2] = Math.min(n7wVar.k + n7wVar.l, 1.0f);
        fArr[3] = 1.0f;
        return n7wVar;
    }

    @Override // defpackage.sp60
    public qc60 j() {
        qc60 qc60Var = ((ln60) this.c).j;
        ln60.e(qc60Var);
        return qc60Var;
    }

    public x0 j1(TypedArray typedArray) {
        n7w n7wVar = (n7w) this.c;
        if (typedArray.hasValue(3)) {
            n7wVar.n = typedArray.getBoolean(3, n7wVar.n);
        }
        if (typedArray.hasValue(0)) {
            n7wVar.o = typedArray.getBoolean(0, n7wVar.o);
        }
        if (typedArray.hasValue(1)) {
            n7wVar.e = (((int) (Math.min(1.0f, Math.max(0.0f, typedArray.getFloat(1, 0.3f))) * 255.0f)) << 24) | (n7wVar.e & 16777215);
        }
        if (typedArray.hasValue(11)) {
            n7wVar.d = (((int) (Math.min(1.0f, Math.max(0.0f, typedArray.getFloat(11, 1.0f))) * 255.0f)) << 24) | (16777215 & n7wVar.d);
        }
        if (typedArray.hasValue(7)) {
            long j = typedArray.getInt(7, (int) n7wVar.s);
            if (j < 0) {
                k530.l(d6e.i(j, "Given a negative duration: "));
                return null;
            }
            n7wVar.s = j;
        }
        if (typedArray.hasValue(14)) {
            n7wVar.q = typedArray.getInt(14, n7wVar.q);
        }
        if (typedArray.hasValue(15)) {
            long j2 = typedArray.getInt(15, (int) n7wVar.t);
            if (j2 < 0) {
                k530.l(d6e.i(j2, "Given a negative repeat delay: "));
                return null;
            }
            n7wVar.t = j2;
        }
        if (typedArray.hasValue(16)) {
            n7wVar.r = typedArray.getInt(16, n7wVar.r);
        }
        if (typedArray.hasValue(5)) {
            int i = typedArray.getInt(5, n7wVar.c);
            if (i == 1) {
                n7wVar.c = (byte) 1;
            } else if (i == 2) {
                n7wVar.c = (byte) 2;
            } else if (i != 3) {
                n7wVar.c = (byte) 0;
            } else {
                n7wVar.c = (byte) 3;
            }
        }
        if (typedArray.hasValue(17)) {
            if (typedArray.getInt(17, n7wVar.f ? 1 : 0) != 1) {
                n7wVar.f = false;
            } else {
                n7wVar.f = true;
            }
        }
        if (typedArray.hasValue(6)) {
            float f = typedArray.getFloat(6, n7wVar.l);
            if (f < 0.0f) {
                ktg.j("Given invalid dropoff value: ", f);
                return null;
            }
            n7wVar.l = f;
        }
        if (typedArray.hasValue(9)) {
            int dimensionPixelSize = typedArray.getDimensionPixelSize(9, n7wVar.g);
            if (dimensionPixelSize < 0) {
                k530.l(fbu.f(dimensionPixelSize, "Given invalid width: "));
                return null;
            }
            n7wVar.g = dimensionPixelSize;
        }
        if (typedArray.hasValue(8)) {
            int dimensionPixelSize2 = typedArray.getDimensionPixelSize(8, n7wVar.h);
            if (dimensionPixelSize2 < 0) {
                k530.l(fbu.f(dimensionPixelSize2, "Given invalid height: "));
                return null;
            }
            n7wVar.h = dimensionPixelSize2;
        }
        if (typedArray.hasValue(13)) {
            float f2 = typedArray.getFloat(13, n7wVar.k);
            if (f2 < 0.0f) {
                ktg.j("Given invalid intensity value: ", f2);
                return null;
            }
            n7wVar.k = f2;
        }
        if (typedArray.hasValue(19)) {
            float f3 = typedArray.getFloat(19, n7wVar.i);
            if (f3 < 0.0f) {
                ktg.j("Given invalid width ratio: ", f3);
                return null;
            }
            n7wVar.i = f3;
        }
        if (typedArray.hasValue(10)) {
            float f4 = typedArray.getFloat(10, n7wVar.j);
            if (f4 < 0.0f) {
                ktg.j("Given invalid height ratio: ", f4);
                return null;
            }
            n7wVar.j = f4;
        }
        if (typedArray.hasValue(18)) {
            n7wVar.m = typedArray.getFloat(18, n7wVar.m);
        }
        return q1();
    }

    @Override // defpackage.sp60
    public sju k() {
        return ((ln60) this.c).g;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public Object k1(Function1 function1, yk6 yk6Var) {
        fv3 fv3Var;
        m4w m4wVar = (m4w) this.c;
        if (yk6Var instanceof fv3) {
            fv3Var = (fv3) yk6Var;
            int i = fv3Var.j;
            if ((i & Level.ALL_INT) != 0) {
                fv3Var.j = i - Level.ALL_INT;
            } else {
                fv3Var = new fv3(this, yk6Var);
            }
        } else {
            fv3Var = new fv3(this, yk6Var);
        }
        Object objInvoke = fv3Var.h;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i2 = fv3Var.j;
        if (i2 == 0) {
            hzg.W(objInvoke);
            if (!m1().isConnected() && !m4wVar.b().isEmpty()) {
                return CollectionsKt.U(m4wVar.b());
            }
            fv3Var.j = 1;
            objInvoke = function1.invoke(fv3Var);
            if (objInvoke == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objInvoke);
        }
        m4wVar.a(objInvoke);
        return objInvoke;
    }

    public abstract nzh l1(int i, long j, int i2, int i3);

    @Override // defpackage.sp60
    public dn60 m() {
        dn60 dn60Var = ((ln60) this.c).k;
        ln60.e(dn60Var);
        return dn60Var;
    }

    public abstract s0o m1();

    public ucb n1(l9e l9eVar, i9e i9eVar) {
        l9eVar.getClass();
        return new ucb(new eto(new gb1(new y2e((Object) l9eVar, (Object) i9eVar, (byte) 2), null, (byte) 7), new o0p(20, 20, 0, 54), null).e, this, (byte) 15);
    }

    public List o1(mzh mzhVar, int i, long j) {
        jgl jglVar = (jgl) this.c;
        List list = (List) jglVar.b(i);
        if (list != null) {
            return list;
        }
        List listA = mzhVar.a(i);
        int size = listA.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(((znk) listA.get(i2)).S(j));
        }
        jglVar.i(i, arrayList);
        return arrayList;
    }

    public h5g p1() {
        return (h5g) this.c;
    }

    public abstract x0 q1();

    public boolean r1() {
        return ((kxy) this.c) == kxy.Comment;
    }

    public boolean s1() {
        return ((kxy) this.c) == kxy.Doctype;
    }

    public boolean t1() {
        return ((kxy) this.c) == kxy.EOF;
    }

    public String toString() {
        switch (this.b) {
            case 9:
                return getClass().getSimpleName();
            default:
                return super.toString();
        }
    }

    public boolean u1() {
        return ((kxy) this.c) == kxy.EndTag;
    }

    public boolean v1() {
        return ((kxy) this.c) == kxy.StartTag;
    }

    public void w1(gvq gvqVar) {
        ArrayDeque arrayDeque = (ArrayDeque) this.c;
        if (arrayDeque.size() < 20) {
            arrayDeque.offer(gvqVar);
        }
    }

    public abstract Object z1(k1p k1pVar);

    public void x1() {
    }

    public /* synthetic */ x0(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    public x0(View view) {
        this.b = (byte) 19;
        this.c = new WeakReference(view);
    }

    public x0(Set set) {
        this.b = (byte) 20;
        this.c = new HashMap();
        synchronized (this) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                i450 i450Var = (i450) it.next();
                synchronized (this) {
                    O1(i450Var.a, i450Var.b);
                }
            }
        }
    }

    public x0(ln60 ln60Var) {
        this.b = (byte) 22;
        cn1.x(ln60Var);
        this.c = ln60Var;
    }

    public x0(vmh vmhVar) {
        this.b = (byte) 1;
        if (vmhVar != null) {
            this.c = vmhVar;
        } else {
            d1(0);
            throw null;
        }
    }

    public x0(int i) {
        Object obj;
        this.b = (byte) 16;
        oxe oxeVar = oxe.FlyoverFragmentViewModel;
        if ((i & 2) != 0) {
            obj = ji00.b;
        } else {
            obj = ii00.b;
        }
        this.c = obj;
    }
}
