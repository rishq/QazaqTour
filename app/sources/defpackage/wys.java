package defpackage;

import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wys {
    public final WeakReference a;
    public final Object b = new Object();
    public final AtomicBoolean c = new AtomicBoolean(false);
    public final AtomicLong d = new AtomicLong(Long.MIN_VALUE);
    public final /* synthetic */ zys e;

    public wys(zys zysVar, uv2 uv2Var) {
        this.e = zysVar;
        this.a = new WeakReference(uv2Var);
    }

    public final void a(LinkedHashMap linkedHashMap, long j, long j2) {
        uv2 uv2Var = (uv2) this.a.get();
        if (uv2Var == null) {
            return;
        }
        synchronized (this.b) {
            if (j2 <= this.d.get()) {
                return;
            }
            this.d.set(j2);
            this.c.set(true);
            b(uv2Var, linkedHashMap, pys.REMOTE, Long.valueOf(j));
            Unit unit = Unit.a;
        }
    }

    public final void b(uv2 uv2Var, Map map, pys pysVar, Long l) {
        try {
            uv2Var.a(map, pysVar);
        } catch (Exception e) {
            this.e.h.error("Exception in subscriber callback: " + e.getMessage());
        }
    }
}
