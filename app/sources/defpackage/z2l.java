package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class z2l {
    public static final CopyOnWriteArraySet d = new CopyOnWriteArraySet();
    public final String a;
    public final String b;
    public final List c;

    public z2l(String str, String str2, List list) {
        this.a = str;
        this.b = str2;
        this.c = list;
    }

    public static final CopyOnWriteArraySet a() {
        if (qp6.a.contains(z2l.class)) {
            return null;
        }
        try {
            return d;
        } catch (Throwable th) {
            qp6.a(z2l.class, th);
            return null;
        }
    }

    public final ArrayList b() {
        if (qp6.a.contains(this)) {
            return null;
        }
        try {
            return new ArrayList(this.c);
        } catch (Throwable th) {
            qp6.a(this, th);
            return null;
        }
    }

    public final String c() {
        if (qp6.a.contains(this)) {
            return null;
        }
        try {
            return this.a;
        } catch (Throwable th) {
            qp6.a(this, th);
            return null;
        }
    }
}
