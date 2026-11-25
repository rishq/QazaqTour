package defpackage;

import android.content.Context;
import com.qazaqtour.qazaqtour.R;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class cz1 {
    public static final bpy f = new bpy(R.string.empty);
    public final fn3 a;
    public final qv3 b;
    public final n030 c;
    public final Context d;
    public final v2y e = myh.b(new u8(this, 19));

    public cz1(fn3 fn3Var, qv3 qv3Var, n030 n030Var, Context context) {
        this.a = fn3Var;
        this.b = qv3Var;
        this.c = n030Var;
        this.d = context;
    }

    public final tmq a(bxs bxsVar) {
        x8g x8gVar;
        ri1.a.getClass();
        String strA = ri1.a(this.d);
        dz1 dz1Var = bxsVar.a;
        long j = dz1Var.a;
        oeg oegVar = new oeg(strA, d6e.j(j, "points_of_interest/", "/profile_photo"), beg.c, tdg.b, null, false, null, false, false, null, null, null, null, null, null, 65520);
        switch (bz1.a[dz1Var.e.ordinal()]) {
            case 1:
            case 2:
                mx8 mx8Var = mx8.a;
                x8gVar = bx8.n;
                break;
            case 3:
                mx8 mx8Var2 = mx8.a;
                x8gVar = ax8.p;
                break;
            case 4:
                mx8 mx8Var3 = mx8.a;
                x8gVar = ax8.t;
                break;
            case 5:
                mx8 mx8Var4 = mx8.a;
                x8gVar = ax8.v;
                break;
            case 6:
                mx8 mx8Var5 = mx8.a;
                x8gVar = kx8.w;
                break;
            case 7:
                mx8 mx8Var6 = mx8.a;
                x8gVar = fx8.m;
                break;
            case 8:
                mx8 mx8Var7 = mx8.a;
                x8gVar = fx8.q;
                break;
            case 9:
            case 10:
            case 11:
                mx8 mx8Var8 = mx8.a;
                x8gVar = fx8.k;
                break;
            case 12:
                mx8 mx8Var9 = mx8.a;
                x8gVar = gx8.f;
                break;
            case 13:
                mx8 mx8Var10 = mx8.a;
                x8gVar = ex8.o;
                break;
            case 14:
                mx8 mx8Var11 = mx8.a;
                x8gVar = gx8.r;
                break;
            case 15:
                mx8 mx8Var12 = mx8.a;
                x8gVar = ex8.G;
                break;
            case 16:
                mx8 mx8Var13 = mx8.a;
                x8gVar = hx8.v;
                break;
            case 17:
                mx8 mx8Var14 = mx8.a;
                x8gVar = lx8.l;
                break;
            default:
                mx8 mx8Var15 = mx8.a;
                x8gVar = gx8.g;
                break;
        }
        return new tmq(oegVar.p, x8gVar);
    }

    public final uoy b(double d, boolean z) {
        Serializable serializableH = chj.H(z ? new xih(n3l.i(d)) : new w3l(n3l.j(d)), this.a.b, 1);
        ect ectVar = gct.c;
        if (serializableH instanceof fct) {
            serializableH = null;
        }
        String str = (String) serializableH;
        return dpy.e(R.string.poi_description_distance_away_from, str != null ? new apy(str) : f);
    }
}
