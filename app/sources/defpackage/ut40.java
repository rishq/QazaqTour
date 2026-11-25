package defpackage;

import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zzfx;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ut40 extends ye50 {
    public final gt40 b;
    public final boolean d;
    public final boolean e;
    public int f;
    public kg50 g;
    public boolean h;
    public float j;
    public float k;
    public float l;
    public boolean m;
    public boolean n;
    public fe40 o;
    public final Object c = new Object();
    public boolean i = true;

    public ut40(gt40 gt40Var, float f, boolean z, boolean z2) {
        this.b = gt40Var;
        this.j = f;
        this.d = z;
        this.e = z2;
    }

    @Override // defpackage.zf50
    public final void F2(boolean z) {
        e4(true != z ? "unmute" : "mute", null);
    }

    @Override // defpackage.zf50
    public final void T() {
        e4("play", null);
    }

    @Override // defpackage.zf50
    public final void Y0(kg50 kg50Var) {
        synchronized (this.c) {
            this.g = kg50Var;
        }
    }

    @Override // defpackage.zf50
    public final void a() {
        e4("pause", null);
    }

    @Override // defpackage.zf50
    public final float c() {
        float f;
        synchronized (this.c) {
            f = this.l;
        }
        return f;
    }

    public final void c4(float f, float f2, int i, boolean z, float f3) {
        boolean z2;
        boolean z3;
        int i2;
        synchronized (this.c) {
            try {
                z2 = true;
                if (f2 == this.j && f3 == this.l) {
                    z2 = false;
                }
                this.j = f2;
                if (!((Boolean) qb40.d.c.a(xa40.rc)).booleanValue()) {
                    this.k = f;
                }
                z3 = this.i;
                this.i = z;
                i2 = this.f;
                this.f = i;
                float f4 = this.l;
                this.l = f3;
                if (Math.abs(f3 - f4) > 1.0E-4f) {
                    this.b.K().invalidate();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z2) {
            try {
                fe40 fe40Var = this.o;
                if (fe40Var != null) {
                    fe40Var.E1(2, fe40Var.l0());
                }
            } catch (RemoteException e) {
                zvz.Y("#007 Could not call remote method.", e);
            }
        }
        qp40.f.execute(new tt40(this, i2, i, z3, z));
    }

    @Override // defpackage.zf50
    public final float d() {
        float f;
        synchronized (this.c) {
            f = this.k;
        }
        return f;
    }

    @Override // defpackage.zf50
    public final void d0() {
        e4("stop", null);
    }

    public final void d4(zzfx zzfxVar) {
        Object obj = this.c;
        boolean z = zzfxVar.b;
        boolean z2 = zzfxVar.c;
        boolean z3 = zzfxVar.d;
        synchronized (obj) {
            this.m = z2;
            this.n = z3;
        }
        String str = true != z ? "0" : "1";
        String str2 = true != z2 ? "0" : "1";
        String str3 = true != z3 ? "0" : "1";
        j52 j52Var = new j52(3);
        j52Var.put("muteStart", str);
        j52Var.put("customControlsRequested", str2);
        j52Var.put("clickToExpandRequested", str3);
        e4("initialState", Collections.unmodifiableMap(j52Var));
    }

    @Override // defpackage.zf50
    public final kg50 e() {
        kg50 kg50Var;
        synchronized (this.c) {
            kg50Var = this.g;
        }
        return kg50Var;
    }

    public final void e4(String str, Map map) {
        HashMap map2 = map == null ? new HashMap() : new HashMap(map);
        map2.put("action", str);
        qp40.f.execute(new a6e(this, map2, (byte) 26));
    }

    @Override // defpackage.zf50
    public final float f() {
        float f;
        synchronized (this.c) {
            f = this.j;
        }
        return f;
    }

    @Override // defpackage.zf50
    public final int h() {
        int i;
        synchronized (this.c) {
            i = this.f;
        }
        return i;
    }

    @Override // defpackage.zf50
    public final boolean q() {
        boolean z;
        synchronized (this.c) {
            z = this.i;
        }
        return z;
    }

    @Override // defpackage.zf50
    public final boolean s() {
        boolean z;
        synchronized (this.c) {
            try {
                z = false;
                if (this.d && this.m) {
                    z = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // defpackage.zf50
    public final boolean u() {
        boolean z;
        Object obj = this.c;
        boolean zS = s();
        synchronized (obj) {
            z = false;
            if (!zS) {
                try {
                    if (this.n && this.e) {
                        z = true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return z;
    }
}
