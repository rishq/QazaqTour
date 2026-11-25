package defpackage;

import android.os.Bundle;
import com.google.android.gms.internal.ads.zzbud;
import java.util.concurrent.Callable;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class uo60 implements Callable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ uo60(zzbud zzbudVar, qr50 qr50Var, qr50 qr50Var2, qr50 qr50Var3) {
        this.b = (byte) 4;
        this.c = zzbudVar;
        this.d = qr50Var;
        this.e = qr50Var2;
        this.f = qr50Var3;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Bundle bundle;
        byte b = this.b;
        Object obj = this.d;
        Object obj2 = this.e;
        Object obj3 = this.f;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                ax60 ax60Var = ((zn60) obj3).b;
                ax60Var.e0();
                vy30 vy30Var = ax60Var.d;
                ax60.A(vy30Var);
                return vy30Var.J2((String) obj4, (String) obj, (String) obj2);
            case 1:
                ax60 ax60Var2 = ((zn60) obj3).b;
                ax60Var2.e0();
                vy30 vy30Var2 = ax60Var2.d;
                ax60.A(vy30Var2);
                return vy30Var2.J2((String) obj4, (String) obj, (String) obj2);
            case 2:
                ax60 ax60Var3 = ((zn60) obj3).b;
                ax60Var3.e0();
                vy30 vy30Var3 = ax60Var3.d;
                ax60.A(vy30Var3);
                return vy30Var3.j2((String) obj4, (String) obj, (String) obj2);
            case 3:
                ax60 ax60Var4 = ((zn60) obj3).b;
                ax60Var4.e0();
                vy30 vy30Var4 = ax60Var4.d;
                ax60.A(vy30Var4);
                return vy30Var4.j2((String) obj4, (String) obj, (String) obj2);
            default:
                if (((Boolean) qb40.d.c.a(xa40.b2)).booleanValue() && (bundle = ((zzbud) obj4).n) != null) {
                    n830.k(g470.A, bundle, fa50.HTTP_RESPONSE_READY.zza());
                }
                return new be50((ee50) ((qr50) obj).d.get(), (JSONObject) ((qr50) obj2).d.get(), (mm40) ((qr50) obj3).d.get());
        }
    }

    public /* synthetic */ uo60(zn60 zn60Var, String str, String str2, String str3, byte b) {
        this.b = b;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = zn60Var;
    }
}
