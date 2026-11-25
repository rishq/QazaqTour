package defpackage;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class lo40 implements s540 {
    public final Context b;
    public final Object c;
    public final String d;
    public boolean e;

    public lo40(Context context, String str) {
        this.b = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        this.d = str;
        this.e = false;
        this.c = new Object();
    }

    @Override // defpackage.s540
    public final void H(r540 r540Var) {
        a(r540Var.j);
    }

    public final void a(boolean z) {
        g470 g470Var = g470.A;
        if (g470Var.w.h(this.b)) {
            synchronized (this.c) {
                try {
                    if (this.e == z) {
                        return;
                    }
                    this.e = z;
                    if (TextUtils.isEmpty(this.d)) {
                        return;
                    }
                    boolean z2 = this.e;
                    qo40 qo40Var = g470Var.w;
                    if (z2) {
                        Context context = this.b;
                        String str = this.d;
                        if (qo40Var.h(context)) {
                            qo40Var.m(context, str, "beginAdUnitExposure");
                        }
                    } else {
                        Context context2 = this.b;
                        String str2 = this.d;
                        if (qo40Var.h(context2)) {
                            qo40Var.m(context2, str2, "endAdUnitExposure");
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
