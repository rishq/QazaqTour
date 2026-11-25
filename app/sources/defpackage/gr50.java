package defpackage;

import android.content.Context;
import android.os.Parcelable;
import com.google.android.gms.internal.ads.zzfcj;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class gr50 {
    public final HashMap a = new HashMap();

    public final fr50 a(zq50 zq50Var, Context context, sq50 sq50Var, vp40 vp40Var) {
        zzfcj zzfcjVar;
        HashMap map = this.a;
        fr50 fr50Var = (fr50) map.get(zq50Var);
        if (fr50Var != null) {
            return fr50Var;
        }
        if (zq50Var == zq50.zza) {
            qa40 qa40Var = xa40.X5;
            wa40 wa40Var = qb40.d.c;
            zzfcjVar = new zzfcj(context, zq50Var, ((Integer) wa40Var.a(qa40Var)).intValue(), ((Integer) wa40Var.a(xa40.d6)).intValue(), ((Integer) wa40Var.a(xa40.f6)).intValue(), (String) wa40Var.a(xa40.h6), (String) wa40Var.a(xa40.Z5), (String) wa40Var.a(xa40.b6));
        } else if (zq50Var == zq50.zzb) {
            qa40 qa40Var2 = xa40.Y5;
            wa40 wa40Var2 = qb40.d.c;
            zzfcjVar = new zzfcj(context, zq50Var, ((Integer) wa40Var2.a(qa40Var2)).intValue(), ((Integer) wa40Var2.a(xa40.e6)).intValue(), ((Integer) wa40Var2.a(xa40.g6)).intValue(), (String) wa40Var2.a(xa40.i6), (String) wa40Var2.a(xa40.a6), (String) wa40Var2.a(xa40.c6));
        } else if (zq50Var == zq50.zzc) {
            qa40 qa40Var3 = xa40.l6;
            wa40 wa40Var3 = qb40.d.c;
            zzfcjVar = new zzfcj(context, zq50Var, ((Integer) wa40Var3.a(qa40Var3)).intValue(), ((Integer) wa40Var3.a(xa40.n6)).intValue(), ((Integer) wa40Var3.a(xa40.o6)).intValue(), (String) wa40Var3.a(xa40.j6), (String) wa40Var3.a(xa40.k6), (String) wa40Var3.a(xa40.m6));
        } else {
            Parcelable.Creator<zzfcj> creator = zzfcj.CREATOR;
            zzfcjVar = null;
        }
        xq50 xq50Var = new xq50(zzfcjVar);
        fr50 fr50Var2 = new fr50(xq50Var, new ir50(xq50Var, sq50Var, vp40Var));
        map.put(zq50Var, fr50Var2);
        return fr50Var2;
    }
}
