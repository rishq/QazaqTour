package defpackage;

import android.graphics.Bitmap;
import io.netty.handler.codec.http.HttpHeaders;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class iu3 {
    public final n6t a;
    public final hu3 b;
    public final Date c;
    public final String d;
    public final Date e;
    public final String f;
    public final Date g;
    public final long h;
    public final long i;
    public final String j;
    public final int k;

    public iu3(n6t n6tVar, hu3 hu3Var) {
        int i;
        this.a = n6tVar;
        this.b = hu3Var;
        this.k = -1;
        if (hu3Var != null) {
            this.h = hu3Var.c;
            this.i = hu3Var.d;
            vkf vkfVar = hu3Var.f;
            int size = vkfVar.size();
            for (int i2 = 0; i2 < size; i2++) {
                String strK = vkfVar.k(i2);
                if (c.n(strK, "Date", true)) {
                    String strF = vkfVar.f("Date");
                    this.c = strF != null ? de8.a(strF) : null;
                    this.d = vkfVar.p(i2);
                } else if (c.n(strK, "Expires", true)) {
                    String strF2 = vkfVar.f("Expires");
                    this.g = strF2 != null ? de8.a(strF2) : null;
                } else if (c.n(strK, "Last-Modified", true)) {
                    String strF3 = vkfVar.f("Last-Modified");
                    this.e = strF3 != null ? de8.a(strF3) : null;
                    this.f = vkfVar.p(i2);
                } else if (c.n(strK, HttpHeaders.Names.ETAG, true)) {
                    this.j = vkfVar.p(i2);
                } else if (c.n(strK, HttpHeaders.Names.AGE, true)) {
                    String strP = vkfVar.p(i2);
                    Bitmap.Config[] configArr = i.a;
                    Long lQ0 = StringsKt.q0(strP);
                    if (lQ0 != null) {
                        long jLongValue = lQ0.longValue();
                        i = jLongValue > 2147483647L ? Integer.MAX_VALUE : jLongValue < 0 ? 0 : (int) jLongValue;
                    } else {
                        i = -1;
                    }
                    this.k = i;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00d1  */
    public final ju3 a() {
        long time;
        int i;
        n6t n6tVar = this.a;
        n5g n5gVar = n6tVar.a;
        hu3 hu3Var = this.b;
        if (hu3Var == null) {
            return new ju3(n6tVar, null);
        }
        xvh xvhVar = hu3Var.a;
        if (n5gVar.j && !hu3Var.e) {
            return new ju3(n6tVar, null);
        }
        at3 at3Var = (at3) xvhVar.getValue();
        if (n6tVar.a().b || ((at3) xvhVar.getValue()).b || Intrinsics.f(hu3Var.f.f("Vary"), "*")) {
            return new ju3(n6tVar, null);
        }
        at3 at3VarA = n6tVar.a();
        if (!at3VarA.a) {
            vkf vkfVar = n6tVar.c;
            String str = "If-Modified-Since";
            if (vkfVar.f("If-Modified-Since") == null && vkfVar.f(HttpHeaders.Names.IF_NONE_MATCH) == null) {
                long time2 = this.i;
                Date date = this.c;
                long jMax = date != null ? Math.max(0L, time2 - date.getTime()) : 0L;
                TimeUnit timeUnit = TimeUnit.SECONDS;
                int i2 = this.k;
                if (i2 != -1) {
                    jMax = Math.max(jMax, timeUnit.toMillis(i2));
                }
                long time3 = this.h;
                long jLongValue = jMax + (time2 - time3) + (((Number) yty.a.invoke()).longValue() - time2);
                int i3 = ((at3) xvhVar.getValue()).c;
                Date date2 = this.e;
                if (i3 != -1) {
                    time = timeUnit.toMillis(i3);
                } else {
                    Date date3 = this.g;
                    if (date3 != null) {
                        if (date != null) {
                            time2 = date.getTime();
                        }
                        time = date3.getTime() - time2;
                        if (time <= 0) {
                            time = 0;
                        }
                    } else if (date2 == null || n5gVar.g() != null) {
                        time = 0;
                    } else {
                        if (date != null) {
                            time3 = date.getTime();
                        }
                        long time4 = time3 - date2.getTime();
                        if (time4 > 0) {
                            time = time4 / 10;
                        } else {
                            time = 0;
                        }
                    }
                }
                int i4 = at3VarA.c;
                if (i4 != -1) {
                    time = Math.min(time, timeUnit.toMillis(i4));
                }
                int i5 = at3VarA.i;
                long millis = i5 != -1 ? timeUnit.toMillis(i5) : 0L;
                long millis2 = (at3Var.g || (i = at3VarA.h) == -1) ? 0L : timeUnit.toMillis(i);
                if (!at3Var.a && jLongValue + millis < time + millis2) {
                    return new ju3(null, hu3Var);
                }
                String str2 = this.j;
                if (str2 != null) {
                    str = HttpHeaders.Names.IF_NONE_MATCH;
                } else if (date2 != null) {
                    str2 = this.f;
                    str2.getClass();
                } else {
                    if (date == null) {
                        return new ju3(n6tVar, null);
                    }
                    str2 = this.d;
                    str2.getClass();
                }
                m6t m6tVarB = n6tVar.b();
                m6tVarB.a(str, str2);
                return new ju3(m6tVarB.b(), hu3Var);
            }
        }
        return new ju3(n6tVar, null);
    }
}
