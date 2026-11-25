package defpackage;

import android.os.Parcel;
import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ob50 extends l540 implements ng40 {
    public final /* synthetic */ Object b;
    public final /* synthetic */ String c;
    public final /* synthetic */ long d;
    public final /* synthetic */ ds50 e;
    public final /* synthetic */ sp40 f;
    public final /* synthetic */ pb50 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ob50(long j, Object obj, String str, sp40 sp40Var, pb50 pb50Var, ds50 ds50Var) {
        super("com.google.android.gms.ads.internal.initialization.IAdapterInitializationCallback");
        this.b = obj;
        this.c = str;
        this.d = j;
        this.e = ds50Var;
        this.f = sp40Var;
        this.g = pb50Var;
    }

    @Override // defpackage.l540
    public final boolean a4(int i, Parcel parcel, Parcel parcel2) {
        if (i == 2) {
            d();
        } else {
            if (i != 3) {
                return false;
            }
            String string = parcel.readString();
            m540.b(parcel);
            b4(string);
        }
        parcel2.writeNoException();
        return true;
    }

    public final void b4(String str) {
        synchronized (this.b) {
            pb50 pb50Var = this.g;
            String str2 = this.c;
            g470.A.getClass();
            pb50Var.d((int) (SystemClock.elapsedRealtime() - this.d), false, str2, str);
            this.g.l.a(this.c, "error");
            this.g.o.a(this.c, "error");
            is50 is50Var = this.g.p;
            ds50 ds50Var = this.e;
            ds50Var.t(str);
            ds50Var.d(false);
            is50Var.b(ds50Var.o());
            this.f.a(Boolean.FALSE);
        }
    }

    public final void d() {
        synchronized (this.b) {
            pb50 pb50Var = this.g;
            String str = this.c;
            g470.A.getClass();
            pb50Var.d((int) (SystemClock.elapsedRealtime() - this.d), true, str, "");
            this.g.l.c(this.c);
            this.g.o.G(this.c);
            is50 is50Var = this.g.p;
            ds50 ds50Var = this.e;
            ds50Var.d(true);
            is50Var.b(ds50Var.o());
            this.f.a(Boolean.TRUE);
        }
    }
}
