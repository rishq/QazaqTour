package defpackage;

import com.google.android.gms.internal.ads.zzby;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zq30 {
    public final y670 a;

    public zq30(y670 y670Var) {
        this.a = y670Var;
    }

    public final void a() throws zzby {
        try {
            ((zq30) Class.forName("androidx.media3.effect.PreviewingSingleInputVideoGraph$Factory").getConstructor(y670.class).newInstance(this.a)).a();
        } catch (Exception e) {
            if (!(e instanceof zzby)) {
                throw new zzby(e);
            }
        }
    }
}
