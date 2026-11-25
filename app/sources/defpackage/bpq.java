package defpackage;

import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class bpq implements kpq {
    public static final bpq a = new bpq();

    @Override // defpackage.kpq
    public final int a() {
        return R.drawable.poi_pin_monument;
    }

    @Override // defpackage.kpq
    public final int b() {
        return R.drawable.poi_pin_monument_medium;
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof bpq);
    }

    public final int hashCode() {
        return -777502445;
    }

    public final String toString() {
        return "Monument";
    }
}
