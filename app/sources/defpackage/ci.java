package defpackage;

import android.os.Bundle;
import com.qazaqtour.qazaqtour.ui.flyover.FlyoverAnimationView;
import com.google.android.gms.measurement.internal.zzbe;
import com.google.android.gms.measurement.internal.zzbf;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ci implements pjd {
    public final /* synthetic */ byte b = 1;
    public long c;
    public Object d;
    public Object e;
    public Object f;

    public ci(FlyoverAnimationView flyoverAnimationView, long j, Function0 function0, Function0 function1) {
        this.d = flyoverAnimationView;
        this.c = j;
        this.e = function0;
        this.f = function1;
    }

    public static ci a(zzbf zzbfVar) {
        String str = zzbfVar.b;
        String str2 = zzbfVar.d;
        Bundle bundleE0 = zzbfVar.c.e0();
        long j = zzbfVar.e;
        ci ciVar = new ci();
        ciVar.d = str;
        ciVar.e = str2;
        ciVar.f = bundleE0;
        ciVar.c = j;
        return ciVar;
    }

    @Override // defpackage.pjd
    public void G3() {
        ((Function0) this.e).invoke();
    }

    public zzbf b() {
        return new zzbf((String) this.d, new zzbe(new Bundle((Bundle) this.f)), (String) this.e, this.c);
    }

    @Override // defpackage.pjd
    public void i3() {
        ((FlyoverAnimationView) this.d).i(this.c);
    }

    public String toString() {
        switch (this.b) {
            case 1:
                String str = (String) this.e;
                String str2 = (String) this.d;
                String strValueOf = String.valueOf((Bundle) this.f);
                StringBuilder sbW = rr4.w("origin=", str, ",name=", str2, ",params=");
                sbW.append(strValueOf);
                return sbW.toString();
            default:
                return super.toString();
        }
    }

    @Override // defpackage.pjd
    public void w6() {
        ((Function0) this.f).invoke();
    }

    public /* synthetic */ ci() {
    }

    @Override // defpackage.pjd
    public void f3() {
    }

    @Override // defpackage.pjd
    public void l1(double d, double d2) {
    }

    @Override // defpackage.pjd
    public void f4(double d, double d2, double d3, double d4, double d5) {
    }

    @Override // defpackage.pjd
    public void q5(double d, double d2, double d3, double d4, double d5) {
    }
}
