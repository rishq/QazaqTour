package defpackage;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class d050 implements iz50 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ d050(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // defpackage.iz50
    public final Object apply(Object obj) {
        byte b = this.a;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                fp50 fp50Var = (fp50) obj;
                v340 v340Var = new v340((Context) obj4);
                v340Var.c = fp50Var.B;
                v340Var.f = fp50Var.C.toString();
                v340Var.e = ((VersionInfoParcel) obj3).b;
                v340Var.d = ((dq50) obj2).f;
                return v340Var;
            case 1:
                gt40 gt40Var = (gt40) obj4;
                if (((fp50) obj3).M) {
                    gt40Var.M();
                }
                gt40Var.Y0();
                gt40Var.onPause();
                return ((bv40) obj2).h();
            case 2:
                gt40 gt40Var2 = (gt40) obj4;
                if (((fp50) obj3).M) {
                    gt40Var2.M();
                }
                gt40Var2.Y0();
                gt40Var2.onPause();
                return ((hv40) obj2).h();
            default:
                gt40 gt40Var3 = (gt40) obj4;
                if (((fp50) obj3).M) {
                    gt40Var3.M();
                }
                gt40Var3.Y0();
                gt40Var3.onPause();
                return ((jv40) obj2).h();
        }
    }
}
