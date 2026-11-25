package defpackage;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.client.zzr;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ik50 implements nm50 {
    public final zzr a;
    public final String b;
    public final boolean c;
    public final String d;
    public final float e;
    public final int f;
    public final int g;
    public final String h;
    public final boolean i;

    public ik50(zzr zzrVar, String str, boolean z, String str2, float f, int i, int i2, String str3, boolean z2) {
        cn1.y(zzrVar, "the adSize must not be null");
        this.a = zzrVar;
        this.b = str;
        this.c = z;
        this.d = str2;
        this.e = f;
        this.f = i;
        this.g = i2;
        this.h = str3;
        this.i = z2;
    }

    @Override // defpackage.nm50
    public final /* synthetic */ void a(Object obj) {
        b(((k050) obj).b);
    }

    public final void b(Bundle bundle) {
        zzr zzrVar = this.a;
        int i = zzrVar.f;
        boolean z = zzrVar.p;
        int i2 = zzrVar.c;
        iq50.f(bundle, "smart_w", "full", i == -1);
        iq50.f(bundle, "smart_h", "auto", i2 == -2);
        iq50.g(bundle, "ene", true, zzrVar.k);
        iq50.f(bundle, "rafmt", "102", zzrVar.n);
        iq50.f(bundle, "rafmt", "103", zzrVar.o);
        iq50.f(bundle, "rafmt", "105", z);
        iq50.g(bundle, "inline_adaptive_slot", true, this.i);
        iq50.g(bundle, "interscroller_slot", true, z);
        iq50.c("format", this.b, bundle);
        iq50.f(bundle, "fluid", "height", this.c);
        String str = this.d;
        iq50.f(bundle, "sz", str, !TextUtils.isEmpty(str));
        bundle.putFloat("u_sd", this.e);
        bundle.putInt("sw", this.f);
        bundle.putInt("sh", this.g);
        String str2 = this.h;
        iq50.f(bundle, "sc", str2, !TextUtils.isEmpty(str2));
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        zzr[] zzrVarArr = zzrVar.h;
        if (zzrVarArr == null) {
            Bundle bundle2 = new Bundle();
            bundle2.putInt("height", i2);
            bundle2.putInt("width", zzrVar.f);
            bundle2.putBoolean("is_fluid_height", zzrVar.j);
            arrayList.add(bundle2);
        } else {
            for (zzr zzrVar2 : zzrVarArr) {
                Bundle bundle3 = new Bundle();
                bundle3.putBoolean("is_fluid_height", zzrVar2.j);
                bundle3.putInt("height", zzrVar2.c);
                bundle3.putInt("width", zzrVar2.f);
                arrayList.add(bundle3);
            }
        }
        bundle.putParcelableArrayList("valid_ad_sizes", arrayList);
    }

    @Override // defpackage.nm50
    public final /* synthetic */ void c(Object obj) {
        b(((k050) obj).a);
    }
}
