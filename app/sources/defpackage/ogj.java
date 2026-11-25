package defpackage;

import android.util.Log;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ogj extends sfj {
    public final q45 a = new q45();

    public ogj(e0t e0tVar) {
    }

    @Override // defpackage.sfj
    public final void a(xvv xvvVar, String str, String str2) {
        q45 q45Var = this.a;
        xvvVar.getClass();
        str2.getClass();
        try {
            switch (ngj.a[xvvVar.ordinal()]) {
                case 1:
                    Log.v(str2, str);
                    return;
                case 2:
                    Log.d(str2, str);
                    return;
                case 3:
                    Log.i(str2, str);
                    return;
                case 4:
                    Log.w(str2, str);
                    return;
                case 5:
                    Log.e(str2, str);
                    return;
                case 6:
                    Log.println(7, str2, str);
                    return;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        } catch (RuntimeException unused) {
            q45Var.a(xvvVar, str, str2);
        } catch (UnsatisfiedLinkError unused2) {
            q45Var.a(xvvVar, str, str2);
        }
    }
}
