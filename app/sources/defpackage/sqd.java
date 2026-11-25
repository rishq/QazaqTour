package defpackage;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.ads.internal.client.zzr;
import com.google.android.gms.internal.ads.zzbxr;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class sqd implements Callable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;

    public /* synthetic */ sqd(r340 r340Var, zzbxr zzbxrVar, int i, Bundle bundle) {
        this.b = (byte) 2;
        this.c = r340Var;
        this.d = zzbxrVar;
        this.e = i;
        this.f = bundle;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        byte b = this.b;
        int i = this.e;
        Object obj = this.f;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                ArrayList arrayList = new ArrayList(1);
                Object obj4 = new Object[]{(pqd) obj}[0];
                Objects.requireNonNull(obj4);
                arrayList.add(obj4);
                return uqd.b((String) obj3, (Context) obj2, Collections.unmodifiableList(arrayList), i);
            case 1:
                try {
                    return uqd.b((String) obj3, (Context) obj2, (List) obj, i);
                } catch (Throwable unused) {
                    return new tqd(-3);
                }
            default:
                r340 r340Var = (r340) obj3;
                zzbxr zzbxrVar = (zzbxr) obj2;
                Context context = r340Var.d;
                String str = zzbxrVar.b;
                String str2 = zzbxrVar.c;
                zzr zzrVar = zzbxrVar.d;
                zzm zzmVar = zzbxrVar.e;
                String str3 = zzbxrVar.g;
                return r340Var.b4(context, str, str2, zzrVar, zzmVar, this.e, str3, (Bundle) obj, zzbxrVar);
        }
    }

    public /* synthetic */ sqd(String str, Context context, Object obj, int i, byte b) {
        this.b = b;
        this.c = str;
        this.d = context;
        this.f = obj;
        this.e = i;
    }
}
