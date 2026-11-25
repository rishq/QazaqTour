package defpackage;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Pair;
import android.util.SparseArray;
import ch.qos.logback.core.spi.ComponentTracker;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class uj60 extends vp60 {
    public static final Pair C = new Pair("", 0L);
    public final kk60 A;
    public final gi40 B;
    public SharedPreferences e;
    public final Object f;
    public SharedPreferences g;
    public n35 h;
    public final kk60 i;
    public final rc2 j;
    public String k;
    public boolean l;
    public long m;
    public final kk60 n;
    public final lml o;
    public final rc2 p;
    public final gi40 q;
    public final lml r;
    public final kk60 s;
    public final kk60 t;
    public boolean u;
    public final lml v;
    public final lml w;
    public final kk60 x;
    public final rc2 y;
    public final rc2 z;

    public uj60(ln60 ln60Var) {
        super(ln60Var);
        this.f = new Object();
        this.n = new kk60(this, "session_timeout", ComponentTracker.DEFAULT_TIMEOUT);
        this.o = new lml(this, "start_new_session", true);
        this.s = new kk60(this, "last_pause_time", 0L);
        this.t = new kk60(this, "session_id", 0L);
        this.p = new rc2(this, "non_personalized_ads");
        this.q = new gi40(this, "last_received_uri_timestamps_by_source");
        this.r = new lml(this, "allow_remote_dynamite", false);
        this.i = new kk60(this, "first_open_time", 0L);
        new kk60(this, "app_install_time", 0L);
        this.j = new rc2(this, "app_instance_id");
        this.v = new lml(this, "app_backgrounded", false);
        this.w = new lml(this, "deep_link_retrieval_complete", false);
        this.x = new kk60(this, "deep_link_retrieval_attempts", 0L);
        this.y = new rc2(this, "firebase_feature_rollouts");
        this.z = new rc2(this, "deferred_attribution_cache");
        this.A = new kk60(this, "deferred_attribution_cache_timestamp", 0L);
        this.B = new gi40(this, "default_event_parameters");
    }

    @Override // defpackage.vp60
    public final boolean X1() {
        return true;
    }

    public final void Y1(SparseArray sparseArray) {
        int[] iArr = new int[sparseArray.size()];
        long[] jArr = new long[sparseArray.size()];
        for (int i = 0; i < sparseArray.size(); i++) {
            iArr[i] = sparseArray.keyAt(i);
            jArr[i] = ((Long) sparseArray.valueAt(i)).longValue();
        }
        Bundle bundle = new Bundle();
        bundle.putIntArray("uriSources", iArr);
        bundle.putLongArray("uriTimestamps", jArr);
        this.q.n(bundle);
    }

    public final boolean Z1(long j) {
        return j - this.n.a() > this.s.a();
    }

    public final void a2(boolean z) {
        S1();
        j().p.a(Boolean.valueOf(z), "App measurement setting deferred collection");
        SharedPreferences.Editor editorEdit = c2().edit();
        editorEdit.putBoolean("deferred_analytics_collection", z);
        editorEdit.apply();
    }

    public final SharedPreferences b2() {
        SharedPreferences sharedPreferences;
        S1();
        V1();
        SharedPreferences sharedPreferences2 = this.g;
        if (sharedPreferences2 != null) {
            return sharedPreferences2;
        }
        synchronized (this.f) {
            try {
                sharedPreferences = this.g;
                if (sharedPreferences == null) {
                    String str = ((ln60) this.c).b.getPackageName() + "_preferences";
                    j().p.a(str, "Default prefs file");
                    sharedPreferences = ((ln60) this.c).b.getSharedPreferences(str, 0);
                    this.g = sharedPreferences;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return sharedPreferences;
    }

    public final SharedPreferences c2() {
        S1();
        V1();
        cn1.x(this.e);
        return this.e;
    }

    public final SparseArray d2() {
        Bundle bundleD = this.q.d();
        int[] intArray = bundleD.getIntArray("uriSources");
        long[] longArray = bundleD.getLongArray("uriTimestamps");
        if (intArray == null || longArray == null) {
            return new SparseArray();
        }
        if (intArray.length != longArray.length) {
            j().h.b("Trigger URI source and timestamp array lengths do not match");
            return new SparseArray();
        }
        SparseArray sparseArray = new SparseArray();
        for (int i = 0; i < intArray.length; i++) {
            sparseArray.put(intArray[i], Long.valueOf(longArray[i]));
        }
        return sparseArray;
    }

    public final zp60 e2() {
        S1();
        return zp60.d(c2().getInt("consent_source", 100), c2().getString("consent_settings", "G1"));
    }
}
