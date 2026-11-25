package defpackage;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import ch.qos.logback.core.joran.action.Action;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class em8 implements d98 {
    public final Context b;
    public final ArrayList c;
    public final d98 d;
    public dwc e;
    public q62 f;
    public ya6 g;
    public d98 h;
    public z610 i;
    public z88 j;
    public lzr k;
    public d98 l;

    public em8(Context context, d98 d98Var) {
        this.b = context.getApplicationContext();
        d98Var.getClass();
        this.d = d98Var;
        this.c = new ArrayList();
    }

    public static void b(d98 d98Var, nl8 nl8Var) {
        if (d98Var != null) {
            d98Var.n(nl8Var);
        }
    }

    public final void a(d98 d98Var) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.c;
            if (i >= arrayList.size()) {
                return;
            }
            d98Var.n((nl8) arrayList.get(i));
            i++;
        }
    }

    @Override // defpackage.d98
    public final void close() {
        d98 d98Var = this.l;
        if (d98Var != null) {
            try {
                d98Var.close();
            } finally {
                this.l = null;
            }
        }
    }

    @Override // defpackage.d98
    public final long e(j98 j98Var) {
        d98 d98Var;
        ln1.F(this.l == null);
        Uri uri = j98Var.a;
        String scheme = uri.getScheme();
        String str = va20.a;
        String scheme2 = uri.getScheme();
        boolean zIsEmpty = TextUtils.isEmpty(scheme2);
        Context context = this.b;
        if (zIsEmpty || Objects.equals(scheme2, Action.FILE_ATTRIBUTE)) {
            String path = uri.getPath();
            if (path == null || !path.startsWith("/android_asset/")) {
                if (this.e == null) {
                    dwc dwcVar = new dwc(false);
                    this.e = dwcVar;
                    a(dwcVar);
                }
                d98Var = this.e;
                this.l = d98Var;
            } else {
                if (this.f == null) {
                    q62 q62Var = new q62(context);
                    this.f = q62Var;
                    a(q62Var);
                }
                d98Var = this.f;
                this.l = d98Var;
            }
        } else if ("asset".equals(scheme)) {
            if (this.f == null) {
                q62 q62Var2 = new q62(context);
                this.f = q62Var2;
                a(q62Var2);
            }
            d98Var = this.f;
            this.l = d98Var;
        } else if ("content".equals(scheme)) {
            if (this.g == null) {
                ya6 ya6Var = new ya6(context);
                this.g = ya6Var;
                a(ya6Var);
            }
            d98Var = this.g;
            this.l = d98Var;
        } else {
            boolean zEquals = "rtmp".equals(scheme);
            d98 d98Var2 = this.d;
            if (zEquals) {
                d98Var = this.h;
                if (d98Var == null) {
                    try {
                        d98 d98Var3 = (d98) Class.forName("androidx.media3.datasource.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
                        this.h = d98Var3;
                        a(d98Var3);
                    } catch (ClassNotFoundException unused) {
                        sm30.I("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
                    } catch (Exception e) {
                        rbc.i("Error instantiating RTMP extension", e);
                        return 0L;
                    }
                    d98 d98Var4 = this.h;
                    if (d98Var4 == null) {
                        this.h = d98Var2;
                    } else {
                        d98Var2 = d98Var4;
                    }
                    d98Var = d98Var2;
                }
                this.l = d98Var;
            } else if ("udp".equals(scheme)) {
                if (this.i == null) {
                    z610 z610Var = new z610();
                    this.i = z610Var;
                    a(z610Var);
                }
                d98Var = this.i;
                this.l = d98Var;
            } else if ("data".equals(scheme)) {
                if (this.j == null) {
                    z88 z88Var = new z88(false);
                    this.j = z88Var;
                    a(z88Var);
                }
                d98Var = this.j;
                this.l = d98Var;
            } else if ("rawresource".equals(scheme) || "android.resource".equals(scheme)) {
                if (this.k == null) {
                    lzr lzrVar = new lzr(context);
                    this.k = lzrVar;
                    a(lzrVar);
                }
                d98Var = this.k;
                this.l = d98Var;
            } else {
                this.l = d98Var2;
                d98Var = d98Var2;
            }
        }
        return d98Var.e(j98Var);
    }

    @Override // defpackage.d98
    public final Uri getUri() {
        d98 d98Var = this.l;
        if (d98Var == null) {
            return null;
        }
        return d98Var.getUri();
    }

    @Override // defpackage.d98
    public final Map h() {
        d98 d98Var = this.l;
        return d98Var == null ? Collections.EMPTY_MAP : d98Var.h();
    }

    @Override // defpackage.d98
    public final void n(nl8 nl8Var) {
        nl8Var.getClass();
        this.d.n(nl8Var);
        this.c.add(nl8Var);
        b(this.e, nl8Var);
        b(this.f, nl8Var);
        b(this.g, nl8Var);
        b(this.h, nl8Var);
        b(this.i, nl8Var);
        b(this.j, nl8Var);
        b(this.k, nl8Var);
    }

    @Override // defpackage.s88
    public final int read(byte[] bArr, int i, int i2) {
        d98 d98Var = this.l;
        d98Var.getClass();
        return d98Var.read(bArr, i, i2);
    }
}
