package androidx.work.impl;

import android.content.Context;
import defpackage.a8t;
import defpackage.fe20;
import defpackage.fvt;
import defpackage.fzq;
import defpackage.ia8;
import defpackage.k930;
import defpackage.lsx;
import defpackage.m930;
import defpackage.p3y;
import defpackage.q3y;
import defpackage.r39;
import defpackage.s39;
import defpackage.szr;
import defpackage.t3l;
import defpackage.tin;
import defpackage.x930;
import defpackage.xzg;
import defpackage.z930;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class WorkDatabase_Impl extends WorkDatabase {
    public volatile x930 l;
    public volatile s39 m;
    public volatile z930 n;
    public volatile q3y o;
    public volatile k930 p;
    public volatile m930 q;
    public volatile fzq r;

    @Override // androidx.work.impl.WorkDatabase
    public final fzq A() {
        fzq fzqVar;
        if (this.r != null) {
            return this.r;
        }
        synchronized (this) {
            try {
                if (this.r == null) {
                    this.r = new fzq(this);
                }
                fzqVar = this.r;
            } catch (Throwable th) {
                throw th;
            }
        }
        return fzqVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final q3y B() {
        q3y q3yVar;
        if (this.o != null) {
            return this.o;
        }
        synchronized (this) {
            try {
                if (this.o == null) {
                    q3y q3yVar2 = new q3y();
                    q3yVar2.b = this;
                    q3yVar2.c = new r39(this, false, (byte) 2);
                    q3yVar2.d = new p3y(this, (byte) 0);
                    q3yVar2.e = new p3y(this, (byte) 1);
                    this.o = q3yVar2;
                }
                q3yVar = this.o;
            } catch (Throwable th) {
                throw th;
            }
        }
        return q3yVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final k930 C() {
        k930 k930Var;
        if (this.p != null) {
            return this.p;
        }
        synchronized (this) {
            try {
                if (this.p == null) {
                    this.p = new k930(this);
                }
                k930Var = this.p;
            } catch (Throwable th) {
                throw th;
            }
        }
        return k930Var;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final m930 D() {
        m930 m930Var;
        if (this.q != null) {
            return this.q;
        }
        synchronized (this) {
            try {
                if (this.q == null) {
                    this.q = new m930(this);
                }
                m930Var = this.q;
            } catch (Throwable th) {
                throw th;
            }
        }
        return m930Var;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final x930 E() {
        x930 x930Var;
        if (this.l != null) {
            return this.l;
        }
        synchronized (this) {
            try {
                if (this.l == null) {
                    this.l = new x930(this);
                }
                x930Var = this.l;
            } catch (Throwable th) {
                throw th;
            }
        }
        return x930Var;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final z930 F() {
        z930 z930Var;
        if (this.n != null) {
            return this.n;
        }
        synchronized (this) {
            try {
                if (this.n == null) {
                    this.n = new z930(this);
                }
                z930Var = this.n;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z930Var;
    }

    @Override // defpackage.bvt
    public final xzg f() {
        return new xzg(this, new HashMap(0), new HashMap(0), "Dependency", "WorkSpec", "WorkTag", "SystemIdInfo", "WorkName", "WorkProgress", "Preference");
    }

    @Override // defpackage.bvt
    public final lsx h(ia8 ia8Var) {
        fvt fvtVar = new fvt(ia8Var, new fe20(this, (byte) 3));
        Context context = ia8Var.a;
        context.getClass();
        return ia8Var.c.c(new tin(context, ia8Var.b, fvtVar, false, false));
    }

    @Override // defpackage.bvt
    public final List i(LinkedHashMap linkedHashMap) {
        byte b = 17;
        byte b2 = 18;
        byte b3 = 19;
        return Arrays.asList(new t3l(13, 14, b), new a8t(), new t3l(16, b, b2), new t3l(b, b2, b3), new t3l(b2, b3, (byte) 20), new t3l());
    }

    @Override // defpackage.bvt
    public final Set o() {
        return new HashSet();
    }

    @Override // defpackage.bvt
    public final Map q() {
        HashMap map = new HashMap();
        List list = Collections.EMPTY_LIST;
        map.put(x930.class, list);
        map.put(s39.class, list);
        map.put(z930.class, list);
        map.put(q3y.class, list);
        map.put(k930.class, list);
        map.put(m930.class, list);
        map.put(fzq.class, list);
        map.put(szr.class, list);
        return map;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final s39 z() {
        s39 s39Var;
        if (this.m != null) {
            return this.m;
        }
        synchronized (this) {
            try {
                if (this.m == null) {
                    this.m = new s39(this);
                }
                s39Var = this.m;
            } catch (Throwable th) {
                throw th;
            }
        }
        return s39Var;
    }
}
