package com.bumptech.glide.integration.okhttp3;

import android.content.Context;
import com.bumptech.glide.a;
import defpackage.bqs;
import defpackage.j3o;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class OkHttpGlideModule {
    public final void a(Context context, a aVar, bqs bqsVar) {
        if (j3o.c == null) {
            synchronized (j3o.class) {
                try {
                    if (j3o.c == null) {
                        j3o.c = new OkHttpClient();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        bqsVar.j(new j3o(j3o.c));
    }
}
