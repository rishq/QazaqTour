package defpackage;

import com.alltrails.model.filter.Filter;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class vzc {
    public final String a;
    public final int b;

    public vzc(String str, int i) {
        str.getClass();
        this.a = str;
        this.b = i;
    }

    public int a() {
        return this.b;
    }

    public String b() {
        return this.a;
    }

    public boolean c(Filter filter) {
        return (filter != null ? filter.getDistanceAway() : null) != null;
    }
}
