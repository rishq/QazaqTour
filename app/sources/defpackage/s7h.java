package defpackage;

import java.util.ArrayList;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class s7h implements cig {
    public static final /* synthetic */ long c;
    public static final /* synthetic */ long d;
    public static final /* synthetic */ long e;
    private volatile /* synthetic */ Object _exceptionsHolder$volatile;
    private volatile /* synthetic */ int _isCompleting$volatile = 0;
    private volatile /* synthetic */ Object _rootCause$volatile;
    public final z4n b;

    static {
        Unsafe unsafe = rp.a;
        d = unsafe.objectFieldOffset(s7h.class.getDeclaredField("_isCompleting$volatile"));
        e = unsafe.objectFieldOffset(s7h.class.getDeclaredField("_rootCause$volatile"));
        c = unsafe.objectFieldOffset(s7h.class.getDeclaredField("_exceptionsHolder$volatile"));
    }

    public s7h(z4n z4nVar, Throwable th) {
        this.b = z4nVar;
        this._rootCause$volatile = th;
    }

    public final void a(Throwable th) {
        Throwable thB = b();
        if (thB == null) {
            rp.a.putObjectVolatile(this, e, th);
            return;
        }
        if (th == thB) {
            return;
        }
        Unsafe unsafe = rp.a;
        long j = c;
        Object objectVolatile = unsafe.getObjectVolatile(this, j);
        if (objectVolatile == null) {
            unsafe.putObjectVolatile(this, j, th);
            return;
        }
        if (!(objectVolatile instanceof Throwable)) {
            if (objectVolatile instanceof ArrayList) {
                ((ArrayList) objectVolatile).add(th);
                return;
            } else {
                lr6.i(objectVolatile, "State is ");
                return;
            }
        }
        if (th == objectVolatile) {
            return;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(objectVolatile);
        arrayList.add(th);
        unsafe.putObjectVolatile(this, j, arrayList);
    }

    public final Throwable b() {
        return (Throwable) rp.a.getObjectVolatile(this, e);
    }

    public final boolean c() {
        return b() != null;
    }

    public final boolean d() {
        return rp.a.getIntVolatile(this, d) == 1;
    }

    public final ArrayList e(Throwable th) {
        ArrayList arrayList;
        Unsafe unsafe = rp.a;
        long j = c;
        Object objectVolatile = unsafe.getObjectVolatile(this, j);
        if (objectVolatile == null) {
            arrayList = new ArrayList(4);
        } else if (objectVolatile instanceof Throwable) {
            ArrayList arrayList2 = new ArrayList(4);
            arrayList2.add(objectVolatile);
            arrayList = arrayList2;
        } else {
            if (!(objectVolatile instanceof ArrayList)) {
                lr6.i(objectVolatile, "State is ");
                return null;
            }
            arrayList = (ArrayList) objectVolatile;
        }
        Throwable thB = b();
        if (thB != null) {
            arrayList.add(0, thB);
        }
        if (th != null && !th.equals(thB)) {
            arrayList.add(th);
        }
        unsafe.putObjectVolatile(this, j, al6.p);
        return arrayList;
    }

    @Override // defpackage.cig
    public final z4n getList() {
        return this.b;
    }

    @Override // defpackage.cig
    public final boolean isActive() {
        return b() == null;
    }

    public final String toString() {
        return "Finishing[cancelling=" + c() + ", completing=" + d() + ", rootCause=" + b() + ", exceptions=" + rp.a.getObjectVolatile(this, c) + ", list=" + this.b + ']';
    }
}
