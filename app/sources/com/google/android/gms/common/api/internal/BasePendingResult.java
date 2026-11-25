package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import defpackage.cn1;
import defpackage.dxs;
import defpackage.ep30;
import defpackage.ict;
import defpackage.jn30;
import defpackage.mup;
import defpackage.n1f;
import defpackage.y91;
import defpackage.z53;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class BasePendingResult<R extends ict> {
    public static final y91 k = new y91(6);
    public ict f;
    public Status g;
    public volatile boolean h;
    public boolean i;
    private ep30 resultGuardian;
    public final Object b = new Object();
    public final CountDownLatch c = new CountDownLatch(1);
    public final ArrayList d = new ArrayList();
    public final AtomicReference e = new AtomicReference();
    public boolean j = false;

    public BasePendingResult(n1f n1fVar) {
        new z53(n1fVar != null ? ((jn30) n1fVar).b.getLooper() : Looper.getMainLooper(), (byte) 0);
        new WeakReference(n1fVar);
    }

    public static void g(ict ictVar) {
        if (ictVar instanceof dxs) {
            try {
                ((dxs) ictVar).release();
            } catch (RuntimeException e) {
                Log.w("BasePendingResult", "Unable to release ".concat(String.valueOf(ictVar)), e);
            }
        }
    }

    public final void a(mup mupVar) {
        synchronized (this.b) {
            try {
                if (d()) {
                    mupVar.a(this.g);
                } else {
                    this.d.add(mupVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c(Status status) {
        synchronized (this.b) {
            try {
                if (!d()) {
                    j(b(status));
                    this.i = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean d() {
        return this.c.getCount() == 0;
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final void j(ict ictVar) {
        synchronized (this.b) {
            try {
                if (this.i) {
                    g(ictVar);
                    return;
                }
                d();
                cn1.z("Results have already been set", !d());
                cn1.z("Result has already been consumed", !this.h);
                f(ictVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void f(ict ictVar) {
        this.f = ictVar;
        this.g = ictVar.getStatus();
        this.c.countDown();
        if (this.f instanceof dxs) {
            this.resultGuardian = new ep30(this);
        }
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((mup) arrayList.get(i)).a(this.g);
        }
        arrayList.clear();
    }

    public /* bridge */ /* synthetic */ ict b(Status status) {
        return status;
    }
}
