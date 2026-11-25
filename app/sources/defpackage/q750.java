package defpackage;

import android.content.Context;
import com.google.android.gms.ads.internal.client.zzr;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class q750 implements g560 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zzr b;
    public final /* synthetic */ fp50 c;
    public final /* synthetic */ hp50 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ String f;
    public final /* synthetic */ Object g;

    public /* synthetic */ q750(Object obj, zzr zzrVar, fp50 fp50Var, hp50 hp50Var, String str, String str2, byte b) {
        this.a = b;
        this.g = obj;
        this.b = zzrVar;
        this.c = fp50Var;
        this.d = hp50Var;
        this.e = str;
        this.f = str2;
    }

    @Override // defpackage.g560
    public final lpi a(Object obj) {
        switch (this.a) {
            case 0:
                ey7 ey7Var = (ey7) this.g;
                zzr zzrVar = this.b;
                fp50 fp50Var = this.c;
                hp50 hp50Var = this.d;
                String str = this.e;
                String str2 = this.f;
                gt40 gt40VarA = ((i950) ey7Var.f).a(zzrVar, fp50Var, hp50Var);
                e840 e840Var = new e840(gt40VarA);
                u850 u850Var = ((y850) ey7Var.h).a;
                gt40VarA.W().l(u850Var, u850Var, u850Var, u850Var, u850Var, false, null, new v740((Context) ey7Var.n, null), null, null, (cf50) ey7Var.k, (it50) ey7Var.j, (pa50) ey7Var.i, null, u850Var, null, null, null, null);
                gt40VarA.c1("/getNativeAdViewSignals", if40.s);
                gt40VarA.c1("/getNativeClickMeta", if40.t);
                wt40 wt40VarW = gt40VarA.W();
                synchronized (wt40VarW.e) {
                    wt40VarW.t = true;
                    break;
                }
                gt40VarA.W().h = new qvy((Object) e840Var, (byte) 21);
                gt40VarA.c0(str, str2);
                return e840Var;
            default:
                a850 a850Var = (a850) this.g;
                zzr zzrVar2 = this.b;
                fp50 fp50Var2 = this.c;
                hp50 hp50Var2 = this.d;
                String str3 = this.e;
                String str4 = this.f;
                gt40 gt40VarA2 = a850Var.c.a(zzrVar2, fp50Var2, hp50Var2);
                e840 e840Var2 = new e840(gt40VarA2);
                if (a850Var.a.b != null) {
                    a850Var.a(gt40VarA2);
                    gt40VarA2.u0(new cu40(5, 0, 0));
                } else {
                    u850 u850Var2 = a850Var.d.a;
                    gt40VarA2.W().l(u850Var2, u850Var2, u850Var2, u850Var2, u850Var2, false, null, new v740(a850Var.e, null), null, null, a850Var.h, a850Var.g, a850Var.f, null, u850Var2, null, null, null, null);
                    a850.b(gt40VarA2);
                }
                gt40VarA2.W().h = new tnt(a850Var, gt40VarA2, e840Var2);
                gt40VarA2.c0(str3, str4);
                return e840Var2;
        }
    }
}
