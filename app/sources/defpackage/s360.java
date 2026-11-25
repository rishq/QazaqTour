package defpackage;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import ch.qos.logback.core.joran.action.Action;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class s360 implements uy50 {
    public final Context b;
    public final ArrayList c = new ArrayList();
    public final e860 d;
    public f960 e;
    public zt50 f;
    public fx50 g;
    public uy50 h;
    public cg60 i;
    public gx50 j;
    public fx50 k;
    public uy50 l;

    public s360(Context context, e860 e860Var) {
        this.b = context.getApplicationContext();
        this.d = e860Var;
    }

    public static final void e(uy50 uy50Var, qe60 qe60Var) {
        if (uy50Var != null) {
            uy50Var.b(qe60Var);
        }
    }

    public final void a(uy50 uy50Var) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.c;
            if (i >= arrayList.size()) {
                return;
            }
            uy50Var.b((qe60) arrayList.get(i));
            i++;
        }
    }

    @Override // defpackage.uy50
    public final void b(qe60 qe60Var) {
        qe60Var.getClass();
        this.d.b(qe60Var);
        this.c.add(qe60Var);
        e(this.e, qe60Var);
        e(this.f, qe60Var);
        e(this.g, qe60Var);
        e(this.h, qe60Var);
        e(this.i, qe60Var);
        e(this.j, qe60Var);
        e(this.k, qe60Var);
    }

    @Override // defpackage.uy50
    public final Map c() {
        uy50 uy50Var = this.l;
        return uy50Var == null ? Collections.EMPTY_MAP : uy50Var.c();
    }

    @Override // defpackage.uy50
    public final Uri i() {
        uy50 uy50Var = this.l;
        if (uy50Var == null) {
            return null;
        }
        return uy50Var.i();
    }

    @Override // defpackage.uy50
    public final void k() {
        uy50 uy50Var = this.l;
        if (uy50Var != null) {
            try {
                uy50Var.k();
            } finally {
                this.l = null;
            }
        }
    }

    @Override // defpackage.qt60
    public final int s(byte[] bArr, int i, int i2) {
        uy50 uy50Var = this.l;
        uy50Var.getClass();
        return uy50Var.s(bArr, i, i2);
    }

    @Override // defpackage.uy50
    public final long t(s160 s160Var) {
        uy50 uy50Var;
        i150.f(this.l == null);
        Uri uri = s160Var.a;
        String scheme = uri.getScheme();
        int i = vi50.a;
        String scheme2 = uri.getScheme();
        boolean zIsEmpty = TextUtils.isEmpty(scheme2);
        Context context = this.b;
        if (zIsEmpty || Action.FILE_ATTRIBUTE.equals(scheme2)) {
            String path = uri.getPath();
            if (path == null || !path.startsWith("/android_asset/")) {
                if (this.e == null) {
                    f960 f960Var = new f960(false);
                    this.e = f960Var;
                    a(f960Var);
                }
                uy50Var = this.e;
                this.l = uy50Var;
            } else {
                if (this.f == null) {
                    zt50 zt50Var = new zt50(context);
                    this.f = zt50Var;
                    a(zt50Var);
                }
                uy50Var = this.f;
                this.l = uy50Var;
            }
        } else if ("asset".equals(scheme)) {
            if (this.f == null) {
                zt50 zt50Var2 = new zt50(context);
                this.f = zt50Var2;
                a(zt50Var2);
            }
            uy50Var = this.f;
            this.l = uy50Var;
        } else if ("content".equals(scheme)) {
            if (this.g == null) {
                fx50 fx50Var = new fx50(context, (byte) 0);
                this.g = fx50Var;
                a(fx50Var);
            }
            uy50Var = this.g;
            this.l = uy50Var;
        } else {
            boolean zEquals = "rtmp".equals(scheme);
            e860 e860Var = this.d;
            if (zEquals) {
                uy50Var = this.h;
                if (uy50Var == null) {
                    try {
                        uy50 uy50Var2 = (uy50) Class.forName("androidx.media3.datasource.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
                        this.h = uy50Var2;
                        a(uy50Var2);
                    } catch (ClassNotFoundException unused) {
                        uwm.T("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
                    } catch (Exception e) {
                        rbc.i("Error instantiating RTMP extension", e);
                        return 0L;
                    }
                    uy50Var = this.h;
                    if (uy50Var == null) {
                        this.h = e860Var;
                        uy50Var = e860Var;
                    }
                }
                this.l = uy50Var;
            } else if ("udp".equals(scheme)) {
                if (this.i == null) {
                    cg60 cg60Var = new cg60();
                    this.i = cg60Var;
                    a(cg60Var);
                }
                uy50Var = this.i;
                this.l = uy50Var;
            } else if ("data".equals(scheme)) {
                if (this.j == null) {
                    gx50 gx50Var = new gx50(false);
                    this.j = gx50Var;
                    a(gx50Var);
                }
                uy50Var = this.j;
                this.l = uy50Var;
            } else if ("rawresource".equals(scheme) || "android.resource".equals(scheme)) {
                if (this.k == null) {
                    fx50 fx50Var2 = new fx50(context, (byte) 1);
                    this.k = fx50Var2;
                    a(fx50Var2);
                }
                uy50Var = this.k;
                this.l = uy50Var;
            } else {
                this.l = e860Var;
                uy50Var = e860Var;
            }
        }
        return uy50Var.t(s160Var);
    }
}
