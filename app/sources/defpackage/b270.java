package defpackage;

import android.util.Pair;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class b270 extends LinkedHashMap {
    public final /* synthetic */ a470 b;

    public b270(a470 a470Var) {
        this.b = a470Var;
    }

    @Override // java.util.LinkedHashMap
    public final boolean removeEldestEntry(Map.Entry entry) {
        synchronized (this.b) {
            try {
                int size = size();
                a470 a470Var = this.b;
                if (size <= a470Var.a) {
                    return false;
                }
                a470Var.f.add(new Pair((String) entry.getKey(), ((h370) entry.getValue()).b));
                return size() > this.b.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
